
import java.util.Scanner;

public class lab7new {
    public static void main(String[] args) {
        int a[] = new int[20];
        int buck_rem = 0, buck_cap = 4, rate = 3;
        int sent, recv, dropped;

        Scanner in = new Scanner(System.in);

        System.out.println("Enter the number of packets:");
        int n = in.nextInt();

        System.out.println("Enter the packets:");
        for (int i = 1; i <= n; i++)
            a[i] = in.nextInt();

        System.out.println("Clock\tPacket\tAccepted\tDropped\tSent\tRemaining");

        for (int i = 1; i <= n; i++) {
            int space = buck_cap - buck_rem;

            recv = Math.min(a[i], space);
            dropped = a[i] - recv;

            buck_rem += recv;

            if (buck_rem < rate) {
                sent = buck_rem;
                buck_rem = 0;
            } else {
                sent = rate;
                buck_rem -= rate;
            }

            System.out.println(i + "\t" + a[i] + "\t" + recv +
                    "\t\t" + dropped + "\t" + sent + "\t" + buck_rem);
        }

        in.close();
    }
}
