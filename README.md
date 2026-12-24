# DCIT 201 Assignment 1

Name: DAVID DOE

Student ID: 22492645

Repository: https://github.com/ddoenell-crypto/dcit201-assignment1-java-22492645

## How to run

Open a terminal in the question's folder, then run:

    javac *.java
    java WalletTest

## Question 1: Encapsulation

Output:

```
Deposit 8000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 1000 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws 2000 (more than balance): false
Withdraw 4000 (over daily limit): false
Change PIN: true
Old PIN after change: false
Caught: Invalid phone number
Ama's transactions: 3
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (020****543): GHS 1000.00
```

There is no setBalance() so that the balance can only change through deposit, withdraw and transfer, which check the rules. There is no getPin() so that other code cannot read the PIN and use it. If balance were public, any code could set it to any amount, even a negative one, skipping all the checks.

## Question 2: Inheritance

Run: `java VehicleTest`

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 70.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

Class hierarchy:

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Compiler error when overriding getRegistrationNumber() in Taxi:

```
Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The error happens because getRegistrationNumber() is declared final in Vehicle. A final method cannot be overridden, so no subclass can change how the registration number is returned.

## Question 3: Polymorphism

Run: `java PayrollTest`

Output:

```
S001 | Ama Mensah | Salaried | GHS 4000.00
H002 | Kofi Boateng | Hourly | GHS 3500.00
C003 | Esi Owusu | Commission | GHS 3500.00
I004 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 12200.00
Bonus at 10%: GHS 400.00
Bonus at 15%: GHS 600.00
Ama Mensah is on a fixed amount.
Kofi Boateng worked 170.0 hours.
Esi Owusu sold GHS 30000.00.
Yaw Asante is on a fixed amount.
```

Compile-time polymorphism is shown by the two overloaded calculateBonus methods in Payroll, because the compiler chooses one from the arguments. Run-time polymorphism is shown by the overridden calculatePay() and getRole() methods.

Each employee prints the correct role even though the array type is Employee[], because Java chooses the overridden method from the actual object at run time, not from the type of the array.

## Question 4: Abstraction

Run: `java NotificationTest`

Output:

```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to ama@st.ug.edu.gh: Your results are now available... (GHS 0.00)
Push to tok_abc12345: Library closes at 9pm today. (GHS 0.00)
FAILED: invalid recipient for SMS: 12345
SMS to 0209876543: Reminder: the DCIT 201 assignm... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-10 08:00
SMS to 0209876543 scheduled for 2027-01-10 08:00
```

Compiler error when trying new Notification(...):

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

This happens because Notification is an abstract class with methods that have no body, so Java does not allow an object to be created from it directly. Only its subclasses can be created.

Notification is an abstract class because all notifications share fields, a constructor, getters and the send() method. Schedulable is an interface because it only describes an ability that some notifications have and others, like push, do not.

## AI usage

I used Claude to generate code and README answers, and to guide me.