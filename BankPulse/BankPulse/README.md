# BankPulse – Console Banking Application

A beginner-friendly Java console application that manages bank accounts in memory.

## Features

- Open bank accounts with automatically generated account numbers.
- Deposit money into an existing account.
- Withdraw money with amount and balance validation.
- List all created accounts and their balances.
- Menu continues until the user chooses Exit.
- No database is used; account data is stored in an `ArrayList` and is cleared when the application exits.

## Requirements

- JDK 17 or later (uses switch expressions available in modern Java).
- Terminal or an IDE such as IntelliJ IDEA or Eclipse.

## Project structure

```text
BankPulse/
├── src/
│   └── bankpulse/
│       ├── Account.java
│       ├── Bank.java
│       └── Main.java
├── README.md
└── .gitignore
```

## Compile and run

Open a terminal in the `BankPulse` folder.

### Windows (PowerShell or Command Prompt)

```powershell
javac -d out src/bankpulse/*.java
java -cp out bankpulse.Main
```

### macOS / Linux

```bash
javac -d out src/bankpulse/*.java
java -cp out bankpulse.Main
```

## Menu

1. Open Account
2. Deposit
3. Withdraw
4. List Accounts
5. Exit

The first account number is `1001`; each new account receives the next number.

## Notes

This project is for learning basic Java, OOP, collections, loops, conditional statements, and console input. It is not intended for real banking use. For a real financial application, use `BigDecimal` for monetary values and add persistent storage, authentication, and transaction auditing.


## Internship

This project was built during the remote [Spring Boot internship](https://www.skill-me-intern.in/internships/java-spring-boot?utm_source=github&utm_medium=readme&utm_campaign=project_readme) at [SkillMe](https://www.skill-me-intern.in/?utm_source=github&utm_medium=readme). Each weekly milestone was reviewed and approved by the SkillMe team.

[![SkillMe Spring Boot internship](https://img.shields.io/static/v1?label=SkillMe&message=Spring%20Boot%20internship&color=4f46e5)](https://www.skill-me-intern.in/portfolio.html?student_id=3753)

Verified Proof of Work: https://www.skill-me-intern.in/portfolio.html?student_id=3753
