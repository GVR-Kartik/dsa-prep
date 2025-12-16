# Pre DSA Logic Building (Java)

This repository is designed for **phase-wise and level-wise logic building before advanced DSA**.

The project follows a **clean, scalable architecture**:
- Phase → Level → Question navigation
- **One Java class per problem**
- Central registry to manage all problems
- Menu-driven execution via CLI
- Clean Git history (one commit per problem)

---

## 📂 Project Structure

```yaml
Pre DSA Prep/
│
├── README.md
└── src
    ├── Main.java
    ├── core
    │   └── Problem.java
    ├── registry
    │   └── ProblemRegistry.java
    │
    ├── phase1_conditionals
    │   └── level1
    │       ├── Q01_PositiveNegativeZero.java
    │       └── Q02_EvenOdd.java
    │
    ├── phase2_loops
    │   └── level1
    │       └── Q01_Print1To10.java
    │
    ├── phase3_recursion
    │   └── level1
    │       └── Q01_Print1ToN.java
    │
    ├── phase4_arrays
    │   └── level1
    │       └── Q01_PrintArray.java
    │
    ├── phase5_strings
    │   └── level1
    │       └── Q01_StringLength.java
    │
    └── phase6_mixed
        └── level1
            └── Q01_CheckPrime.java


How to Clone the Repository

git -version
git config --global user.name "GVR-Kartik"
git config --global user.email "gvrkartik2001@gmail.com"
git config --global --list
git init
git status

git clone [https://github.com/GVR-Kartik/dsa-prep.git](https://github.com/GVR-Kartik/dsa-prep.git)
cd dsa-prep

Compile all Java files :- javac src/**/*.java
Run the application :- java -cp src Main

➕ How to Add a New Problem
Step 1: Create a new Java class

Example (Phase 1 → Level 1):
src/phase1_conditionals/level1/Q03_DivisibleBy5.java

Step 2: Register the problem

Edit:
src/registry/ProblemRegistry.java

Step 3: Compile and Run Again
javac src/**/*.java
java -cp src Main

In bash 
javac -d out $(find src -name "*.java")
java -cp out Main