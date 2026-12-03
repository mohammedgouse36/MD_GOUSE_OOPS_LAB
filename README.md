# MD GOUSE — Java OOPS Lab Programs

A collection of simple, exam-oriented Java programs demonstrating core Object-Oriented Programming concepts. Each completed question has its own folder containing source code and a PNG capture of the program output.

## Programs included

| Folder | Concepts demonstrated |
|---|---|
| `01_Student_Class` | Classes, objects, input and display using multiple objects |
| `02_Book_Class` | Constructors, method overloading, static counter, returning the costlier object |
| `03a_Energy_Source` | Abstract class, inheritance, overriding and dynamic method dispatch |
| `03b_Parking_Charge` | Interface, implementation and runtime polymorphism |
| `04_Packages` | User-defined `transaction` and `reports` packages and imports |
| `05_Railway_Reservation` | Custom exception, multiple catch clauses and finally block |
| `07_Email_String_Operations` | String length, substring, comparison, lowercase, startsWith, endsWith, replace, contains and trim |

## Pending questions

`06_Open_Ended_Exercises` and `08_CIE_Lab_Test_1` are intentionally pending until the questions are provided. No questions or outputs have been fabricated for these sections.

## Requirements

- JDK 8 or newer (tested with JDK 21)
- Terminal / Command Prompt

## Compile and run

For a normal single-file program, open its folder and run:

```bash
javac Student.java
java StudentDemo
```

Use the corresponding source filename and main class for each folder. For the package program, run the commands below from `04_Packages`:

```bash
javac -d out src/transaction/Transaction.java src/reports/Report.java src/PackageDemo.java
java -cp out PackageDemo
```

The `output_screenshots` folder inside each completed question folder contains captured sample executions. Interactive programs can be run with your own inputs.

## GitHub upload (safe, non-destructive)

1. Download and extract this ZIP.
2. Clone your existing repository into a separate folder, or open the already-cloned repository folder.
3. Copy the question folders and this README into the repository root. **Do not replace or delete existing files.** If a same-named folder/file already exists, compare and merge manually first.
4. In the repository folder, run `git status` and inspect the changes.
5. Stage only the new lab folders (example below), rather than using `git add .` if you have unrelated changes:

```bash
git add 01_Student_Class 02_Book_Class 03a_Energy_Source 03b_Parking_Charge 04_Packages 05_Railway_Reservation 07_Email_String_Operations README.md
git status
git commit -m "Add Java OOPS lab programs and output screenshots"
git push origin main
```

If your default branch is not `main`, check it with `git branch --show-current` and use that branch name. If Git reports a conflict or an existing file would be replaced, stop and resolve it before committing.

Repository: https://github.com/mohammedgouse36/MD_GOUSE_OOPS_LAB
