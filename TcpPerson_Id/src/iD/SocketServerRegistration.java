package iD;
import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class SocketServerRegistration {

    private static final List<PersonWithID> DATABASE =
            new CopyOnWriteArrayList<>(); // thread-safe list

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(7000);
            System.out.println("Registration Server running on port 7000...");

            // Multi-client loop
            while (true) {
                Socket socket = server.accept();
                System.out.println("Client connected: " + socket.getInetAddress());

                new ClientHandler(socket).start(); // start thread
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Inner class: one thread per client
    static class ClientHandler extends Thread {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                ObjectOutputStream output =
                        new ObjectOutputStream(socket.getOutputStream());
                output.flush();

                ObjectInputStream input =
                        new ObjectInputStream(socket.getInputStream());

                // Read Person from client
                Person p = (Person) input.readObject();
                System.out.println("Received: " + p);

                // Generate random ID
                String id = UUID.randomUUID().toString().substring(0, 8);

                // Create response object
                PersonWithID registered = new PersonWithID(id, p.getName(), p.getAge());

                // Store in DB (list)
                DATABASE.add(registered);

                // Send PersonWithID back to client
                output.writeObject(registered);
                output.flush();

                System.out.println("Registered: " + registered);

                socket.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
