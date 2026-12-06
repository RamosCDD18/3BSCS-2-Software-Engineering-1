public interface BankAccount {
    String showAccountType();
    Double getInterestRate();
    Double getBalance();
    String showBenefits();
    Double computeBalanceWithInterest();
    String showInfo();
}

public interface BankAccountDecorator extends BankAccount {
    void setBankAccount(BankAccount bankAccount);
}

public class Cimb {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount();
        account.setAccountNumber(1234);
        account.setAccountName("Juan Dela Cruz");
        account.setBalance(10000.0);
        System.out.println(account.showInfo());
        System.out.println("Account type: " + account.showAccountType());
        System.out.println("Interest rate: " + account.getInterestRate());
        System.out.println("New balance: " + account.computeBalanceWithInterest());
        System.out.println("Benefits: " + account.showBenefits());
        System.out.println("----------------------");
        GSave gSave = new GSave(account);
        System.out.println(gSave.showInfo());
        System.out.println("Account type: " + gSave.showAccountType());
        System.out.println("Interest rate: " + gSave.getInterestRate());
        System.out.println("New balance: " + gSave.computeBalanceWithInterest());
        System.out.println("Benefits: " + gSave.showBenefits());
        System.out.println("----------------------");
        UpSave upSave = new UpSave(account);
        System.out.println(upSave.showInfo());
        System.out.println("Account type: " + upSave.showAccountType());
        System.out.println("Interest rate: " + upSave.getInterestRate());
        System.out.println("New balance: " + upSave.computeBalanceWithInterest());
        System.out.println("Benefits: " + upSave.showBenefits());
    }
}

public class GSave implements BankAccountDecorator {
    private BankAccount bankAccount;

    public GSave(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public String showAccountType() {
        return "GSave";
    }

    @Override
    public Double getInterestRate() {
        return 0.025;
    }

    @Override
    public Double getBalance() {
        return bankAccount.getBalance();
    }

    @Override
    public String showBenefits() {
        return bankAccount.showBenefits() + ", GCash Transfer";
    }

    @Override
    public Double computeBalanceWithInterest() {
        return getBalance() + (getBalance() * getInterestRate());
    }

    @Override
    public String showInfo() {
        return bankAccount.showInfo();
    }
}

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

public class SavingsAccount implements BankAccount {
    private String accountNumber;
    private String accountName;
    private Double balance;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = String.valueOf(accountNumber);
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    @Override
    public String showAccountType() {
        return "Savings Account";
    }

    @Override
    public Double getInterestRate() {
        return 0.01;
    }

    @Override
    public Double getBalance() {
        return balance;
    }

    @Override
    public String showBenefits() {
        return "Standard Savings Account";
    }

    @Override
    public Double computeBalanceWithInterest() {
        return balance + (balance * getInterestRate());
    }

    @Override
    public String showInfo() {
        return "Account number: " + accountNumber + "\n"
                + "Account name: " + accountName + "\n"
                + "Balance: " + balance;
    }
}

public class UpSave implements BankAccountDecorator {
    private BankAccount bankAccount;

    public UpSave(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public String showAccountType() {
        return "UpSave";
    }

    @Override
    public Double getInterestRate() {
        return 0.04;
    }

    @Override
    public Double getBalance() {
        return bankAccount.getBalance();
    }

    @Override
    public String showBenefits() {
        return bankAccount.showBenefits() + ", With Insurance";
    }

    @Override
    public Double computeBalanceWithInterest() {
        return getBalance() + (getBalance() * getInterestRate());
    }

    @Override
    public String showInfo() {
        return bankAccount.showInfo();
    }
}
