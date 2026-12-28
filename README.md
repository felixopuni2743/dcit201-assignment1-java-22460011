\# DCIT 201 Assignment 1: OOP Principles in Java



\- \*\*Name:\*\* Felix Opuni Boadu

\- \*\*Student ID:\*\* 22460011

\- \*\*Repository:\*\* https://github.com/felixopuni2743/dcit201-assignment1-java-22460011



\## Question 1: Encapsulation



\### How to run



```

cd q1-encapsulation

javac \*.java

java WalletTest

```



\### Output



```

Deposit 1000: true

Withdraw 200 with wrong PIN: false

Withdraw 200 with right PIN: true

Transfer 300 to Ama: true

Transfer 100 to null: false

Transfer 100 to itself: false

Change PIN with wrong old PIN: false

Change PIN to too short PIN: false

Change PIN correctly: true

Withdraw 50 with old PIN: false

Invalid deposit -50: false

Withdraw 1000, more than balance: false

Deposit 10000: true

Withdraw 4600, over daily limit: false

Invalid phone number caught: Phone number must be 10 digits starting with 0

Felix Opuni Boadu (024\*\*\*\*567): GHS 10500.00

Ama Mensah (055\*\*\*\*543): GHS 300.00

```



\### Why there is no setBalance() or getPin()



There is no `setBalance()` because the balance should only change through `deposit()`, `withdraw()` and `transfer()`, which check the rules first.



There is no `getPin()` because the PIN is secret, and if other code could read it, anyone could use it to withdraw or transfer money from the wallet.



If `balance` were public, someone could change it directly to any amount, for example `wallet.balance = 1000000;`, without depositing any real money. This would be a problem because the money in the app would not match the real money, and people could create money for free or steal from the company.



\## Question 2: Inheritance



\### How to run



```

cd q2-inheritance

javac \*.java

java VehicleTest

```



\### Output



```

Reg: GR-1000-24 | Capacity: 10

Fare for 20 km: GHS 35.00

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle

Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes

Fare for 20 km: GHS 48.00

Reg: GR-9012-24 | Capacity: 45 | Company: STC

Fare for 20 km: GHS 60.00

Reg: GR-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes

Fare for 20 km: GHS 120.00

```



\### Class hierarchy



```

Vehicle

├── Trotro

├── Taxi

└── IntercityBus

&#x20;   └── VipBus

```



\### Overriding getRegistrationNumber() in Taxi



I tried to override `getRegistrationNumber()` in `Taxi` and got this error:



```

q2-inheritance\\Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle

&#x20;   public String getRegistrationNumber() {

&#x20;                 ^

&#x20; overridden method is final

1 error

```



WRITE YOUR EXPLANATION HERE



\# DCIT 201 Assignment 1: OOP Principles in Java



\- \*\*Name:\*\* Felix Opuni Boadu

\- \*\*Student ID:\*\* 22460011

\- \*\*Repository:\*\* https://github.com/felixopuni2743/dcit201-assignment1-java-22460011



\## Question 1: Encapsulation



\### How to run



```

cd q1-encapsulation

javac \*.java

java WalletTest

```



\### Output



```

Deposit 1000: true

Withdraw 200 with wrong PIN: false

Withdraw 200 with right PIN: true

Transfer 300 to Ama: true

Transfer 100 to null: false

Transfer 100 to itself: false

Change PIN with wrong old PIN: false

Change PIN to too short PIN: false

Change PIN correctly: true

Withdraw 50 with old PIN: false

Invalid deposit -50: false

Withdraw 1000, more than balance: false

Deposit 10000: true

Withdraw 4600, over daily limit: false

Invalid phone number caught: Phone number must be 10 digits starting with 0

Felix Opuni Boadu (024\*\*\*\*567): GHS 10500.00

Ama Mensah (055\*\*\*\*543): GHS 300.00

```



\### Why there is no setBalance() or getPin()



There is no `setBalance()` because the balance should only change through `deposit()`, `withdraw()` and `transfer()`, which check the rules first.



There is no `getPin()` because the PIN is secret, and if other code could read it, anyone could use it to withdraw or transfer money from the wallet.



If `balance` were public, someone could change it directly to any amount, for example `wallet.balance = 1000000;`, without depositing any real money. This would be a problem because the money in the app would not match the real money, and people could create money for free or steal from the company.



\## Question 2: Inheritance



\### How to run



```

cd q2-inheritance

javac \*.java

java VehicleTest

```



\### Output



```

Reg: GR-1000-24 | Capacity: 10

Fare for 20 km: GHS 35.00

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle

Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes

Fare for 20 km: GHS 48.00

Reg: GR-9012-24 | Capacity: 45 | Company: STC

Fare for 20 km: GHS 60.00

Reg: GR-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes

Fare for 20 km: GHS 120.00

```



\### Class hierarchy



```

Vehicle

├── Trotro

├── Taxi

└── IntercityBus

&#x20;   └── VipBus

```



\### Overriding getRegistrationNumber() in Taxi



I tried to override `getRegistrationNumber()` in `Taxi` and got this error:



```

q2-inheritance\\Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle

&#x20;   public String getRegistrationNumber() {

&#x20;                 ^

&#x20; overridden method is final

1 error

```



Java gives this error because `getRegistrationNumber()` is marked `final` in Vehicle, and a `final` method cannot be overridden. A subclass can still use `getRegistrationNumber()`, but it can't change how it works or replace it with its own version. This makes sense for registration numbers because a vehicle's registration number should always be the real one it was created with, and no subclass should be able to fake it or return a different one like `"TAXI"`.





\## AI statement



I used Claude (an AI assistant) for this assignment. It explained the concepts,

gave me outlines and step-by-step notes for each method, reviewed my code,

suggested what to test, and guided me through Git and the layout of this README.

