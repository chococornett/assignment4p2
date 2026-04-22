import java.io.*;
import java.util.*;

class Node {
    String key;
    Node next;

    Node(String key) {
        this.key = key;
        this.next = null;
    }
}

public class Chaining {

    static Node[] table;
    static int tableSize = 50;
    static int collisions = 0;

    public static void main(String[] args) throws Exception {
        table = new Node[tableSize];
        loadFile("patient.txt");
        menu();
    }

    static int hash(String key) {
        int sum = 0;
        for (char c : key.toCharArray()) {
            sum += c;
        }
        return sum % tableSize;
    }

    static void insert(String key) {
        int index = hash(key);

        if (table[index] != null) {
            System.out.println("Collision at index " + index + " for key: " + key);
            collisions++;
        }

        Node newNode = new Node(key);
        newNode.next = table[index];
        table[index] = newNode;
    }

    static void loadFile(String filename) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            String lastName = parts[0].split(" ")[0];
            insert(lastName);
        }

        br.close();
        System.out.println("Total collisions: " + collisions);
    }

    static void display() {
        for (int i = 0; i < tableSize; i++) {
            System.out.print(i + ": ");
            Node temp = table[i];

            while (temp != null) {
                System.out.print(temp.key + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    static void rehash() {
        Node[] oldTable = table;
        tableSize *= 2;
        table = new Node[tableSize];
        collisions = 0;

        for (Node node : oldTable) {
            while (node != null) {
                insert(node.key);
                node = node.next;
            }
        }

        System.out.println("Rehashed. New size: " + tableSize);
    }

    static void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Display Table");
            System.out.println("2. Rehash");
            System.out.println("3. Quit");

            int choice = sc.nextInt();

            if (choice == 1) display();
            else if (choice == 2) rehash();
            else break;
        }
    }
}