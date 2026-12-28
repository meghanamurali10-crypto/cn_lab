
import java.net.*;
import java.io.*;

public class FileClient {

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("localhost", 5000);

            DataInputStream dis =
                    new DataInputStream(socket.getInputStream());

            DataOutputStream dos =
                    new DataOutputStream(socket.getOutputStream());

            BufferedReader br =
                    new BufferedReader(new InputStreamReader(System.in));

            // Send filename to server
            System.out.print("Enter the filename: ");

            String filename = br.readLine();

            dos.writeUTF(filename);
            dos.flush();

            // Receive server response
            String response = dis.readUTF();

            if (response.equals("FOUND")) {

                long fileSize = dis.readLong();

                System.out.println("\nFile contents:");

                byte[] buffer = new byte[4096];
                long remaining = fileSize;

                while (remaining > 0) {

                    int bytesToRead =
                            (int) Math.min(buffer.length, remaining);

                    int bytesRead =
                            dis.read(buffer, 0, bytesToRead);

                    if (bytesRead == -1)
                        break;

                    System.out.write(buffer, 0, bytesRead);

                    remaining -= bytesRead;
                }

                System.out.println("\n\nFile received successfully.");

            } else {
                System.out.println("Requested file not found on server.");
            }

            dis.close();
            dos.close();
            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
