# CIMB Savings Accounts - Decorator Pattern

## Problem Statement

CIMB is a digital bank that offers GSave and UpSave savings accounts. As with a typical Savings Account, it contains accountNumber, accountName, and a balance for that account.

The typical savings account offers an interest rate of 1%.
The benefits of the typical savings account is the same with the "Standard Savings Account" as compared to other banks.

The GSave account offers an interest rate of 2.5%.
Benefits include the "Standard Savings Account" plus access to "GCash transfer".

The UpSave account offers the highest interest rate of 4.0%.
Benefits include the "Standard Savings Account" plus "with Insurance".

Develop a decorator pattern approach that will implement the given UML diagram.

### Method descriptions

1. `showAccountType()` - Either returns "Savings Account", "GSave" or "UpSave"
2. `getInterestRate()` - Either returns 1% for Savings Account; 2.5% for GSave; 4.0% UpSave
3. `getBalance()` - Returns the balance of the account set.
4. `showBenefits()` - Either returns "Standard Savings Account" for Savings Account; benefits offered by savings account + "GCash Transfer"; benefits offered by savings account + "With Insurance"
5. `computeBalanceWithInterest()` - returns new balance by computing the balance plus the interest depending on the interest rate.
6. `showInfo()` - Returns details of account number, account name, and balance.

`BankAccountDecorator` must be an interface. No methods other than those in the diagram were added (setters and getters are allowed).

## UML Class Diagram

```mermaid
classDiagram
    class BankAccount {
        <<interface>>
        +showAccountType() String
        +getInterestRate() Double
        +getBalance() Double
        +showBenefits() String
        +computeBalanceWithInterest() Double
        +showInfo() String
    }
    class BankAccountDecorator {
        <<interface>>
        +setBankAccount(BankAccount) void
    }
    class SavingsAccount {
        -accountNumber String
        -accountName String
        -balance Double
    }
    class GSave {
        -bankAccount BankAccount
    }
    class UpSave {
        -bankAccount BankAccount
    }
    class Cimb {
        +main(String[] args)$ void
    }

    BankAccount <|-- BankAccountDecorator
    BankAccount <|.. SavingsAccount
    BankAccountDecorator <|.. GSave
    BankAccountDecorator <|.. UpSave
    BankAccountDecorator o-- BankAccount : wraps
    Cimb ..> BankAccount : uses
```

## Files

| File | Description |
|------|-------------|
| `BankAccount.java` | Component interface |
| `BankAccountDecorator.java` | Decorator interface (extends `BankAccount`) |
| `SavingsAccount.java` | Concrete component |
| `GSave.java` | Concrete decorator (2.5%, adds GCash Transfer) |
| `UpSave.java` | Concrete decorator (4.0%, adds With Insurance) |
| `Cimb.java` | Main class (given code, unmodified) |

## How to run

```
javac *.java
java Cimb
```

## Sample Output

```
Account number: 1234
Account name: Juan Dela Cruz
Balance: 10000.0
Account type: Savings Account
Interest rate: 0.01
New balance: 10100.0
Benefits: Standard Savings Account
----------------------
Account number: 1234
Account name: Juan Dela Cruz
Balance: 10000.0
Account type: GSave
Interest rate: 0.025
New balance: 10250.0
Benefits: Standard Savings Account, GCash Transfer
----------------------
Account number: 1234
Account name: Juan Dela Cruz
Balance: 10000.0
Account type: UpSave
Interest rate: 0.04
New balance: 10400.0
Benefits: Standard Savings Account, With Insurance
```
