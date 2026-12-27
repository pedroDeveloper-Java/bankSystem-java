# Bank System in Java

A console-based banking simulation application developed in Java. This project allows users to set up an account with an initial balance and perform basic financial transactions through a command-line interface.

## Features

- **Account Setup:** Define a numeric user ID and an initial balance upon starting the application.
- **Make Payments:** Deduct funds from the account after confirming the user ID and validating available balance.
- **Receive Funds:** Add funds to the account with input validation to prevent zero or negative deposits.
- **Account Overview:** Display the user ID and current formatted balance.
- **Transaction History:** View a chronological list of all approved payments and incoming funds.
- **Input Validation:** Handles invalid data types using exception handling (`InputMismatchException`) to prevent unexpected crashes.

## Technologies Used

- **Java** (JDK 14 or higher recommended for switch expressions)
- `java.math.BigDecimal` for precise financial and currency calculations
- `java.util.ArrayList` for storing transaction records
- `java.util.Scanner` for reading user input from the console

## Project Structure

```text
bankSystem-java/
└── src/
    ├── Main.java       # Application entry point
    ├── Menu.java       # Handles initial account setup and main menu loop
    └── Choosing.java   # Manages account state, transactions, and ID verification
```

## How to Run

1. Clone this repository to your local machine:
   ```bash
   git clone https://github.com/pedroDeveloper-java/bankSystem-java.git
   ```

2. Navigate to the source directory:
   ```bash
   cd bankSystem-java/src
   ```

3. Compile the Java files:
   ```bash
   javac Main.java Menu.java Choosing.java
   ```

4. Run the application:
   ```bash
   java Main
   ```

## Author

Developed by [pedroDeveloper-Java](https://github.com).
