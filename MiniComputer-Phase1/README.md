# MiniComputer - Phase 1

A simple Java console application that simulates a computer and its hardware.

## Classes

- `Computer`: holds the CPU, RAM and storage; controls power and hardware operations.
- `CPU`: holds the processor specifications and registers.
- `RAM`: allocates and releases memory.
- `Storage`: simulates storing and removing data.
- `Main`: reads input and displays the menu.

The UML class diagram is in the `uml` folder.

## How to run

Open the project folder in an IDE, mark `src` as the source folder if necessary, and run `minicomputer.Main`.

Or open a terminal in the project folder with the JDK installed:

```sh
javac -d out src/minicomputer/Main.java src/minicomputer/Computer.java src/minicomputer/hardware/CPU.java src/minicomputer/hardware/RAM.java src/minicomputer/hardware/Storage.java
java -cp out minicomputer.Main
```

## Simulation rules

- The computer starts powered off.
- CPU clock speed is in MHz, RAM capacity in MB and storage capacity in GB.
- Capacities, clock speed and number of cores must be positive integers.
- RAM and storage operations through the computer require it to be on.
- Shutdown resets the CPU registers and releases RAM, but keeps stored data.
- Invalid allocations, releases and storage operations return `false` without changing the hardware state. Invalid constructor arguments are rejected with Java's built-in `IllegalArgumentException`; the console validates them before creating objects.
- Storage and RAM only track amounts in Phase 1. No actual programs or files are stored.

## Example demonstration

Start the application and enter the following specifications:

| Input | Example |
|---|---|
| Computer name | My PC |
| CPU model | Intel Core i5 |
| Number of cores | 4 |
| Clock speed | 3200 |
| RAM capacity | 8192 |
| Storage name | Disk |
| Storage capacity | 512 |

Then try these menu options:

| Action | Expected result |
|---|---|
| Allocate 1024 MB before powering on | Rejected |
| Power on (1) | Computer turns on |
| Display specifications (3) | Hardware information is shown |
| Allocate 1024 MB (6) | 1024 MB used, 7168 MB available |
| Allocate 9000 MB (6) | Rejected; memory unchanged |
| Allocate -10 MB (6) | Rejected |
| Release 200 MB (7) | 824 MB used, 7368 MB available |
| Release 9999 MB (7) | Rejected |
| Store 100 GB (9) | 100 GB used |
| Store 500 GB (9) | Rejected |
| Remove 20 GB (10) | 80 GB used, 432 GB available |
| Shut down (2) | RAM and CPU registers reset; storage remains 80 GB used |
| Exit (0) | Application closes |

Only Phase 1 is implemented.
