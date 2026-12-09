#!/usr/bin/env python3
"""Testes de regressão: executados em diretório temporário, sem alterar o projeto."""
from pathlib import Path
import shutil
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parents[1]

# O código Java do teste é gerado só temporariamente, fora de src e do git.
HARNESS = r"""
import core.*;
import alunos.*;
import atividades.*;
import turmas.*;
import matriculas.*;
import relatorios.*;

public class TesteAcademia {
    private static int total = 0;
    private static void verificar(String nome, boolean condicao) {
        if (!condicao) throw new AssertionError(nome);
        total++;
        System.out.println("PASS " + nome);
    }

    public static void main(String[] args) {
        Academia a = new Academia();
        Aluno x = new AlunoEstudante("A", "12345678901", 20);
        Aluno y = new AlunoRegular("B", "12345678902", 20);
        Aluno z = new AlunoSenior("C", "12345678903", 65);
        Atividade m = new Musculacao(1, "Musculação", 100);
        Natacao t = new Natacao(2, "Natação", 100, 1);
        Pilates p = new Pilates(3, "Pilates", 100, 1);
        AvaliacaoFisica v = new AvaliacaoFisica("08:00", 1);
        AvaliacaoFisica v2 = new AvaliacaoFisica("14:00", 1);
        a.cadastrarAluno(x); a.cadastrarAluno(y); a.cadastrarAluno(z);
        a.cadastrarAtividade(m); a.cadastrarAtividade(t); a.cadastrarAtividade(p);
        a.cadastrarTurma(t); a.cadastrarTurma(p); a.cadastrarTurma(v); a.cadastrarTurma(v2);
        String cpf = x.consultarCpf(), outro = y.consultarCpf();
        int nt = t.getCodigoTurma(), pt = p.getCodigoTurma(), av = v.getCodigoTurma();

        verificar("CPF duplicado", a.cadastrarAluno(x).contains("já"));
        verificar("código duplicado", a.cadastrarAtividade(m).contains("já"));
        verificar("turma duplicada", a.cadastrarTurma(t).contains("já"));
        verificar("códigos distintos", nt != pt && nt != av && av != pt && av != v2.getCodigoTurma());
        verificar("inscrição sem matrícula", a.inscrever(z.consultarCpf(), nt).contains("não matriculado"));
        a.matricular(cpf, 1); a.matricular(outro, 2);
        verificar("atividade duplicada", a.matricular(cpf, 1).contains("já"));
        verificar("mensalidade estudante", a.buscarMatricula(cpf).calcularMensalidadeComDesconto() == 80);
        verificar("proteção aluno ativo", a.removerAluno(cpf).contains("ativa"));
        verificar("proteção atividade em uso", a.removerAtividade(1).contains("uso"));
        verificar("rejeita inscrição sem contratação", a.inscrever(cpf, nt).contains("não matriculado na atividade"));
        verificar("rejeição não ocupa vaga", t.vagasDisponiveis() == 1);
        verificar("rejeição não muda mensalidade", a.buscarMatricula(cpf).calcularMensalidadeComDesconto() == 80);
        a.matricular(cpf, 2);
        verificar("inscrição autorizada", a.inscrever(cpf, nt).equals("Inscrição realizada"));
        verificar("inscrição duplicada", a.inscrever(cpf, nt).contains("já inscrito"));
        verificar("turma cheia", a.inscrever(outro, nt).contains("lotada"));
        verificar("cancelamento libera vaga", a.cancelarInscricao(cpf, nt).equals("Inscrição cancelada") && t.vagasDisponiveis() == 1);
        verificar("cancelamento mantém atividade", a.buscarMatricula(cpf).possuiAtividade(t));
        verificar("mensalidade permanece 192", Math.abs(a.buscarMatricula(cpf).calcularMensalidadeComDesconto() - 192) < 1e-9);
        verificar("cancelar duas vezes não libera outra vaga", a.cancelarInscricao(cpf, nt).contains("não inscrito") && t.vagasDisponiveis() == 1);
        verificar("avaliação sem contratação específica", a.inscrever(cpf, av).equals("Inscrição realizada"));
        verificar("avaliação gratuita", Math.abs(a.buscarMatricula(cpf).calcularMensalidadeComDesconto() - 192) < 1e-9);
        a.matricular(cpf, 3); a.inscrever(cpf, pt);
        verificar("trancar libera vagas", a.trancarMatricula(cpf).equals("Matrícula trancada") && p.vagasDisponiveis() == 1 && v.vagasDisponiveis() == 1);
        verificar("trancar mantém os contratos", a.buscarMatricula(cpf).quantidadeAtividades() == 3);
        verificar("trancada impede inscrição", a.inscrever(cpf, pt).contains("trancada"));
        verificar("trancada excluída de relatório", !new Relatorio(a).alunosPorAtividade().contains(cpf));
        verificar("faturamento apenas de matrículas ativas", Math.abs(a.calcularFaturamentoMensal() - 140) < 1e-9);
        verificar("reativação", a.reativarMatricula(cpf).startsWith("Matrícula reativada"));
        verificar("reativação preserva contratos sem reservar vagas", a.buscarMatricula(cpf).quantidadeAtividades() == 3 && a.buscarMatricula(cpf).quantidadeTurmas() == 0);
        verificar("reativação duplicada rejeitada", a.reativarMatricula(cpf).contains("já ativa"));
        verificar("nova inscrição após reativação", a.inscrever(cpf, pt).equals("Inscrição realizada"));
        a.trancarMatricula(cpf);
        verificar("novo trancamento libera vaga", p.vagasDisponiveis() == 1);
        verificar("aluno trancado removível", a.removerAluno(cpf).equals("Aluno removido"));
        verificar("remoção de turma livre das duas listas", a.removerAtividade(3).equals("Atividade removida") && !a.getAtividades().contains(p) && !a.getTurmas().contains(p));
        verificar("códigos estáveis após remoção", a.buscarTurma(av) == v && a.buscarTurma(v2.getCodigoTurma()) == v2);
        verificar("busca vazia segura", a.buscarMatricula("") == null);
        System.out.println(total + " verificações de domínio aprovadas.");
    }
}
"""

