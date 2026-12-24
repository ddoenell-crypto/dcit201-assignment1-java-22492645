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

## Question 3: Polymorphism

## Question 4: Abstraction

## AI usage

I used Claude to generate the Q1 code and README answer, and to guide me.