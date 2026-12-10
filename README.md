# Sistema Academia - Grupo 4
Projeto Programação Orientada a Objetos
IFMA - Ciência da Computação - 2026.2

## Como executar

**Pré-requisito:** JDK 17 ou superior.

Na raiz do repositório, compile todos os arquivos Java:

```bash
javac -d out $(find src -name "*.java")
```

Depois, execute a classe principal:

```bash
java -cp out app.Main
```

> Os arquivos devem declarar o pacote correspondente à sua pasta (`package app;`, `package alunos;` etc.). O comando de execução pressupõe que `Main.java` declara `package app;` e contém o método `public static void main(String[] args)`.

## Divisão de responsabilidades

| Integrante | GitHub | Pacote(s) |
|---|---|---|
| Gabriel S | [@putrefascia](https://github.com/putrefascia) | `atividades/` |
| Anna Júlia | [@janna-juu](https://github.com/janna-juu) | `alunos/` |
| Erasmo | [@ErasmoPereira0708](https://github.com/ErasmoPereira0708) | `turmas/` |
| Marco Antônio | [@Kratonz-21](https://github.com/Kratonz-21) | `matriculas/` |
| Lucas Fontes | [@lfonteskayn](https://github.com/lfonteskayn) | `core/` |
| Marcos Chagas | [@morgana-boop](https://github.com/morgana-boop) | `app/` e `relatorios/` |

## Diagrama de classes (UML)

Representação da arquitetura orientada a objetos do
Sistema Academia e dos relacionamentos entre suas classes.

<div align="center">

<h3>Fluxo principal</h3>

<table>
  <tr>
    <th>Origem</th>
    <th>Ligação</th>
    <th>Destino</th>
  </tr>
  <tr>
    <td><strong>Main</strong></td>
    <td>cria →</td>
    <td><strong>Menu</strong></td>
  </tr>
  <tr>
    <td><strong>Menu</strong></td>
    <td>cria e usa →</td>
    <td><strong>Academia</strong> e <strong>Relatorio</strong></td>
  </tr>
  <tr>
    <td><strong>Relatorio</strong></td>
    <td>consulta →</td>
    <td><strong>Academia</strong></td>
  </tr>
  <tr>
    <td><strong>Academia</strong></td>
    <td>compõe →</td>
    <td><strong>GerenciadorMatriculas</strong></td>
  </tr>
  <tr>
    <td><strong>GerenciadorMatriculas</strong></td>
    <td>compõe 0..* →</td>
    <td><strong>Matricula</strong></td>
  </tr>
</table>

<h3>Herança e interface</h3>

<table>
  <tr>
    <th>Classe abstrata / interface</th>
    <th>Implementações</th>
  </tr>
  <tr>
    <td align="center">
      <strong>«abstract» Atividade</strong><br>
      <sub>calcularMensalidade()</sub>
    </td>
    <td align="center">
      <strong>Musculacao</strong><br>
      <strong>Natacao</strong><br>
      <strong>Pilates</strong>
    </td>
  </tr>
  <tr>
    <td align="center">
      <strong>«abstract» Aluno</strong><br>
      <sub>percentualDeDesconto()</sub>
    </td>
    <td align="center">
      <strong>AlunoRegular</strong><br>
      <strong>AlunoEstudante</strong><br>
      <strong>AlunoSenior</strong>
    </td>
  </tr>
  <tr>
    <td align="center">
      <strong>«interface» ComTurma</strong><br>
      <sub>ocuparVaga() / liberarVaga()</sub>
    </td>
    <td align="center">
      <strong>Natacao</strong><br>
      <strong>Pilates</strong><br>
      <strong>AvaliacaoFisica</strong>
    </td>
  </tr>
</table>

<h3>Relações principais</h3>

<table>
  <tr>
    <th>Origem</th>
    <th>Relação</th>
    <th>Destino</th>
  </tr>
  <tr>
    <td><strong>Academia</strong></td>
    <td>agrega 0..*</td>
    <td>
      <strong>Aluno</strong>,
      <strong>Atividade</strong> e
      <strong>ComTurma</strong>
    </td>
  </tr>
  <tr>
    <td><strong>Matricula</strong></td>
    <td>associa</td>
    <td>
      1 <strong>Aluno</strong>,
      0..* <strong>Atividade</strong> e
      0..* <strong>ComTurma</strong>
    </td>
  </tr>
  <tr>
    <td><strong>AvaliacaoFisica</strong></td>
    <td>compõe 1</td>
    <td><strong>ControleVagas</strong></td>
  </tr>
</table>

<sub>
  Legenda: «abstract» = classe abstrata ·
  «interface» = contrato ·
  0..* = zero ou muitos objetos
</sub>

</div>

## Declaração de uso de IA

Gemini foi usado para delegar o trabalho de cada integrante sobre o que foi exigido pelo professor.
ChatGPT foi utilizado para auxiliar na elaboração do diagrama de classes do sistema.
