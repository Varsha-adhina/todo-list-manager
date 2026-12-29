import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to To-Do List Manager!");
        System.out.print("Enter a task: ");

        String task = sc.nextLine();

        System.out.println("Task added: " + task);

        sc.close();
    }
}