import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice ;

        do{
            System.out.println("\n===== Student Management System =====");
            System.out.println("1 - Add Student");
            System.out.println("2 - Display Students");
            System.out.println("3 - Search Student");
            System.out.println("4 - Remove Student");
            System.out.println("5 - Calculate Average");
            System.out.println("6 - Sort by Grade");
            System.out.println("7 - Show Student Count");
            System.out.println("8 - check if Student Exists");
            System.out.println("9 - Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice){

                case 1 :
                    sc.nextLine();

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    int id ;

                    while(true){
                        System.out.print("Enter ID (8 digits): ");
                        id = sc.nextInt();

                        if(id <= 0){
                            System.out.println("ID must be positive!");
                        }
                        else if(String.valueOf(id).length() != 8){
                            System.out.println("ID must be exactly 8 digits!");
                        }
                        else if(manager.studentExists(id)){
                            System.out.println("Student with this ID already exists!");
                        }
                        else{
                            break;
                        }  
                    }
                    
                    double grade;

                    while(true){
                        System.out.print("Enter grade (0-100): ");
                        grade = sc.nextDouble();
                        if(grade >= 0 && grade <= 100){
                            break;
                        }
                        else{
                            System.out.println("Invalid grade! Please enter a value between 0 and 100.");
                        }
                    }
                    Student s = new Student(name, id, grade);
                    manager.addStudent(s);
                    System.out.println("Student added successfully.");
                    
                    break;

                    case 2 :
                        if(manager.getStudentCount() == 0){
                            System.out.println("No students available.");
                        }
                        else{
                            manager.displayStudents();
                        }
                        break;

                    case 3 :
                        System.out.print("Enter ID to search: ");
                        int searchID = sc.nextInt();
                        Student found = manager.searchStudentById(searchID);

                        if(found != null){
                            System.out.println("Student found: ");
                            System.out.println("Name: " + found.getName());
                            System.out.println("Grade: " + found.getGrade());
                        }
                        else{
                            System.out.println("Student not found.");
                        }
                        break;

                    case 4 :
                        System.out.print("Enter ID to remove: ");
                        int removedID = sc.nextInt();

                        if(manager.removeStudentById(removedID)){
                            System.out.println("Student removed successfully.");
                        }
                        else{
                            System.out.println("Student not found");
                        }
                        break;

                    case 5 :
                        double avg = manager.calculateAverage();
                        System.out.println("Average Grade: " + avg);
                        break;

                    case 6 :
                        manager.sortStudentsByGrade();
                        System.out.println("Students sorted by grade.");
                        break;

                    case 7 :
                        System.out.println("Total students: " + manager.getStudentCount());
                        break ;

                    case 8 :
                        System.out.print("Enter ID to check: ");
                        int checkedID = sc.nextInt();

                        if(manager.studentExists(checkedID)){
                            
                            System.out.println("Student exists.");
                        }
                        else{
                            System.out.println("Student does not exist.");
                        }
                        break;

                    case 9 :
                        System.out.println("Exiting program..."); 
                        break;
                    
                    default :
                        System.out.println("Invalid choice!");               
            }

        } while(choice != 9 );
        sc.close();  
    }
    
}
class Student {
    
    private String name;
    private int id ;
    private double grade ;

    public Student(String name, int id, double grade){
        this.name = name ;
        this.id = id ;
        this.grade = grade ;
    }
    public String getName(){
        return name ;
    }
    public int getId(){
        return id ;
    }
    public double getGrade(){
        return grade ;
    }  
}
 class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    public void addStudent(Student student){
        students.add(student);
    }
    public void displayStudents(){

        for(Student s : students){
            System.out.println("Name: " + s.getName());
            System.out.println("ID: " + s.getId());
            System.out.println("Grade: " + s.getGrade());
            System.out.println("-------------------------") ;//25 -

        }
    }
    public Student searchStudentById(int id){
        for(Student s : students){
            if(s.getId() == id){
                return s ;
            }
        }
        return null ;
    }
    public boolean removeStudentById(int id){
        for(int i = 0 ; i < students.size() ; i++){
            if(students.get(i).getId() == id){
                students.remove(i);
                return true ;
            }
        }
        return false ;
    }
    public double calculateAverage(){
        double sum = 0 ;

        if(students.size() == 0){
            return 0 ;
        }
        for(Student s : students){
            sum += s.getGrade() ;
        }
        return sum / students.size() ;
    }
    public boolean studentExists(int id){
        for(Student s : students){
            if(s.getId() == id){
                return true ;
            }
        }
        return false ;
    }
    public int getStudentCount(){
        return students.size() ;
    }
    public void sortStudentsByGrade(){
        Collections.sort(students , new Comparator<Student>() {
            @Override
            public int compare(Student s1 , Student s2){
                return Double.compare(s2.getGrade(), s1.getGrade());
            }   
        });
    }
 }
