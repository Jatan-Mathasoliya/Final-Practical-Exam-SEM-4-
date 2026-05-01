import java.util.Scanner;

// Simple Round Robin scheduling simulation (student-style)
public class RoundRobin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input from user
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] bt = new int[n]; // burst times
        int[] rem = new int[n]; // remaining burst times
        System.out.println("Enter burst time for each process:");
        for (int i = 0; i < n; i++) {
            System.out.print("P" + (i+1) + ": ");
            bt[i] = sc.nextInt();
            rem[i] = bt[i];
        }
        System.out.print("Enter time quantum: ");
        int qt = sc.nextInt();

        int time = 0; // current time
        int completed = 0;
        int[] completion = new int[n]; // completion times

        // round robin logic
        while (completed < n) {
            boolean didSomething = false;
            for (int i = 0; i < n; i++) {
                if (rem[i] > 0) {
                    didSomething = true;
                    if (rem[i] > qt) {
                        time += qt;
                        rem[i] -= qt;
                    } else {
                        time += rem[i];
                        rem[i] = 0;
                        completion[i] = time; // record completion time
                        completed++;
                    }
                }
            }
            // safety: if nothing happened (shouldn't for valid input), break
            if (!didSomething) break;
        }

        int[] tat = new int[n]; // turnaround times
        int[] wt = new int[n];  // waiting times
        int totalWT = 0, totalTAT = 0;
        for (int i = 0; i < n; i++) {
            tat[i] = completion[i]; // arrival=0 so TAT = completion time
            wt[i] = tat[i] - bt[i];
            totalWT += wt[i];
            totalTAT += tat[i];
        }

        // output
        System.out.println();
        System.out.println("Process   Burst Time   Waiting Time   Turnaround Time");
        for (int i = 0; i < n; i++) {
            System.out.printf("P%-8d %-12d %-14d %-15d\n", (i+1), bt[i], wt[i], tat[i]);
        }

        double avgWT = (double) totalWT / n;
        double avgTAT = (double) totalTAT / n;

        System.out.println();
        System.out.printf("Average Waiting Time = %.2f\n", avgWT);
        System.out.printf("Average Turnaround Time = %.2f\n", avgTAT);

        sc.close();
    }
}
