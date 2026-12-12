import java.util.Scanner;
public class StudentServiceCenter {

    static Scanner input = new Scanner(System.in);

    public static ServiceRequest getRequestData() {
        System.out.print("Enter Request ID: ");
        while (!input.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            input.next();
        }
        int id1 = input.nextInt();
        while (id1 <= 0) {
            System.out.println("Invalid input! Please enter a positive number ");
            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
            }
            id1 = input.nextInt();
        }
        input.nextLine();
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();
        while (studentName.isEmpty()) {
            System.out.println("Student name cannot be empty.");
            studentName = input.nextLine();
        }
        System.out.print("Enter Service Type: ");
        String serviceType = input.nextLine();
        while (serviceType.isEmpty()) {
            System.out.println("Service type cannot be empty.");
            serviceType = input.nextLine();
        }
        System.out.print("Enter Priority: ");
        while (!input.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            input.nextLine();
        }
        int priority = input.nextInt();
        while (priority <= 0) {
            System.out.println("Invalid input! Please enter a positive number ");
            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
            }
            priority = input.nextInt();
        }
        input.nextLine();
        System.out.print("Enter Description: ");
        String description = input.nextLine();
        while (description.isEmpty()) {
            System.out.println("Description cannot be empty.");
            description = input.nextLine();
        }
        ServiceRequest s = new ServiceRequest(id1, studentName, serviceType, priority, description);
        return s;
    }

    static SimpleQueue<ServiceRequest> queue = new SimpleQueue<>();

    static PriorityQueue<ServiceRequest> priorityQueue = new PriorityQueue<>();

    static Deque<ServiceRequest> deque = new Deque<>();

    static Stack<Operation> stack = new Stack<>();

    public static void main(String[] args) {
        int menuNumber;
        do {
            System.out.println("\n======= CAMPUS SERVICE CENTER =======");
            System.out.println("1. Add New Normal Request");
            System.out.println("2. Process Normal Request");
            System.out.println("3. Display Normal Requests");
            System.out.println("4. Add Priority Request");
            System.out.println("5. Process Priority Request");
            System.out.println("6. Manage Deque");
            System.out.println("7. Undo Last Operation");
            System.out.println("8. Display Last Operation");
            System.out.println("9. Display System Statistics");
            System.out.println("10. Exit");
            System.out.print("Select a number from the menu: ");
            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
            }
            menuNumber = input.nextInt();
            input.nextLine();
            while (menuNumber > 10 || menuNumber < 1) {
                System.out.println("Invalid input! Please enter a number between 1 and 10.");
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    input.nextLine();
                }
                menuNumber = input.nextInt();
            }
            switch (menuNumber) {
                case 1: {
                    ServiceRequest s = getRequestData();
                    queue.enqueue(s);
                    Operation p1 = new Operation(s, "simplequeue", "end", "add");
                    stack.push(p1);
                    System.out.println("Request added successfully!");
                    break;
                }
                case 2: {
                    ServiceRequest obj = queue.dequeue();
                    if (obj != null) {
                        System.out.println(obj.toString());
                        Operation p2 = new Operation(obj, "simplequeue", "front", "delete");
                        stack.push(p2);
                    }
                    break;
                }
                case 3: {
                    queue.display();
                    break;
                }
                case 4: {
                    ServiceRequest s2 = getRequestData();
                    int pri = s2.getPriority();
                    priorityQueue.add(s2, pri);
                    Operation p2 = new Operation(s2, "priorityqueue", "end", "add");
                    stack.push(p2);
                    System.out.println("Request added successfully!");
                    break;
                }
                case 5: {
                    ServiceRequest obj2 = priorityQueue.poll();
                    if (obj2 != null) {
                        System.out.println(obj2.toString());
                        Operation p = new Operation(obj2, "priorityqueue", "front", "delete");
                        stack.push(p);
                    }
                    break;
                }
                case 6: {
                    System.out.println("======= DEQUE MENU =======");
                    System.out.println("1. Add at first");
                    System.out.println("2. Add at the end");
                    System.out.println("3. Remove at first");
                    System.out.println("4. Remove at the end");
                    System.out.println("5. Peek Front");
                    System.out.println("6. Peek Rear");
                    System.out.println("7. Display Size");
                    System.out.print("Select a number from the menu: ");
                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input! Please enter a number.");
                        input.nextLine();
                    }
                    int num2 = input.nextInt();
                    switch (num2) {
                        case 1: {
                            ServiceRequest s3 = getRequestData();
                            deque.addFirst(s3);
                            Operation p2 = new Operation(s3, "deque", "front", "add");
                            stack.push(p2);
                            System.out.println("Request added successfully!");
                            break;
                        }
                        case 2: {
                            ServiceRequest s4 = getRequestData();
                            deque.addEnd(s4);
                            Operation p2 = new Operation(s4, "deque", "end", "add");
                            stack.push(p2);
                            System.out.println("Request added successfully!");
                            break;
                        }
                        case 3: {
                            ServiceRequest s5 = deque.deleteFirst();
                            if (s5 != null) {
                                System.out.println(s5.toString());
                                Operation p = new Operation(s5, "deque", "front", "delete");
                                stack.push(p);
                            }
                            break;
                        }
                        case 4: {
                            ServiceRequest s6 = deque.deleteEnd();
                            if (s6 != null) {
                                System.out.println(s6.toString());
                                Operation p = new Operation(s6, "deque", "end", "delete");
                                stack.push(p);
                            }
                            break;
                        }
                        case 5: {
                            ServiceRequest s7 = deque.peekFirst();
                            if (s7 != null) {
                                System.out.println(s7.toString());
                            }
                            break;
                        }
                        case 6: {
                            ServiceRequest s8 = deque.peekEnd();
                            if (s8 != null) {
                                System.out.println(s8.toString());
                            }
                            break;
                        }
                        case 7: {
                            int size = deque.size();
                            System.out.println("Deque size: " + size);
                            break;
                        }
                        default: {
                            System.out.println("Invalid choice, Please select a number from 1 to 7.");
                            break;
                        }
                    }
                    break;
                }
                case 7: {
                    Operation obj2 = stack.pop();
                    if (obj2 != null) {
                        String queueType = obj2.getQueueType();
                        String indicator = obj2.getIndicator();
                        ServiceRequest s1 = obj2.getRequest();
                        String action = obj2.getAction();
                        if (action.equals("delete")) {
                            switch (queueType) {
                                case "simplequeue": {
                                    queue.enqueueFromFront(s1);
                                    break;
                                }
                                case "priorityqueue": {
                                    int pri = s1.getPriority();
                                    priorityQueue.restore(s1, pri);
                                    break;
                                }
                                case "deque": {
                                    if (indicator.equalsIgnoreCase("front")) {
                                        deque.addFirst(s1);
                                    } else {
                                        deque.addEnd(s1);
                                    }
                                    break;
                                }
                            }
                        } else {
                            switch (queueType) {
                                case "simplequeue": {
                                    queue.dequeueFromEnd();
                                    break;
                                }
                                case "priorityqueue": {
                                    priorityQueue.removeRequest(s1);
                                    break;
                                }
                                case "deque": {
                                    if (indicator.equalsIgnoreCase("front")) {
                                        deque.deleteFirst();
                                    } else {
                                        deque.deleteEnd();
                                    }
                                    break;
                                }
                            }
                        }
                        System.out.println("Undo completed successfully!");
                    }
                    break;
                }
                case 8: {
                    Operation obj3 = stack.peek();
                    if (obj3 != null) {
                        System.out.println(obj3.toString());
                    }
                    break;
                }
                case 9: {
                    System.out.println("===== System Statistics =====");
                    System.out.println("Normal Requests: " + queue.size());
                    System.out.println("Priority Requests: " + priorityQueue.size());
                    System.out.println("Deque Requests: " + deque.size());
                    System.out.println("Total Waiting Requests: "
                            + (queue.size() + priorityQueue.size() + deque.size()));
                    System.out.println("Operations in Stack: " + stack.size());
                    break;
                }
                case 10: {
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                }
            }
        } while (menuNumber != 10);
    }
}
