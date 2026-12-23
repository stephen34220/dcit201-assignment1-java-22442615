# dcit201-assignment1-java-22442615
##  Name
Dankwah Stepen Offei
## ID
22442615
## Link to repository
https://github.com/stephen34220/dcit201-assignment1-java-22442615


# Output of Encapsulation
    === Two wallets created ===
Valid deposit (6000.0): true
Invalid deposit (-50.0): false
Withdraw with wrong PIN: false
Successful withdraw (200.0): true
Transfer 300.0 from wallet1 to wallet2: true
Withdraw larger than balance: false
Withdraw exceeding DAILY_LIMIT: false
Change PIN ('1234' -> '2389'): true
Caught invalid phone number: Phone number must be 10 digits and start with 0.

=== Final Wallet States ===
Wallet 1: Ama Mensah (024****567): 5500.0
Wallet 2: Kwame Boateng (055****543): 300.0

# Output of Inheritance

    Reg: GR-1001-24 | Capacity: 12 | 20 km Fare: GHS 40.00
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | 20 km Fare: GHS 21.00
Reg: GW-4521-24 | Capacity: 4 | A/C: Yes | 20 km Fare: GHS 45.60
Reg: GT-8890-24 | Capacity: 45 | Company: STC | 20 km Fare: GHS 60.00
Reg: GR-9900-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km Fare: GHS 112.50
# Output of Polymorphism

    === Staff Payroll ===
[STF-001] Ama Mensah | Role: Salaried | Pay: GHS 4500.00
[STF-002] Kwame Boateng | Role: Hourly | Pay: GHS 4562.50
[STF-003] Efua Owusu | Role: Commission | Pay: GHS 2750.00
[STF-004] Kofi Asante | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 13012.50

Bonus for Ama Mensah (STF-001):
  Default (10%): GHS 450.00
  Custom (15.0%): GHS 675.00

=== Employee Descriptions ===
Ama Mensah is on a fixed amount.
Kwame Boateng worked 175.0 hours.
Efua Owusu made GHS 15000.00 in sales.
Kofi Asante is on a fixed amount.

# Output of Abstraction
    === Sending All Notifications ===
[SMS] Sent to 0241234567 | "Lab session moved to Room 104." | Cost: GHS 0.05
[SMS] Sent to 0559876543 | "Reminder: End-of-semester exam..." | Cost: GHS 0.10
[Email] Sent to student@st.ug.edu.gh | "Course registration closes Fri..." | Cost: GHS 0.00
[Push] Sent to tok_98a7b6c5d4e3 | "New lecture slides uploaded." | Cost: GHS 0.00
[SMS] Failed to send to '12345': invalid recipient.
Total Cost (valid notifications): GHS 0.15

=== Scheduling Eligible Valid Notifications ===
[SMS] Scheduled for 2026-12-22 08:00 to 0241234567.
[SMS] Scheduled for 2026-12-22 08:00 to 0559876543.
[Email] Scheduled for 2026-12-22 08:00 to student@st.ug.edu.gh.
## Encapsulation (`MoMoWallet JAVA`)

### Why There Is No `setBalance()`
* **Prevents arbitrary balance tampering:** A direct `setBalance(double balance)` setter would allow external code to set the balance to any arbitrary number—including negative values or free money—bypassing validation rules.
* **Enforces business rules and limits:** Balance changes should only happen through controlled operations (`deposit`, `withdraw`, and `transfer`) that check for positive amounts, sufficient funds, daily withdrawal limits (`DAILY_LIMIT`), and valid PINs.
* **Keeps state and transaction history consistent:** Controlled methods ensure `withdrawnToday` and `transactionCount` stay accurate whenever funds move.

### Why There Is No `getPin()`
* **Protects sensitive authentication data:** Exposing a getter like `getPin()` leaks the user's secret PIN to any caller or external class that holds a wallet reference.
* **Verifies without revealing:** Instead of handing out the PIN, the class validates credentials internally (for example, checking the supplied PIN in `withdraw` / `transfer` or verifying `oldPin` before updating to `newPin` in `changePin`).

### What Could Go Wrong If `balance` Were `public`
* **Direct corruption or negative balances:** Any outside code could write `wallet.balance = -500.0` or `wallet.balance = 1_000_000.0` without triggering any checks or exceptions.
* **Bypassing `withdraw()` and `transfer()` rules:** External code could subtract from `wallet.balance` directly without checking the PIN, without respecting `amount > 0`, and without enforcing `DAILY_LIMIT`.
* **Out-of-sync tracking fields:** Modifying `balance` directly could leave `withdrawnToday` and `transactionCount` out of sync with actual wallet activity, breaking auditability and daily limit enforcement.

## Class Hierarchy