def main():
    with tempfile.TemporaryDirectory(prefix="academia-testes-") as pasta:
        out = Path(pasta)
        fonte_teste = out / "TesteAcademia.java"
        fonte_teste.write_text(HARNESS, encoding="utf-8")
        javac = shutil.which("javac")
        if javac:
            compiler = [javac, "--release", "17"]
        else:
            # Alguns ambientes disponibilizam o módulo sem o executável javac.
            compiler = ["java", "-m", "jdk.compiler/com.sun.tools.javac.Main", "-source", "17", "-target", "17"]
        fontes = sorted(str(p) for p in (ROOT / "src").rglob("*.java"))
        subprocess.run(compiler + ["-encoding", "UTF-8", "-d", str(out), *fontes, str(fonte_teste)], check=True)
        subprocess.run(["java", "-cp", str(out), "TesteAcademia"], check=True)
        entrada = "\n".join([
            "abc", "1", "1", "2", "Natação", "NaN",
            "1", "1", "2", "Natação", "100,00", "1",
            "2", "1", "2", "Teste", "123",
            "2", "1", "2", "Teste", "12345678901", "abc",
            "2", "1", "2", "Teste", "12345678901", "20",
            "3", "12345678901", "1", "0",
            "4", "12345678901", "3",
            "6", "12345678901", "8", "12345678901",
            "7", "2", "12345678901", "0", ""
        ])
        resultado = subprocess.run(["java", "-cp", str(out), "app.Main"], input=entrada,
                                  capture_output=True, text=True, check=True, timeout=10)
        for trecho in ["Opção inválida", "Entrada inválida", "Inscrição realizada",
                       "Matrícula trancada", "Matrícula reativada", "Mensalidade final", "Encerrando sistema"]:
            assert trecho in resultado.stdout, f"Menu não apresentou: {trecho}"
        assert not resultado.stderr, resultado.stderr
        print("PASS Fluxo real do menu com entradas inválidas, decimal com vírgula, inscrição e reativação.")

if __name__ == "__main__":
    main()
