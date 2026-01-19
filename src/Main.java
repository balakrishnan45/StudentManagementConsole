import controller.Controller;
import model.StudentModel;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Controller controller = new Controller();
    public static void main(String[] args) {

        System.out.println("================ WELCOME TO STUDENT MANAGEMENT SYSTEM ===================");

        while (true){
            System.out.println("Enter your Choice");
            System.out.println("1. Add Studet Details");
            System.out.println("2. Display all");
            System.out.println("3. delete Student");
            System.out.println("4. Select Student by id");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");
            System.out.println();

            int choice;
            while(true){
                System.out.print("Enter your choice : ");

                try{
                    choice = Integer.parseInt(scanner.nextLine());
                    break;
                }catch (NumberFormatException e){
                    System.out.println("Enter Valid input number");
                }
            }

            switch(choice){
                case 1 -> getDetails();
                case 2 -> display();
                case 3 -> deleteStudent();
                case 4 -> diplaySingleStudent();
                case 5 -> updateStudent();
                case 6 -> {
                    System.out.println("****** -Thank You- ******");
                    return;
                }
            }
        }
    }

    private static void updateStudent() {
        while(true){
            System.out.println();
            System.out.println("Enter Roll Number");
            try {
                controller.updateStudent(Integer.parseInt(scanner.nextLine()));
                break;
            }catch (NumberFormatException e){
                System.out.println("Enter valied Number");
            }
        }
    }

    private static void diplaySingleStudent() {
        while(true){
            System.out.println();
            System.out.print("Enter Student Roll number : ");
            try{
                controller.displaySingle(Integer.parseInt(scanner.nextLine()));
                break;
            }catch (NumberFormatException e){
                System.out.println("Enter valied number.");
            }

        }

    }

    public static void getDetails(){
        System.out.print("Enter Student Roll Number : ");
        int rollNumber = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Student name : ");
        String name = scanner.nextLine();

        System.out.print("Enter Student age : ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Student Mark : ");
        int mark = Integer.parseInt(scanner.nextLine());
        controller.addStudent(new StudentModel(rollNumber, name, age, mark));
    }

    static void display(){
        controller.displayAll();
    }

    static void deleteStudent(){
        System.out.println();
        System.out.print("Enter Student roll number for remove : ");
        long rollnum = Integer.parseInt(scanner.nextLine());
        controller.deleteStudent(rollnum);
    }
}