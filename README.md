# Sistema Academia - Grupo 4

Projeto de Programação Orientada a Objetos  
IFMA - Ciência da Computação - 2026.2

## Sobre o projeto

Sistema de gerenciamento de academia desenvolvido em Java, aplicando os conceitos de Programação Orientada a Objetos (POO), incluindo encapsulamento, abstração, herança, polimorfismo, interfaces, associações, agregações e composições.

## Como executar

**Pré-requisito:** JDK 17 ou superior.

Na raiz do repositório, compile os arquivos Java:

```bash
javac -d out $(find src -name "*.java")
```

Execute a classe principal:

```bash
java -cp out app.Main
```

## Estrutura do projeto

| Arquivo ou diretório | Responsabilidade |
|---|---|
| `src/alunos/` | Cadastro e categorias de alunos |
| `src/atividades/` | Modalidades e cálculo de mensalidades |
| `src/turmas/` | Gerenciamento de turmas e vagas |
| `src/matriculas/` | Matrículas e inscrições |
| `src/core/` | Regras de negócio e integração |
| `src/relatorios/` | Geração de relatórios |
| `src/app/` | Menu e inicialização do sistema |
| `scripts/` | Scripts auxiliares |
| `diagrama-uml.svg` | Diagrama de classes UML |
| `diagrama-uml.html` | Documentação UML detalhada |
| `mapa_git.py` | Gerador de mapas do histórico Git |
| `mapa-git.html` | Visualização do histórico Git |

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

Representação da arquitetura orientada a objetos do Sistema Academia, incluindo suas 17 classes e interfaces, relacionamentos, multiplicidades e respectivas notações UML.

<p align="center">
  <img src="./diagrama-uml.svg"
       alt="Diagrama de classes UML do Sistema Academia"
       width="100%">
</p>

[Consultar documentação UML detalhada (HTML)](./diagrama-uml.html)

A documentação detalhada apresenta os principais atributos, métodos, relacionamentos e justificativas das multiplicidades. Para visualizar a versão interativa, abra o arquivo HTML localmente no navegador.

## Histórico de desenvolvimento

O projeto utiliza Git e GitHub para controle de versões, desenvolvimento colaborativo, gerenciamento de branches e integração por Pull Requests.

- [Histórico de commits](https://github.com/morgana-boop/poo-2026-2-grupo-4/commits/main/)
- [Branches](https://github.com/morgana-boop/poo-2026-2-grupo-4/branches)
- [Pull Requests](https://github.com/morgana-boop/poo-2026-2-grupo-4/pulls)
- [Mapa de desenvolvimento](https://github.com/morgana-boop/poo-2026-2-grupo-4/network)
- [Mapa interativo do histórico Git (HTML)](./mapa-git.html)

### Gerar o mapa atualizado

O script `mapa_git.py` permite gerar uma representação visual do histórico local, incluindo commits, autores, branches e merges.

**Pré-requisitos:** Git e Python 3.

```bash
git fetch --all
python3 mapa_git.py
```

No Linux, abra o mapa gerado:

```bash
xdg-open mapa-git.html
```

## Declaração de uso de IA

Gemini foi utilizado para auxiliar na divisão das responsabilidades entre os integrantes, conforme os requisitos estabelecidos pelo professor.

ChatGPT foi utilizado para auxiliar na elaboração da documentação, do diagrama de classes UML e da ferramenta de visualização do histórico Git.