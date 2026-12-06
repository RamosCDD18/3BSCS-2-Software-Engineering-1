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

