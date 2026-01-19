package controller;

import model.StudentModel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Controller {
    ArrayList<StudentModel> students = new ArrayList<>();
    public void addStudent(StudentModel stu){
        students.add(stu);
        System.out.println();
        System.out.println("Student Details added");
        System.out.println();
    }

    public void displayAll(){
        System.out.println();
        System.out.printf("%-10s %-10s %-10s %-10s \n", "Roll", "Name", "Age", "Mark");
        Iterator<StudentModel> student = students.iterator();
        while (student.hasNext()){
            StudentModel s = student.next();
            System.out.printf("%-10d %-10s %-10d %-10d \n", s.getRollNum(), s.getName(), s.getAng(), s.getMark());
        }
        System.out.println();
    }

    public void deleteStudent(long rollnum) {
        Iterator<StudentModel> student = students.iterator();
        while(student.hasNext()){
            StudentModel stu = student.next();
            if(stu.getRollNum() == rollnum){

                student.remove();
                System.out.println("Student roll number "+ rollnum + " romoved ");
                return;
            }
        }
        System.out.println("Student with roll " + rollnum + " not found.");
    }

    public void displaySingle(long rollNumber) {
        Iterator<StudentModel> student = students.iterator();
        int count = 0;
        while(student.hasNext()){
            StudentModel stu = student.next();

            if(stu.getRollNum() == rollNumber){
                if(count==0) {
                    System.out.printf("%-10s %-10s %-10s %-10s \n","Rool Number", "Name", "Age", "Mark");
                }
                count++;
                System.out.printf("%-10d %-10s %-10d %-10d \n", stu.getRollNum(), stu.getName(), stu.getAng(), stu.getMark());
            }
        }
        if(count==0){
            System.out.println("Student with roll number "+rollNumber+" not fount. ");

        }
        System.out.println();
    }

    public void updateStudent(int rollNumber) {
        Scanner scanner = new Scanner(System.in);
        Iterator<StudentModel> student = students.iterator();
        StudentModel stu = null;
        while(student.hasNext()){
            stu = student.next();
            if(stu.getRollNum() == rollNumber){
                break;
            }
            stu = null;
        }
        if(stu == null){
            System.out.println("Student with rollNumber " + rollNumber + "not Fount.");
            System.out.println();
            return;
        }
        while(true){
            System.out.println();
            System.out.println("What do you want to update?");
            System.out.println("1. Name");
            System.out.println("2. Age");
            System.out.println("3. Mark");
            System.out.println("4. Exit");
            int choice;
            while (true){
                try{
                    System.out.print("Enter your Choice : ");
                    choice = Integer.parseInt(scanner.nextLine());
                    break;
                }catch (NumberFormatException e){
                    System.out.println("Enter Valid Number*.");
                }
            }

            switch(choice){
                case 1 -> {
                    System.out.print("Enter new name : ");
                    stu.setName(scanner.nextLine());
                }
                case 2 -> {
                    System.out.print("Enter new Age : ");
                    stu.setAng(Integer.parseInt(scanner.nextLine()));
                }
                case 3 -> {
                    System.out.print("Enter new Mark : ");
                    stu.setMark(Integer.parseInt(scanner.nextLine()));
                }
                case 4 -> {
                    return;
                }
                default -> {
                    System.out.println("Enter Valid choice.");

                }
            }
            System.out.println();
        }
    }
}
