# OOPU UML Practicals (25, 26, 27)

---

## Practical 25: Use Case Diagram — Hotel Management System

### Visual Diagram

```mermaid
flowchart LR
    Guest["Guest"]
    Receptionist["Receptionist"]
    Housekeeping["Housekeeping Staff"]
    Manager["Manager"]
    PaymentGW["Payment Gateway"]

    subgraph HMS["Hotel Management System"]
        UC1(["Search & Check Room Availability"])
        UC2(["Book Room"])
        UC3(["Cancel Booking"])
        UC4(["Check-In Guest"])
        UC5(["Check-Out Guest"])
        UC6(["Make Payment"])
        UC7(["Generate Bill"])
        UC8(["Order Room Service"])
        UC9(["Update Room Cleaning Status"])
        UC10(["Manage Staff & View Reports"])
    end

    Guest --> UC1
    Guest --> UC2
    Guest --> UC3
    Guest --> UC8
    Guest --> UC6

    Receptionist --> UC1
    Receptionist --> UC2
    Receptionist --> UC3
    Receptionist --> UC4
    Receptionist --> UC5
    Receptionist --> UC7

    Housekeeping --> UC9
    Manager --> UC10

    UC2 -.->|"&lt;&lt;include&gt;&gt;"| UC1
    UC5 -.->|"&lt;&lt;include&gt;&gt;"| UC7
    UC7 -.->|"&lt;&lt;include&gt;&gt;"| UC6
    UC3 -.->|"&lt;&lt;extend&gt;&gt;"| UC2

    UC6 --> PaymentGW
```

*(Note: In standard UML, `<<include>>` and `<<extend>>` use dashed arrows; `Guest`, `Receptionist`, `Housekeeping Staff`, `Manager`, and `Payment Gateway` are drawn as stick-figure actors outside the system boundary rectangle, and `UC1`–`UC10` are drawn as ovals inside the rectangle.)*

### Step-by-Step Guide (StarUML / draw.io / Notebook)

1. **Draw the System Boundary**: Draw a large vertical rectangle and title it **Hotel Management System** at the top.
2. **Add Actors (outside the rectangle)**:
   - Left side (Primary Actors): **Guest**, **Receptionist**, **Housekeeping Staff**, **Manager**.
   - Right side (Secondary Actor): **Payment Gateway**.
3. **Add Use Cases (ovals inside the rectangle)**:
   - `Search & Check Room Availability`, `Book Room`, `Cancel Booking`, `Check-In Guest`, `Check-Out Guest`, `Generate Bill`, `Make Payment`, `Order Room Service`, `Update Room Cleaning Status`, `Manage Staff & View Reports`.
4. **Draw Association Lines (solid lines)**:
   - Connect **Guest** to Search Room, Book Room, Cancel Booking, Order Room Service, Make Payment.
   - Connect **Receptionist** to Search Room, Book Room, Cancel Booking, Check-In, Check-Out, Generate Bill.
   - Connect **Housekeeping Staff** to Update Room Cleaning Status.
   - Connect **Manager** to Manage Staff & View Reports.
   - Connect **Make Payment** to **Payment Gateway**.
5. **Add `<<include>>` and `<<extend>>` (dashed arrows)**:
   - `Book Room` `-- <<include>> -->` `Search & Check Room Availability` (booking always requires checking availability).
   - `Check-Out Guest` `-- <<include>> -->` `Generate Bill`.
   - `Generate Bill` `-- <<include>> -->` `Make Payment`.
   - `Cancel Booking` `-- <<extend>> -->` `Book Room` (optional cancellation of an existing booking).

---

## Practical 26: Class Diagram — Bank Management System

### Visual Diagram

