# Feature: Student Grade Processing System

## 1. Overview

The system allows users to enter student marks and automatically calculates grades, averages, and pass/fail status. The goal is to simplify grade processing while ensuring accurate validation and clear feedback.

---

## 2. Functional Requirements

### 2.1 Grade Entry

- The system shall allow users to:
  - Enter student names
  - Enter student marks
- The system shall support multiple student entries in one session.

### 2.2 Input Validation

- The system shall validate that:
  - Student name is not empty
  - Marks are not empty
- The system shall verify that:
  - Marks are numeric values
  - Marks are between 0 and 100

### 2.3 Grade Calculation

- The system shall calculate grades using the following scale:
  - 80–100 → Grade A
  - 70–79 → Grade B
  - 60–69 → Grade C
  - 50–59 → Grade D
  - Below 50 → Grade F

### 2.4 Pass/Fail Determination

- The system shall:
  - Mark students as PASS when marks are 50 or above
  - Mark students as FAIL when marks are below 50

### 2.5 Average Calculation

- The system shall calculate:
  - Total marks entered
  - Average marks of all students

### 2.6 Error Handling

- If student name is empty:
  - Display: "Student name is required"
- If marks are empty:
  - Display: "Marks are required"
- If marks are invalid:
  - Display: "Enter valid marks between 0 and 100"

### 2.7 Menu Navigation

- The system MUST display a main menu with:
  - Add Student Marks
  - View Results
  - Exit
- The system shall re-display the menu after each completed action.

---

## 3. Non-Functional Requirements

### 3.1 Performance

- Grade calculation response time shall be less than 2 seconds.

### 3.2 Usability

- Error messages shall be clear and user-friendly.
- The system shall guide users with simple menu instructions.
- The system shall handle invalid menu options gracefully.

### 3.3 Reliability

- The system shall prevent crashes caused by invalid inputs.
- The system shall continue running until the user chooses Exit.

---

## 4. Edge Cases

- User enters:
  - Negative marks
  - Marks greater than 100
  - Letters instead of numbers
  - Empty input
  - Extremely long student names
  - Invalid menu options
- System must:
  - Handle invalid inputs safely
  - Display appropriate error messages
  - Re-prompt the user for correct input

---

## 5. Assumptions

- Users understand the grading scale.
- The application runs in a Java console environment.
- Student data is temporary and does not require database storage.

---

## 6. Constraints

- The system only supports console-based interaction.
- Database storage is out of scope.
- User authentication is not included.

---

## 7. AI Workflow Integration

### Step 1 — Chat AI

- ChatGPT generates:
  - Business requirements
  - Validation rules
  - Edge cases
  - Test scenarios

### Step 2 — IDE AI

- GitHub Copilot or Cursor AI generates:
  - Java classes
  - Validation methods
  - Grade calculation logic

### Step 3 — CLI Execution

- The Java application is executed in terminal/CLI.
- Outputs are tested using different input scenarios.

### Step 4 — AI Debugging Assistance

- Runtime errors or exceptions are pasted into ChatGPT.
- ChatGPT explains and suggests fixes.

---

## 8. Example Test Cases

| Input | Expected Output |
|---|---|
| 85 | Grade A |
| 72 | Grade B |
| 45 | FAIL |
| -5 | Error Message |
| abc | Invalid Input Error |

