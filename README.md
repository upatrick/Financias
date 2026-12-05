# Controle Financeiro em Java

Projeto simples de controle de receitas e despesas, feito com Java puro (JDK 21).

## Requisitos
- JDK 21 instalado
- Windows, Linux ou macOS

Não precisa de Spring Boot, Docker, PostgreSQL ou Maven.

## Como executar no Windows

1. Extraia o ZIP.
2. Abra a pasta `controle-financeiro-java`.
3. Dê dois cliques em `executar.bat`.

Ou abra o PowerShell nessa pasta e execute:

```powershell
.\executar.bat
```

## Como executar pelo terminal

```powershell
javac -encoding UTF-8 -d out src/main/java/com/controlefinanceiro/*.java
java -cp out com.controlefinanceiro.Main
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
