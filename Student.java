package compilerooptask;

public class Student {
    private int id ; 
    private String name ; 
    private int grade  ; 
    static int studentCount =0; 
    static String universityName ; 
    
    static{
        universityName ="menofia University";
        System.out.println("the university data has been loaded");
    }
    
    Student(){
        id=202012 ;
        name ="yousef" ; 
        grade = 10 ;
        studentCount++ ; 
    }
    
    Student (int id , String name ,int grade ){
        this.id=id ; 
        this.name=name ; 
        this.grade=grade ;
        studentCount++ ; 

        
    }
    
    Student (Student cop){
        this.id =cop.id ; 
        this.name =cop.name ; 
        this.grade =cop.grade ;  
        studentCount++;
             
    }
    
    public void displayInfo() {
        System.out.println("student id = "+id);
        System.out.println("student name = "+name);
        System.out.println("student Grade = "+grade );
        System.out.println("student count  = "+studentCount);

    }
    
    void updateGrade(int newGrade){
        this.grade = newGrade ; 
    }
    
    static void printUniversityName(){
        System.out.println("University  name  = "+universityName);
    }
    
    static void printStudentCount(){
        System.out.println("the number of student created  =  "+studentCount);
    }
    
    static void printStudent(Student s){
        s.displayInfo();
    }
    
    static Student createTopStudent(Student s){
        return new Student(s.id,s.name,s.grade+10)  ; 
    }
}
