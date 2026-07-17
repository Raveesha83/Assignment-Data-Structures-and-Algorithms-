import java.util.*;

// Class to store student details
class Student {
    static int idCounter = 1; // Used to give each student a unique ID
    int id;
    String name, year, address, phone, guardianName, guardianPhone;

    public Student(String name, String year, String address, String phone, String guardianName, String guardianPhone) {
        this.id = idCounter++; // Automatically set and increment ID
        this.name = name;
        this.year = year;
        this.address = address;
        this.phone = phone;
        this.guardianName = guardianName;
        this.guardianPhone = guardianPhone;
    }
}

// for the Binary Search Tree
class Node {
    Student student;
    Node left, right; // Pointers to left and right child nodes
    public Node(Student student) {
        this.student = student;
    }
}

// Class to manage the Binary Search Tree
class StudentBST {
    Node root;
    public void insert(Student student) {
        root = insertRec(root, student);
    }
    // Recursive method to place student in the correct spot based on ID
    private Node insertRec(Node root, Student student) {
        if (root == null) return new Node(student);
        if (student.id < root.student.id) root.left = insertRec(root.left, student);
        else if (student.id > root.student.id) root.right = insertRec(root.right, student);
        return root;
    }
}

public class StudentManager {
    // Declaring the four required data structures
    private static List<Student> studentList = new ArrayList<>(); // To store all students
    private static Stack<Student> recentAddedStack = new Stack<>(); // To track the last added student
    private static Queue<Student> registrationQueue = new LinkedList<>(); // To handle registration order
    private static StudentBST bst = new StudentBST(); // To organize students in a tree structure
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) { // Main loop for the menu system
            System.out.println("\n----- Student Record Management System -----");
            System.out.println("1. Show all students' details");
            System.out.println("2. Add a student");
            System.out.println("3. Delete a student");
            System.out.println("4. Search a student");
            System.out.println("5. Change student data");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1: // Display all students in the list
                        System.out.println("\n----- Show all students' details -----");
                        if (studentList.isEmpty()) System.out.println("No records found.");
                        for (Student s : studentList) printStudent(s);
                        break;
                    case 2: // Add a new student to all data structures
                        System.out.println("\n----- Add a student -----");
                        Student newS = inputStudentData();
                        studentList.add(newS); 
                        recentAddedStack.push(newS); 
                        registrationQueue.add(newS); 
                        bst.insert(newS); 
    
                        System.out.println("Successfully added into the system.");
                        break;
                    case 3: // Delete a student by ID
                        System.out.println("\n----- Delete student / students -----");
                        System.out.print("Enter ID to delete: ");
                        int idDel = Integer.parseInt(scanner.nextLine());
                        studentList.removeIf(st -> st.id == idDel);
                        System.out.println("Successfully deleted.");
                        break;
                    case 4: // Search for a student by ID
                        System.out.println("\n----- Search a student / students -----");
                        System.out.print("Enter ID to search: ");
                        int idSearch = Integer.parseInt(scanner.nextLine());
                        for (Student s : studentList) if (s.id == idSearch) printStudent(s);
                        break;
                    case 5: // Update student details
                        System.out.println("\n----- Change the data of a student -----");
                        System.out.print("Enter ID to update: ");
                        int idUp = Integer.parseInt(scanner.nextLine());
                        for (Student s : studentList) {
                            if (s.id == idUp) {
                                System.out.println("Enter new details:");
                                Student updated = inputStudentData();
                                s.name = updated.name; s.year = updated.year;
                                s.address = updated.address; s.phone = updated.phone;
                                s.guardianName = updated.guardianName; s.guardianPhone = updated.guardianPhone;
                                System.out.println("Successfully changed.");
                            }
                        }
                        break;
                    case 6: // Exit the program
                        System.out.println("-----Thank you!-----");
                        exit = true; 
                        break;
                }
            } catch (Exception e) { System.out.println("Invalid input!"); }
        }
    }

    // Helper method to print student information
    private static void printStudent(Student s) {
        System.out.println("ID: " + s.id + " | Name: " + s.name + " | Year: " + s.year + 
                           " | Address: " + s.address + " | Phone: " + s.phone + 
                           " | G.Name: " + s.guardianName + " | G.Phone: " + s.guardianPhone);
    }

    // Helper method to get user input for a new student
    private static Student inputStudentData() {
        System.out.print("Name: "); String name = scanner.nextLine();
        System.out.print("Year: "); String year = scanner.nextLine();
        System.out.print("Address: "); String address = scanner.nextLine();
        System.out.print("Phone: "); String phone = scanner.nextLine();
        System.out.print("Guardian Name: "); String gName = scanner.nextLine();
        System.out.print("Guardian Phone: "); String gPhone = scanner.nextLine();
        return new Student(name, year, address, phone, gName, gPhone);
    }
}