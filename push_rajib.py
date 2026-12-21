import pathlib, subprocess

repo = "https://github.com/" + "rajivshrestha-maker/CampusExpenseTrack.git"

pathlib.Path("README.md").write_text(f"""# CampusExpenseTrack

**Developer:** Rajib Shrestha (Student ID: 2025621102)  
**Course:** Mobile App Application [C] (JEIU)  
**GitHub Repository:** {repo.removesuffix('.git')}

## Overview
CampusExpenseTrack is an offline-first native Android application built with Kotlin, XML Views, Material Design 3, Room Persistence Library, and MVVM architecture. It helps university students track daily personal expenses, monitor monthly allowances, and inspect category spending breakdowns.

## Key Features
1. **Student Wallet Dashboard (`MainActivity`)**: Displays student profile (`Rajib Shrestha • 2025621102`), real-time remaining monthly allowance, visual budget progress bar, live spent/limit totals, and category spending breakdown (`Education`, `Food`, `Transport`, `Leisure`).
2. **Add Expense Form (`AddExpenseActivity`)**: Record new expenditures with item title, category spinner, dollar amount (`$`), and transaction date (`YYYY-MM-DD`).
3. **Transaction Ledger & Filtering (`HistoryActivity`)**: Search past transactions by item name, filter by category tabs (`All`, `Food`, `Transit`, `Books`), and tap any item card to view details or delete it.

## Tech Stack & Architecture
- **Language:** Kotlin
- **Architecture:** MVVM (`ExpenseViewModel`, `ExpenseRepository`, `LiveData`, `Flow`)
- **Local Database:** Android Room (`expense_database` with `user_profile` and `expenses` tables)
- **UI:** XML Layouts, ViewBinding, Material 3 Cards & ProgressBar, `RecyclerView` with `ListAdapter`

## How to Run
1. Open the `CampusExpenseTrack` folder in **Android Studio**.
2. Allow **Gradle Sync** to finish.
3. Select an Android Emulator or physical device (API 24+) and click **Run (`Shift + F10`)**.
""", encoding="utf-8")

subprocess.run(["git", "remote", "remove", "origin"], stderr=subprocess.DEVNULL)
subprocess.run(["git", "remote", "add", "origin", repo], check=True)
subprocess.run(["git", "branch", "-M", "master"], check=True)
subprocess.run(["git", "add", "."], check=True)
subprocess.run(["git", "commit", "-m", "Complete CampusExpenseTrack app with Room DB, MVVM, Emerald-Gold UI, and README"], stderr=subprocess.DEVNULL)
subprocess.run(["git", "push", "-u", "origin", "master", "--force"], check=True)
print("PUSHED SUCCESSFULLY TO:", repo)
