import java.util.Scanner;

public class SlidingWindowProtocol {
    static class Sender {
        int windowSize;

        public Sender(int windowSize) {
            this.windowSize = windowSize;
        }

        public void sendPackets(int totalPackets) {
            int packetsSent = 0;
            int ackReceived = 0;
            Scanner scanner = new Scanner(System.in);

            while (ackReceived < totalPackets) {
                for (int i = 0; i < windowSize && packetsSent < totalPackets; i++) {
                    System.out.println("Sending packet " + packetsSent);
                    packetsSent++;
                }

                System.out.print("Enter number of acknowledgments received: ");
                int ackCount = scanner.nextInt();

                ackReceived = ackReceived + ackCount;
                if (ackReceived > totalPackets) {
                    ackReceived = totalPackets;
                }

                System.out.println("Acknowledgments received up to packet " + (ackReceived - 1));
            }

            System.out.println("All packets sent and acknowledged.");
            scanner.close();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter total number of packets to send: ");
        int totalPackets = scanner.nextInt();

        System.out.print("Enter window size: ");
        int windowSize = scanner.nextInt();

        Sender sender = new Sender(windowSize);
        sender.sendPackets(totalPackets);

        scanner.close();
    }
}