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

![Diagrama UML do sistema Academia](docs/diagrams/academia.svg)

O diagrama inclui as 17 classes e interfaces, suas principais responsabilidades e relações.
O arquivo editável (Graphviz) está em `docs/diagrams/academia.dot`.

## Operações de matrícula e turmas

- Contratar uma atividade e reservar uma vaga em turma são operações independentes.
- Natação e Pilates exigem contratação prévia da atividade correspondente.
- A avaliação física é gratuita para alunos com matrícula ativa no fluxo do console.
- O cancelamento de uma inscrição libera apenas a vaga, mantendo a atividade contratada.
- Trancar a matrícula libera todas as vagas e preserva as atividades contratadas.
- Reativar recupera a matrícula, mas não reserva vagas automaticamente.
- Turmas possuem códigos próprios e estáveis, distintos dos códigos das atividades.

## Testes e regra dos 15%

Execute os testes de regressão (Python 3 e JDK 17 ou superior):

```bash
python3 scripts/testar.py
```

Para medir as linhas existentes no commit de entrega (é necessário o histórico Git completo):

```bash
python3 scripts/contribuicao.py --ref HEAD
```

Também é possível informar o SHA exato em vez de HEAD. A métrica utiliza `git blame`
com detecção de mudanças de espaços e linhas movidas, excluindo comentários e linhas em branco.
Linhas de e-mails não reconhecidos continuam no denominador e são sinalizadas.
Não confundir a soma de linhas adicionadas ao longo da história com a contribuição do commit final.

## Declaração de uso de IA

Gemini foi usado para delegar o trabalho de cada integrante sobre o que foi exigido pelo professor.
ChatGPT foi utilizado para auxiliar na elaboração do diagrama de classes do sistema e, na revisão proposta após a auditoria, na correção do código, do script de contribuição e na geração de testes de regressão. Os integrantes devem revisar, compreender e validar as alterações que incorporarem ao projeto.
