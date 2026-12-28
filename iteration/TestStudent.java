class student{
    //instance variable
    public int id;
    public String name;
    public double marks;
    void display(){//method declaration
        System.out.println(id);
        System.out.println(name);
        System.out.println(marks);
    }
}


public class TestStudent {
    public static void main(String[] args) {
        student student=new student();
        student.name="rahul";
        student.id=12;
        student.marks=78.20;
        student.display();//method call

    }
}
