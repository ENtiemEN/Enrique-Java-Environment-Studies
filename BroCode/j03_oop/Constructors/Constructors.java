package BroCode.j03_oop.Constructors;

public class Constructors {
    public static void main(String[] args){
        Student student1 = new Student("Enrique", 23, 4.0, false);
        Student student2 = new Student("Diana", 24, 4.0, false);

        System.out.println(student1.name);
        System.out.println(student2.name);

    }
}
