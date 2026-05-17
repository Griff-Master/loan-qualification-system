# Member Loan Qualification System

## Description

A Java console application that evaluates whether a member qualifies for a loan based on:

- Employment status
- Credit score
- Membership duration
- Existing loan balance
- Requested loan amount
- Repayment period

The project demonstrates Java OOP concepts such as classes, constructors, encapsulation, methods, object parameters, and returning custom objects.

---

# Features

- Loan approval and rejection system
- Loan interest calculation
- Monthly installment calculation
- Maximum loan amount validation
- Risk level classification
- Multiple rejection reasons using ArrayList
- Custom response objects

---


# Business Rules

A loan is rejected if:

- Member is not employed
- Membership is below 6 months
- Credit score is below 600
- Requested amount is invalid
- Repayment period is invalid
- Requested amount exceeds allowed limit
- Existing loan balance exceeds 50% of salary

---

# Bonus Features

- Risk level determination
- LoanBreakdown class
- Multiple validation messages

---

# Concepts Used

- Encapsulation
- Constructors
- Object-Oriented Programming
- Method Parameters
- Returning Objects
- Business Logic Separation

---

# How to Run

1. Open the project in a Java IDE
2. Compile all classes
3. Run `Main.java`

---

# Reflection Questions

## 1. Why is Member passed as a parameter to assessLoan()?

Because the method needs member information like salary, credit score, and employment status to assess the loan.

---

## 2. Why does assessLoan() return LoanAssessmentResult instead of printing directly?

Because returning an object allows the result to be reused, stored, or displayed anywhere in the application.

---

## 3. What is the difference between returning a double and returning a class object?

A double returns one value, while a class object can return multiple related values together.

---

## 4. Why is LoanCalculator separate from LoanService?

To separate calculation logic from business decision logic and keep the code clean.

---

## 5. What happens if a method returns null?

It may cause an error if the program tries to use an object that does not exist.

---

## 6. Why should fields be private?

To protect data and support encapsulation.

---

## 7. What is the role of a constructor?

A constructor initializes object values when an object is created.

---

## 8. What is the difference between object state and method behavior?

Object state is the data stored in fields, while behavior is the actions performed by methods.

---


### Screenshot Evidence
![Screenshot 1](images/Screenshot1.png)
![Screenshot 2](images/Screenshot2.png)
![Screenshot 3](images/Screenshot3.png)

---

# Author

Griffins kyei