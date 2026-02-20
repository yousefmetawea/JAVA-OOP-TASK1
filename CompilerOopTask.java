package compilerooptask;

public class CompilerOopTask {
       public static void main(String[] args) {       
        Student s1= new Student() ;
        s1.displayInfo();
        
        Student s2= new Student(102022,"ahmed",30) ; 
        s2.displayInfo();

        Student s3= new Student(s2) ;        
        s3.displayInfo();

        s1.updateGrade(95);
        s1.displayInfo();
        
        Student.printUniversityName();
        Student.printStudentCount();

        Student.printStudent(s2);

        Student s4 = Student.createTopStudent(s2);
        s4.displayInfo();
        
               
    }
}
