# Campus Smart-Parking Assignment

Java examples for Tasks 1–12 are organized into separate folders. Replace the
student-name and register-number placeholders below before submission.

- **Student name:** `<Your Name>`
- **Register number:** `192324081`
- **Java version:** Java 8 or later

## Compile and run

Open PowerShell in this folder. For each task, compile its source into the
`out` folder and run its main class. For example:

```powershell
New-Item -ItemType Directory -Force out
javac -d out Task01\Task01.java
java -cp out Task01
```

Repeat the last two commands with the matching task folder and class name
(`Task02`, `Task03`, and so on). Task 10 declares the package `task10`, so run
it with:

```powershell
javac -d out Task10\Task10.java
java -cp out task10.Task10
```

Each program is standalone; compile one task at a time. The output is printed
in the terminal. Save terminal screenshots in the corresponding task folder if
your submission requires them.

## Task contents

| Folder | Example and result |
|---|---|
| `Task01` | Models vehicles, slots and tickets; demonstrates a vehicle assigned to a slot. |
| `Task02` | Uses a jagged floor/slot array and decimal-safe hourly fee calculation. |
| `Task03` | Completes slot allocation and release; prints the expected allocation sequence. |
| `Task04` | Demonstrates overloaded/chained ticket constructors and unique re-issue numbers. |
| `Task05` | Demonstrates a class-wide ticket counter and facility-specific occupancy. |
| `Task06` | Demonstrates vehicle inheritance and constructor execution order. |
| `Task07` | Demonstrates overridden rates and jagged, vehicle-compatible slots. |
| `Task08` | Demonstrates runtime polymorphism for vehicle-specific parking fees. |
| `Task09` | Demonstrates an abstract vehicle model and a pricing-rule abstraction. |
| `Task10` | Demonstrates a Java package and encapsulated ticket fields. |
| `Task11` | Runs allocation, capacity, release and invalid-input checks; each check prints PASS. |
| `Task12` | Runs the extended design with electric motorcycles, vans, slab pricing, monthly passes and one-day passes. |

Task 12 uses a one-day pass as a capped fee for each started 24-hour period.
The monthly pass makes the parking fee zero. Edit that rule if your instructor
defines different pass pricing.
