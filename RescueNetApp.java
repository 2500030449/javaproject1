package main;

import java.util.Scanner;
import models.Emergency;
import structures.*;
import utils.HashManager;

public class RescueNetApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IncidentLogLinkedList logs = new IncidentLogLinkedList();
        EmergencyQueue queue = new EmergencyQueue();
        PriorityEmergencyQueue pq = new PriorityEmergencyQueue();
        DispatchStack stack = new DispatchStack();
        HashManager hm = new HashManager();

        int choice;

        do {

            System.out.println("\n====== RescueNet Emergency System ======");
            System.out.println("1. Add Emergency");
            System.out.println("2. Process Emergency (Queue)");
            System.out.println("3. Priority Dispatch");
            System.out.println("4. Search Emergency by ID");
            System.out.println("5. View All Logs");
            System.out.println("6. Undo Dispatch");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.println("\nEnter Emergency Details");

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Location: ");
                    String location = sc.nextLine();

                    System.out.print("Enter Severity (1-5): ");
                    int severity = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    Emergency e = new Emergency(id, location, severity, desc);

                    logs.addLog(e);
                    queue.addEmergency(e);
                    pq.add(e);
                    hm.addEmergency(e);

                    stack.pushAction("Dispatch Team for Emergency ID: "+id);

                    System.out.println("Incident Added!");

                    break;

                case 2:
                    System.out.println("\nProcessing Emergency:");
                    queue.process();
                    break;

                case 3:
                    System.out.println("\nPriority Dispatch:");
                    pq.dispatch();
                    break;

                case 4:

                    System.out.print("Enter ID to Search: ");
                    int sid = sc.nextInt();

                    Emergency result = hm.search(sid);

                    if(result != null)
                        result.display();
                    else
                        System.out.println("Emergency Not Found");

                    break;

                case 5:
                    System.out.println("\nAll Incident Logs:");
                    logs.displayLogs();
                    break;

                case 6:
                    stack.undo();
                    break;

                case 7:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        } while(choice != 7);

        sc.close();
    }
}