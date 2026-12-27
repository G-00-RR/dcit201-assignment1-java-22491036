# DCIT 201 Assignment 1 (Java)

**Name:** RAZAK RAKIB
**Student ID:** 22491036
**Repository:** https://github.com/YOUR_USERNAME/dcit201-assignment1-java-YOUR_ID

Requires JDK 16 or newer. Run each question from inside its own folder.

## Q1: Encapsulation

```
cd q1-encapsulation
javac *.java
java WalletTest
```
Output:

```
Deposit 8000: true
Deposit -50 (should fail): false
Withdraw with wrong PIN (should fail): false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null (should fail): false
Transfer to self (should fail): false
Kofi withdraws 1000, more than balance (should fail): false
Withdraw 4500, over daily limit (should fail): false
Change PIN with wrong old PIN (should fail): false
Change PIN to 12 (should fail): false
Change PIN to 4321: true
Old PIN after change (should fail): false
New PIN after change: true
Caught invalid phone: Phone number must be 10 digits starting with 0
Caught invalid PIN: PIN must be exactly 4 digits
Ama's transactions: 4
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

### In your README
There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules. There is no `getPin()` because the PIN is a secret: the wallet only needs to check a PIN, never reveal it. If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, skipping the PIN check, the daily limit and the transaction count.

## Q2: Inheritance

```
cd q2-inheritance
javac *.java
java VehicleTest
```
Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00

Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-1357-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Class hierarchy
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```
### Overriding getRegistrationNumber() in Taxi
```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass may override it. This guarantees every vehicle reports its registration number the same way.

## Q3: Polymorphism

```
cd q3-polymorphism
javac *.java
java PayrollTest
```
Output:

```
E001 | Akosua Owusu | Salaried | GHS 4000.00
E002 | Yaw Darko | Hourly | GHS 3500.00
E003 | Efua Asante | Commission | GHS 2750.00
E004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Default bonus for Akosua Owusu: GHS 400.00
15% bonus for Akosua Owusu: GHS 600.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 15000.00
Kwame Ofori is on a fixed amount
```

### In README
Compile-time polymorphism is the overloading of `Payroll.calculateBonus`: the compiler picks a version from the arguments. Run-time polymorphism is the overriding of `calculatePay()` and `getRole()`, including the calls made inside `toString()` and `totalPayroll()`. Each role prints correctly because Java chooses an overridden method from the object's actual class at run time, not from the type of the variable or array (dynamic dispatch).

## Q4: Abstraction

```
cd q4-abstraction
javac *.java
java NotificationTest
```
Output:

```
SMS to 0241234567: Lectures resume on Monday. (GHS 0.05)
SMS to 0209876543: Reminder: Reminder: Reminder: ... (GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to ama@st.ug.edu.gh: Your assignment deadline is th... (GHS 0.00)
FAILED: invalid Email recipient: ama.example@com
Push to tok_abc12345: New results are out. (GHS 0.00)
FAILED: invalid Push recipient: tok_1
Total cost: GHS 0.15
--- Scheduling ---
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

### In README
Compiler error from `new Notification("x", "y")`:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```

`Notification` is abstract: it has methods with no body, so Java does not allow an object of it. It is an abstract class because all notifications are a kind of notification and share fields, a constructor and `send()`. `Schedulable` is an interface because it is only an ability that some notifications have (SMS and email, not push), and it shares no state.
