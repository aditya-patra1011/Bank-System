A simple **Java Swing-based** Bank Management System with a graphical user interface (GUI) that allows users to create accounts, deposit/withdraw money, check balance, and save transaction logs to a file.

---

## 🖥️ Features

- **Create Account** — Set up a new bank account with a name and account number
- **Deposit** — Add money to the account balance
- **Withdraw** — Withdraw money with insufficient balance protection
- **Check Balance** — View the current account balance at any time
- **Save Data** — Save the full transaction log to a `bankdata.txt` file
- **Transaction Log** — All actions are displayed in a real-time log inside the app

---

## 🛠️ Tech Stack

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![VS Code](https://img.shields.io/badge/VS%20Code-007ACC.svg?style=for-the-badge&logo=visual-studio-code&logoColor=white)

- **Language**: Java
- **GUI Library**: Java Swing (`javax.swing`)
- **File Handling**: `java.io.FileWriter`

---

## 📁 Project Structure

```
BankSystem/
├── BankSystem.java     # Main source file with GUI and logic
└── bankdata.txt        # Auto-generated transaction log (created on Save)
```

---

## 🚀 How to Run

**1. Clone the repository**
```
git clone https://github.com/yourusername/BankSystem.git
cd BankSystem
```

**2. Compile the Java file**
```
javac BankSystem.java
```

**3. Run the program**
```
java BankSystem
```

> Make sure you have **JDK installed**. Download it from [https://adoptium.net](https://adoptium.net)

---

## 📋 Sample Output (`bankdata.txt`)

```
Account Created Successfully
Name: Aditya
Account No: 1234567890
Deposited: ₹2000.0
Current Balance: ₹2000.0
Deposited: ₹2000.0
Current Balance: ₹4000.0
```

---

## 📌 Notes

- Amount must be a **valid positive number**, otherwise an error popup will appear
- Withdrawal is **blocked** if the amount exceeds the current balance
- Transaction data is saved locally to `bankdata.txt` using the **Save** button

---

## 👨‍💻 Author

**M. Aditya Patra**  
2nd Year B.Tech CSE Student — D.Y. Patil International University, Pune  
[![GitHub](https://img.shields.io/badge/github-%23121011.svg?style=for-the-badge&logo=github&logoColor=white)](https://github.com/yourusername)
