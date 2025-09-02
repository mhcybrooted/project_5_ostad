import java.util.*;

public class StudentRecordManager {
    
    public static Student findLowestCGPA(List<Student> students) {
        if (students == null || students.isEmpty()) {
            throw new IllegalArgumentException("No students to compare");
        }
        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.getCgpa() < lowest.getCgpa()) {
                lowest = s;
            }
        }
        return lowest;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int n = input.nextInt();
        if (n <= 0) {
            return;
        }
        input.nextLine();
        
        List<Student> students = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            System.out.print("Enter ID: ");
            long id = input.nextLong();
            input.nextLine();
            System.out.print("Enter full name: ");
            String name = input.nextLine();
            System.out.print("Enter blood group: ");
            String blood = input.nextLine();
            System.out.print("Enter CGPA: ");
            float cgpa = input.nextFloat();
            input.nextLine();
            
            students.add(new Student(id, name, blood, cgpa));
        }
        
        System.out.print("Enter query: ");
        String query = input.nextLine();
        
        boolean found = false;
        for (Student s : students) {
            if (s.matches(query)) {
                s.print();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No matching students found.");
        }
        
        System.out.println("Lowest CGPA Student:");
        findLowestCGPA(students).print();
        
        input.close();
    }
}