```mermaid
classDiagram
    class Bank {
        -String bankName
        -String branchCode
        -String ifscCode
        +addCustomer()
        +openAccount()
        +closeAccount()
    }

    class Customer {
        -int customerId
        -String name
        -String address
        -String phone
        +register()
        +updateProfile()
        +viewAccounts()
    }

    class Account {
        #long accountNumber
        #double balance
        +deposit(double amount)
        +withdraw(double amount)
        +checkBalance() double
    }

    class SavingsAccount {
        -double interestRate
        +calculateInterest() double
    }

    class CurrentAccount {
        -double overdraftLimit
        +checkOverdraft() boolean
    }

    class Transaction {
        -int transactionId
        -String date
        -String type
        -double amount
        +processTransaction()
        +printReceipt()
    }

    class Loan {
        -int loanId
        -double loanAmount
        -double interestRate
        -int tenureMonths
        +applyLoan()
        +calculateEMI() double
    }

    Bank "1" *-- "*" Customer : manages
    Customer "1" --> "1..*" Account : owns
    Account <|-- SavingsAccount
    Account <|-- CurrentAccount
    Account "1" --> "*" Transaction : records
    Customer "1" --> "*" Loan : borrows
```

### Step-by-Step Guide (StarUML / draw.io / Notebook)

1. **Draw Class Boxes**: Each class is a 3-part rectangle:
   - Top section: **Class Name**
   - Middle section: **Attributes** (`-` private, `#` protected, `+` public)
   - Bottom section: **Methods**
2. **Create the 7 Classes**:
   - `Bank`, `Customer`, `Account`, `SavingsAccount`, `CurrentAccount`, `Transaction`, `Loan`.
3. **Draw Relationships**:
   - **Composition** (filled diamond at `Bank`): `Bank (1)` `◆───` `Customer (*)`.
   - **Association** (solid line/arrow): `Customer (1)` `───>` `Account (1..*)`, `Account (1)` `───>` `Transaction (*)`, `Customer (1)` `───>` `Loan (*)`.
   - **Generalization / Inheritance** (hollow triangle arrow pointing to parent `Account`): from `SavingsAccount` to `Account` and `CurrentAccount` to `Account`.
4. **Mark Multiplicities**: Write `1`, `*`, `1..*` near the ends of the lines.

---

## Practical 27: Sequence Diagram — Issuing a Book in Library Management System

### Visual Diagram

```mermaid
sequenceDiagram
    actor Member
    participant Librarian
    participant System as LibrarySystem
    participant Book as BookCatalog
    participant Record as IssueRecord

    Member->>Librarian: Request to issue book (Member ID, Book ID)
    Librarian->>System: enterIssueDetails(memberId, bookId)
    System->>System: validateMember(memberId)
    System->>Book: checkAvailability(bookId)
    Book-->>System: availabilityStatus

    alt Book is Available and Member Eligible
        System->>Book: updateStatus("Issued")
        Book-->>System: statusUpdated
        System->>Record: createIssueEntry(memberId, bookId, issueDate, dueDate)
        Record-->>System: issueId / confirmation
        System-->>Librarian: displayIssueSlip(issueId, dueDate)
        Librarian-->>Member: Hand over book and due-date slip
    else Book Unavailable or Member Limit Exceeded
        System-->>Librarian: displayError("Cannot issue book")
        Librarian-->>Member: Inform issue request declined
    end
```

### Step-by-Step Guide (StarUML / draw.io / Notebook)

1. **Place Participants Across the Top (left to right)**:
   - Stick figure for **Member** (Student), then rectangles for **Librarian**, **LibrarySystem**, **BookCatalog**, **IssueRecord**.
2. **Draw Lifelines**: Draw vertical dashed lines downward from each participant.
3. **Draw Messages (top to bottom in time order)**:
   - Solid arrow `──>` for synchronous calls (`Request to issue book`, `enterIssueDetails`, `checkAvailability`, `updateStatus`, `createIssueEntry`).
   - Dashed arrow `<--` for return/response messages (`availabilityStatus`, `statusUpdated`, `confirmation`, `displayIssueSlip`).
4. **Add Activation Bars**: Draw thin vertical rectangles on the lifelines while each object is actively processing a message.
5. **Draw the `alt` Combined Fragment Box**:
   - Draw a big rectangle around the conditional steps with `alt` in a small top-left pentagon tab.
   - Upper half: `[Book is Available and Member Eligible]` -> update status, create issue record, hand over book.
   - Horizontal dashed divider line, then lower half: `[Book Unavailable or Member Limit Exceeded]` -> show error and decline request.
