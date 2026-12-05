Repositório com finalidade didática, desenvolvido para praticar e aprofundar conhecimentos em Java, orientação a objetos, lógica de programação e desenvolvimento de aplicações. Projeto de controle financeiro pessoal criado como exercício de aprendizado.

## 🖥️ Demonstração

Abaixo, uma captura de tela da aplicação em execução:

<img width="291" height="297" alt="image" src="https://github.com/user-attachments/assets/98e89dc6-2024-4c0e-833b-2eb5f7884818" />


# Controle Financeiro em Java

Projeto simples de controle de receitas e despesas, feito com Java puro (JDK 21).

## Requisitos
- JDK 21 instalado
- Windows, Linux ou macOS

🛠️ Tecnologias utilizadas

Java 21 — Linguagem principal.
BigDecimal — Manipulação de valores monetários com precisão.
LocalDate — Manipulação de datas.
Java NIO — Leitura e gravação de arquivos.
CSV — Persistência local dos dados.

## Como executar no Windows

1. Extraia o ZIP.
2. Abra a pasta `controle-financeiro-java`.
3. Dê dois cliques em `executar.bat`.

Ou abra o PowerShell nessa pasta e execute:

```powershell
.\executar.bat
```

## Onde os dados ficam?

Os lançamentos são salvos automaticamente em `dados/lancamentos.csv`, dentro da pasta do projeto.
Não apague esse arquivo se quiser manter seus registros.

## Funcionalidades
- Cadastrar receitas
- Cadastrar despesas
- Listar lançamentos
- Consultar receitas, despesas e saldo
- Excluir lançamento pelo ID

## Organização do código

- `Main`: menu e interação com o usuário.
- `Lancamento`: representa uma receita ou despesa.
- `Tipo`: define RECEITA ou DESPESA.
- `FinanceiroService`: regras de negócio e cálculos.
- `LancamentoRepository`: leitura e gravação no CSV.

## Exemplo de uso

Cadastre uma receita de `Salário` no valor de `3000,00`.
Depois cadastre uma despesa de `Aluguel` no valor de `900,00`.
O resumo mostrará saldo de `2100,00`.

🔮 Melhorias futuras

O projeto foi desenvolvido com uma estrutura que permite evoluções futuras. Algumas possibilidades são:

Integração com uma API REST utilizando Spring Boot.
Substituição do armazenamento CSV por PostgreSQL ou MySQL.
Desenvolvimento de uma interface frontend utilizando React ou Next.js.
Dashboard com gráficos de receitas, despesas e evolução financeira.
Filtros por período e categorias de movimentações.
Autenticação e gerenciamento de usuários.

🎯 Objetivo
Consolidar conhecimentos em Java, orientação a objetos, lógica de programação, manipulação de dados e organização de projetos, construindo uma base que possa ser expandida gradualmente.
