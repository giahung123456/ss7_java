package ss7_01;

public class Student {
    private int id;
    private String name;
    private static int totalStudent;
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        totalStudent++;
    }
    public void display() {
        System.out.println("Student id: " + this.id);
        System.out.println("Student name: " + this.name);
    }
    public static void getTotalStudent(){
        System.out.println("Total student: " + totalStudent);
    }
   public static void main(String[] args) {
        Student student1 = new Student(1, "student1");
        Student student2 = new Student(2, "student2");
        student1.display();
        student2.display();
        Student.getTotalStudent();
   }

}
