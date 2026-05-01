# Round Robin CPU Scheduling - OS Practical

This is a small Java program to simulate the Round Robin (RR) CPU scheduling algorithm.

How it works:
- All processes arrive at time 0.
- Processes are named P1, P2, P3, ...
- Program asks for number of processes, burst times, and time quantum.
- It runs a simple RR loop reducing remaining burst times by the quantum until all finish.

Compile and run:

```bash
javac RoundRobin.java
java RoundRobin
```

Example input:

Enter number of processes: 3
P1: 10
P2: 4
P3: 5
Enter time quantum: 3

Output shows process-wise Burst Time, Waiting Time, Turnaround Time and averages.

Notes:
- Code uses simple arrays and Scanner for input.
- Style kept simple like a student practical answer.
