interface IStaff {
    void work();
}
interface IStudent {
    void study();
}

abstract class Person {
    String name;
    private int age;
    protected String ID;
    public String birthDate;

    public Person(String name, int age, String ID, String birthDate) {
        this.name = name;
        this.age = age;
        this.ID = ID;
        this.birthDate = birthDate;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public abstract void showInfo();
}

class NEUStudent extends Person implements IStaff, IStudent {
    protected String studentID;

    public NEUStudent(String name, int age, String ID, String birthDate, String studentID) {
        super(name, age, ID, birthDate);
        this.studentID = studentID;
    }

    @Override 
    public void showInfo() {
        System.out.println("===THÔNG TIN SINH VIÊN===");
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + getAge());
        System.out.println("ID: " + ID);
        System.out.println("Ngày sinh: " + birthDate);
        System.out.println("Mã sinh viên: " + studentID);
    }

    @Override
    public void work() {
        System.out.println(name + " đang làm việc.");
    }
    @Override
    public void study() {
        System.out.println(name + " đang học.");
    }

}  

public class OOP {
    public static void main(String[] args) {
        NEUStudent s1 = new NEUStudent("Trần Duy Phương", 20, "ID001", "10/07/2005", "11236182");
        NEUStudent s2 = new NEUStudent("Nguyễn Văn A", 20, "ID002", "18/11/2005", "11236188");

        s1.showInfo();
        s1.work();
        s1.study();

        System.out.println();

        s2.showInfo();
        s2.work();
        s2.study();

    }
}