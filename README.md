# Recurring Deposit (RD) Interest Calculator

## Project Objective
This is a **console-based Java application** that helps a bank clerk compute the maturity amount for a **Recurring Deposit (RD)** account for a given tenure of **5 or 10 years**.  

The application calculates:
- Total amount deposited by the client
- Total interest earned using **quarterly compounding**
- Maturity amount (Deposited Amount + Interest)

---

## About Recurring Deposit
Recurring Deposit (RD) is a savings scheme offered by banks where customers deposit a **fixed amount every month** for a fixed tenure, and banks provide interest at a predetermined rate.  
This project simulates that process by taking inputs (tenure, principal, age, gender) and calculating the maturity amount.

---

## System Design

### Package Structure
com.wipro.bank.acc → Account related classes
com.wipro.bank.exception → User-defined exceptions
com.wipro.bank.service → Validation and calculation services
com.wipro.bank.main → Main class to test the application

### Packages & Classes

#### `com.wipro.bank.exception`
- **BankValidationException**
  - Custom exception class
  - `toString()` returns **"Invalid Data"**

#### `com.wipro.bank.acc`
- **Account (Abstract Class)**
  - Variables: `int tenure`, `float principal`, `float rateOfInterest`
  - Methods:
    - `setInterest(int age, String gender)` → Sets interest rate based on gender & age
    - `calculateMaturityAmount(float totalPrincipalDeposited, float maturityInterest)` → Returns maturity amount
    - `abstract float calculateInterest()` → Calculates interest
    - `abstract float calculateAmountDeposited()` → Calculates total deposit

- **RDAccount (Inherits Account)**
  - Constructor: `RDAccount(int tenure, float principal)`
  - Implements:
    - `calculateAmountDeposited()` → Returns total deposits (Principal × Tenure × 12)
    - `calculateInterest()` → Calculates **quarterly compounding interest** using formula:
    -  P * (((1+r/n)^nt) - 1)

#### `com.wipro.bank.service`
- **BankService**
  - `validateData(float principal, int tenure, int age, String gender)`  
    - Validates inputs  
    - Rules:
      - Principal ≥ 500
      - Tenure = 5 or 10
      - Gender = male/female (case-insensitive)
      - Age between 1–100
    - Throws `BankValidationException` if invalid
  - `calculate(float principal, int tenure, int age, String gender)`  
    - If valid → Creates `RDAccount`, sets interest rate, calculates:
      - Interest
      - Deposited Amount
      - Maturity Amount
    - Prints results

#### `com.wipro.bank.main`
- **MainClass**
  → Gets input (tenure, principal, age, gender) and invokes `BankService.calculate()`

---

## Example Calculation

For **Principal = ₹1000/month**, **Tenure = 5 years (60 months)**, **Rate = 9.8%**:  
- Total Deposited = ₹60,000  
- Total Interest ≈ ₹17,491.52  
- **Maturity Amount = ₹77,491.52**

---

