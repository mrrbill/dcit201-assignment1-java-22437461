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

cd q3-polymorphism
javac *.java
java PayrollTest


### Question 4
cd q4-abstraction
javac *.java
java NotificationTest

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
===== EMPLOYEE DETAILS =====
Staff ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3000.00
Staff ID: EMP002 | Name: Kwame Asante | Role: Hourly | Pay: GHS 3800.00
Staff ID: EMP003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 2500.00
Staff ID: EMP004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00

===== TOTAL PAYROLL =====
Total Payroll: GHS 10500.00

===== BONUS CALCULATIONS =====
10% Bonus for Ama: GHS 300.00
20% Bonus for Ama: GHS 600.00

===== EMPLOYEE DESCRIPTIONS =====
Ama Mensah is on a fixed amount.
Kwame Asante worked 180.0 hours.
Akosua Boateng made sales of GHS 10000.00.
Yaw Owusu is on a fixed amount.
```

### Question 4 output

```text
===== SENDING NOTIFICATIONS =====
Channel: SMS | Recipient: 0241234567 | Message: Your examination results are ... | Cost: GHS 0.05
Channel: Email | Recipient: student@gmail.com | Message: Dear student, your registrati... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_123456789 | Message: You have received a new notifi... | Cost: GHS 0.00
Failed: Invalid recipient for SMS
Channel: SMS | Recipient: 0559876543 | Message: Dear student, this is an impor... | Cost: GHS 0.10

===== TOTAL NOTIFICATION COST =====
Total Cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 2027-01-05 08:00
Email scheduled for 2027-01-05 08:00
SMS scheduled for 2027-01-05 08:00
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

A. Compile-time polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class. The calculateBonus() method has two versions: one accepts an employee and calculates a 10% bonus, while the other accepts an employee and a percentage to calculate a custom bonus. Java determines which method to call based on the arguments supplied.

B. Run-time polymorphism

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. The HourlyEmployee and CommissionEmployee classes override calculatePay() and getRole(), while Intern overrides getRole(). Java determines which implementation to execute based on the actual object created.

C. Why does each employee print the correct role even though the array type is Employee[]?

Although the array is declared as Employee[], it contains objects of different subclasses. When toString() calls getRole() and calculatePay(), Java executes the overridden methods belonging to each actual object. This is called dynamic method dispatch, and it allows each employee to display the correct role and calculate their own pay.

### Question 4 answers
A. Try creating an object of Notification

```text
NotificationTest.java:62: error: Notification is abstract; cannot be instantiated
    Notification notification = new Notification(
                                ^
1 error
```
The error occurs because Notification is an abstract class. Abstract classes cannot be instantiated directly using the new keyword. They are designed to serve as parent classes for other classes. Therefore, we must create objects of concrete subclasses such as SmsNotification, EmailNotification or PushNotification

. Why is Notification an abstract class while Schedulable is an interface?
You can write:

Notification is an abstract class because all notification types share common properties such as recipient and message, as well as common functionality such as the send() method. It provides a common foundation for the notification subclasses while requiring them to implement their own channel, validation and cost methods.

Schedulable is an interface because it only defines a capability that certain notification types can perform. SMS and email notifications implement this capability, while push notifications do not. An interface allows classes to share this capability without requiring them to inherit from another parent class.

## AI use statement
I used two AI tools, Claude and ChatGPT, as learning assistants for this assignment.

ChatGPT explained the four Object-Oriented Programming concepts and guided me through writing the code line by line, including how to structure each class and what each part does. It also suggested explanations for my README answers.

Claude created the folder structure, empty Java files and README headings. It also broke down the requirements, gave me hints and short code snippets, reviewed most of my Q1, Q2 and Q4 classes, pointed out mistakes, suggested test cases and helped me use Git and GitHub.

I typed, compiled and tested the programs myself, and the outputs and compiler errors in this README are from my own computer.
