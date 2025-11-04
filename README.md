# What's-for-Dinner
CS501 (Asgn5-Q1)

# What's for Dinner?

A 3-screen **Jetpack Compose navigation app** for browsing, viewing, and adding user-defined recipes.  

---

## Features
- Home screen: LazyColumn list of recipe names.
- **Detail screen**: View recipe details passed via route arguments.
- **Add Recipe screen**: Form to add new recipes with basic state handling.
- BottomNavigation bar with Home, Add, and Settings tabs.
- Smooth navigation with controlled backstack behavior.
- Persistent state during navigation using ViewModel.
- Use of Scaffold for consistent layout and style.

---

## App Structure

| Screen | Description |
|---------|-------------|
| **Home** | Displays a scrollable list of all saved recipes (`LazyColumn`) using cards. Each recipe is clickable to open its details. |
| **Add Recipe** | Lets users create new recipes via `OutlinedTextField` form and submit to ViewModel. |
| **Detail** | Shows full recipe details (title, ingredients, steps) passed using navigation route arguments. |
| **Settings** | Placeholder screen with TopAppBar for consistent design. |


---

## AI Documentation
**How AI was used:**  
- AI assisted in improving Material 3 styling, and navigation logic.  

**Where AI misunderstood navigation:**  
- Initially, AI suggested using `navigate("home")` for returning to Home.  
  This caused the app to reopen `detail/{id}` instead of the full list.
  (e.g. `nav.navigate(Routes.Home.route) {
    popUpTo(nav.graph.startDestinationId) {
        saveState = true
    }
    launchSingleTop = true
    restoreState = true
}`) To fix i replace it with `if (screen == Routes.Home) {
    nav.popBackStack(Routes.Home.route, inclusive = false)
} else {
    nav.navigate(screen.route) {
        popUpTo(nav.graph.startDestinationId) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}` to ensure the back stack resets properly.

---
## 🛠️ How to Run
Clone repo  
   ```bash
   git clone https://github.com/JerryBLT/Whats-for-Dinner.git
  ```
---
## Contribution
Feel free to submit issues or pull requests for fixes or improvements!

---
## License
This project is licensed under the MIT License. See LICENSE for details.

---
## Contact
- `Name`: Jerry Teixeira
- `Email`: jerrybt@bu.edu


