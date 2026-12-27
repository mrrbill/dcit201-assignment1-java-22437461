# DCIT 201 Assignment 1 (Java)

## Student details

- Full name: Enoch Bill Berko
- Student ID: 22437461

## Repository link
https://github.com/mrrbill/dcit201-assignment1-java-22437461.git

## How to run

### Question 1
```text
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2
       
cd q2-inheritance
javac *.java
java VehicleTest

### Question 3


### Question 4


## Output

### Question 1 output

```text
Valid Deposit: true
Invalid Deposit: false
Wrong PIN Withdrawal: false
Successful Withdrawal: true
Successful Transfer: true
Withdrawal Above Balance: false
Additional Deposit: true
Withdrawal Above Daily Limit: false
PIN Changed: true
Withdrawal With Old PIN: false
Transfer To Same Wallet: false
PIN Change With Wrong Old PIN: false
Invalid Phone Number: Phone number must be 10 digits starting with 0
Invalid 3-Digit PIN: PIN must contain exactly 4 digits

===== FINAL WALLET DETAILS =====
Ama Mensah (024****567): GHS 6000.00
Kwame Asante (055****543): GHS 1000.00

===== TRANSACTION COUNTS =====
Ama Transactions: 4
Kwame Transactions: 1
```

### Question 2 output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle to Madina
Fare for 20 km: GHS 21.00
--------------------------------
Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
--------------------------------
Reg: GR-9012-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
--------------------------------
Reg: GR-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
--------------------------------
```

### Question 3 output

```text

```

### Question 4 output

```text

```

## README answers

### Question 1 answers
Why is there no setBalance() method?

A setBalance() method would allow someone to change the wallet balance directly without following the rules in deposit() and withdraw(). These methods validate transactions and update the transaction count. A setter could bypass those checks and cause incorrect transaction records.

Why is there no getPin() method?

The PIN is confidential and should not be accessible outside the MoMoWallet class. If someone could read it, they could use it to attempt unauthorized withdrawals or transfers. No external class needs the PIN because the wallet checks it internally.

What would happen if balance were public?

If balance were public, another class could execute:
wallet1.balance = 1000000;

This would change the wallet balance to GHS 1,000,000 without making a deposit or increasing the transaction count. It would bypass the security and transaction rules.

### Question 2 answers

 A.Class hierarchy
                 Vehicle
                    |
        -------------------------
        |          |            |
      Trotro      Taxi     IntercityBus
                                |
                              VipBus




  B. Attempt to override getRegistrationNumber()
```text
Taxi.java:37: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```
C. Explaining the error 
 The error occurs because getRegistrationNumber() was declared as final in the Vehicle class. In Java, a final method can be inherited by subclasses, but it cannot be overridden. Therefore, Taxi cannot provide its own implementation of this method. This helps protect the registration number method from being changed by subclasses


### Question 3 answers


### Question 4 answers


## AI use statement

