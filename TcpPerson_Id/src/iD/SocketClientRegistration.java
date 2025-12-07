package iD;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SocketClientRegistration {

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            System.out.print("Enter age: ");
            int age = Integer.parseInt(scanner.nextLine());

            // Create the person object
            Person p = new Person(name, age);

            // Connect to server
            Socket socket = new Socket("localhost", 7000);

            ObjectOutputStream output =
                    new ObjectOutputStream(socket.getOutputStream());
            output.flush();

            ObjectInputStream input =
                    new ObjectInputStream(socket.getInputStream());

            // Send person to server
            output.writeObject(p);
            output.flush();

            // Receive PersonWithID
            PersonWithID registered = (PersonWithID) input.readObject();

            System.out.println("\n✔ Registration successful!");
            System.out.println("Assigned ID: " + registered.getId());
            System.out.println("Name: " + registered.getName());
            System.out.println("Age: " + registered.getAge());

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
