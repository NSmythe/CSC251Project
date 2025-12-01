# CSC251Project
 Repository for hosting the CSC251 Programming Project
# CSC251Project – Insurance Policy Demo

This repository contains my CSC 251 Programming Project (Part 2).

## Files

- `Policyholder.java`  
  - Stores information about the policyholder (name, age, smoking status, height, weight)  
  - Provides a method to calculate BMI and basic accessor methods.

- `Policy.java`  
  - Stores the policy number, provider name, and a `Policyholder` object.  
  - Provides a method to calculate the price of the policy based on the project specifications.

- `PolicyDemo.java`  
  - Reads policy data from `PolicyInformation.txt` using a `Scanner`.  
  - Creates `Policyholder` and `Policy` objects for each set of data.  
  - Stores the policies in an `ArrayList<Policy>`.  
  - Displays all policy information (including BMI and policy price).  
  - Displays the number of policies with a smoker and the number with a non-smoker.

- `PolicyInformation.txt`  
  - Text file containing the policy data used by `PolicyDemo`.

## How to Run

1. Compile all `.java` files:
   - `Policyholder.java`
   - `Policy.java`
   - `PolicyDemo.java`

2. Make sure `PolicyInformation.txt` is in the same folder as the compiled classes.

3. Run:
   ```bash
   java PolicyDemo
