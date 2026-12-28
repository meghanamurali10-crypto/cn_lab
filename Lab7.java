import java.util.Scanner;

public class Lab7 {
    public static void main(String[] args) throws InterruptedException {
        int buck_rem = 0;
        int buck_cap = 4;
        int rate = 3;
        int sent;
        int recv;

        Scanner in = new Scanner(System.in);

        System.out.print("Enter the number of packets: ");
        int n = in.nextInt();

        int[] a = new int[n + 1];
        System.out.println("Enter the packets:");
        for (int i = 1; i <= n; i++) {
            a[i] = in.nextInt();
        }

        System.out.println("Clock\tPacket\tAccepted\tSent\tRemaining");
        for (int i = 1; i <= n; i++) {
            if (a[i] != 0) {
                if (buck_rem + a[i] > buck_cap) {
                    recv = -1;
                } else {
                    recv = a[i];
                    buck_rem = buck_rem + a[i];
                }
            } else {
                recv = 0;
            }

            if (buck_rem != 0) {
                Thread.sleep(200);
                if (buck_rem < rate) {
                    sent = buck_rem;
                    buck_rem = 0;
                } else {
                    sent = rate;
                    buck_rem = buck_rem - rate;
                }
            } else {
                sent = 0;
            }

            if (recv == -1) {
                System.out.println(i + "\t" + a[i] + "\tDropped\t\t" + sent + "\t" + buck_rem);
            } else {
                System.out.println(i + "\t" + a[i] + "\t" + recv + "\t\t" + sent + "\t" + buck_rem);
            }
        }

        in.close();
    }
}