package today;

import java.util.Scanner;
import java.util.ArrayDeque;
import java.util.Queue;

class Patient{
    String name;
    int age;

    public Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class hospitalQueue{

    public static void main(String[] args) {
        Queue<Patient> queue = new ArrayDeque<> (); //create a Patient type array based queue
        Scanner input = new Scanner(System.in);
        int choice;

        do{
            System.out.println("--------------Hospital Queue System--------------");
            System.out.println("1. Add Patient");
            System.out.println("2. Check Patient List");
            System.out.println("3. Patient count");
            System.out.println("4. Remove Patient");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter your name: ");
                    String name = input.next();
                    System.out.print("Enter your age: ");
                    int age = input.nextInt();
                    queue.add(new Patient(name, age));

                    System.out.println("Patient added succesfully!");
                    System.out.println();
                    break;

                case 2:
                    if(queue.isEmpty()) {
                        System.out.println("Patient list is empty!");
                    }else{
                        System.out.println("--------Patient List------");
                        for(Patient p:queue) {
                            System.out.println("Patient's name: " + p.name + "|" + "Age: " + p.age);
                        }
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("Total patients count:" + queue.size());
                    System.out.println();
                    break;

                case 4:
                    if(queue.isEmpty()) {
                        System.out.println("Patient list is empty!");
                    }else{
                        queue.remove();
                        System.out.println("Patient removed successfully!");
                    }
                    System.out.println();
                    break;
            }

        } while(choice != 5); {
            System.out.println("-------------------------------------------------");
            input.close();
        }
    }
}