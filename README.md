# Epifi Android Programming Test

Android implementation of the **Bank Registration Use Case** using **Kotlin**, **Jetpack Compose**, and **MVVM Architecture**.

---

##  Features

- ✅ Client-side PAN validation
- ✅ Date of Birth validation
- ✅ Next button enabled only when all inputs are valid
- ✅ Success Toast on submission
- ✅ Activity closes on successful submission
- ✅ "I don't have a PAN" exits the screen
- ✅ Responsive Jetpack Compose UI
- ✅ Unit tests for validation logic

---

##  Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- StateFlow
- Coroutines
- JUnit

---

## Validation Rules

### PAN Number

- First 5 uppercase alphabets
- Next 4 digits
- Last 1 uppercase alphabet

Example:

```
ABCDE1234F
```

### Date of Birth

- Valid calendar date
- Leap year supported
- Future dates are rejected

---

## Author

Rahul Dharmkar