```text
Vehicle
 ├── Trotro
 ├── Taxi
 └── IntercityBus
      └── VipBus
```

## Attempting to Override `getRegistrationNumber()` in `Taxi`

If you add the following override inside `Taxi.java`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

### Compiler Error

```text
Taxi.java:...: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

### Why This Happens
In `Vehicle`, `getRegistrationNumber()` is declared as `public final String getRegistrationNumber()`. In Java, the `final` keyword on a method **locks its implementation** so no subclass can override it.

That design fits the domain: a vehicle's registration number is its core identity (`private final String registrationNumber`), so subclasses like `Taxi` can read it via `super.getRegistrationNumber()` or `getRegistrationNumber()`, but they cannot alter how that identifier is defined or reported.


## Compile-Time vs. Run-Time Polymorphism (Staff Payroll)

### Compile-Time Polymorphism (Static Binding / Method Overloading)
Compile-time polymorphism occurs when the Java compiler resolves which method to call based on the **compile-time types** of the arguments and references:
* **`Payroll.calculateBonus` overloads:** `calculateBonus(Employee e)` (defaults to 10%) and `calculateBonus(Employee e, double percent)` share the same name with different parameter lists. The compiler chooses the overload at compile time based on the arguments passed.
* **Constructor overloading across classes:** Each class (`Employee`, `HourlyEmployee`, `CommissionEmployee`, `Intern`) has its own constructor signature resolved during compilation.
* **Pattern-matching / overload resolution in `Payroll.describe(Employee e)`:** Although `instanceof` checks the runtime type of `e`, the surrounding call `Payroll.describe(employee)` is bound statically to the `Employee` parameter type.

### Run-Time Polymorphism (Dynamic Dispatch / Method Overriding)
Run-time polymorphism occurs when the JVM selects the overridden method implementation based on the **actual object class in memory** at runtime, not the declared reference type:
* **`calculatePay()`:** Called on `Employee` references (in `Payroll.totalPayroll(Employee[])` and inside `Employee.toString()`), dispatching to `HourlyEmployee.calculatePay()`, `CommissionEmployee.calculatePay()`, or `Employee.calculatePay()` (used by `Employee` and `Intern`).
* **`getRole()`:** Overridden by `HourlyEmployee` (`"Hourly"`), `CommissionEmployee` (`"Commission"`), and `Intern` (`"Intern"`), while `Employee` returns `"Salaried"`.
* **`toString()`:** Invoked when printing each element of `Employee[]`, executing `Employee.toString()` which dynamically calls `getRole()` and `calculatePay()` on `this`.

### Why Each Employee Prints the Correct Role Despite `Employee[]`
In Java, an `Employee[]` array only restricts the **compile-time (static) type** of references stored in it—each slot can still hold an instance of any subclass (`HourlyEmployee`, `CommissionEmployee`, `Intern`, or `Employee`).

When `System.out.println(employee)` runs:
1. `Employee.toString()` executes on the actual object.
2. Inside `toString()`, `getRole()` and `calculatePay()` are **instance methods** (not `private`, `static`, or `final`), so the JVM uses **dynamic method dispatch** (vtable lookup) on the runtime object (`this`).
3. Because `this` is, for example, an `HourlyEmployee` or `Intern` object, the JVM invokes that subclass's `getRole()` and `calculatePay()`—even though the loop variable and array are typed as `Employee`.


## Abstraction & Design Notes (Student Notification Service)

### Attempting `new Notification(...)` in `main`

If you try to instantiate `Notification` directly:

```java
Notification n = new Notification("0241234567", "Test notice");
```

#### Compiler Error

```text
NotificationTest.java:...: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Test notice");
                         ^
1 error
```

#### Why This Happens
`Notification` is declared `abstract` and defines abstract methods (`getChannel()`, `isValidRecipient()`, and `getCost()`) with no channel-specific implementations. Java forbids creating a direct instance of an abstract class because there would be no concrete behavior for those operations. Instead, you instantiate concrete subclasses (`SmsNotification`, `EmailNotification`, or `PushNotification`) and can reference them through a `Notification` type.

### Why `Notification` Is an Abstract Class While `Schedulable` Is an Interface

* **`Notification` (Abstract Class — shared state & template flow):** All notifications share core fields (`recipient`, `message`), validation/getter logic, and the `public final String send()` template method that enforces the send workflow. An abstract class lets you hold that state and invariant behavior in one place while forcing subclasses to supply channel-specific rules.
* **`Schedulable` (Interface — optional capability contract):** Scheduling is a capability rather than a universal trait of every notification (`PushNotification` is not schedulable, whereas `SmsNotification` and `EmailNotification` are). Using an interface expresses *"can be scheduled"* without forcing non-schedulable channels to inherit scheduling methods or cluttering the single-inheritance hierarchy.