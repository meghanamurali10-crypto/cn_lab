
import java.net.*;
import java.io.*;

public class FileServer {

    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(5000);

            System.out.println("Server started...");
            System.out.println("Waiting for client connection...");

            Socket socket = server.accept();
            System.out.println("Client connected.");

            DataInputStream dis =
                    new DataInputStream(socket.getInputStream());

            DataOutputStream dos =
                    new DataOutputStream(socket.getOutputStream());

            // Receive filename from client
            String filename = dis.readUTF();
            System.out.println("Requested file: " + filename);

            File file = new File(filename);

            if (file.exists() && file.isFile()) {

                dos.writeUTF("FOUND");

                // Send file size
                dos.writeLong(file.length());

                // Send file contents
                FileInputStream fis = new FileInputStream(file);

                byte[] buffer = new byte[4096];
                int bytesRead;

                while ((bytesRead = fis.read(buffer)) != -1) {
                    dos.write(buffer, 0, bytesRead);
                }

                fis.close();
                dos.flush();

                System.out.println("File sent successfully.");

            } else {
                dos.writeUTF("NOT_FOUND");
                System.out.println("File not found.");
            }

            dis.close();
            dos.close();
            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
