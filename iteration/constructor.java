class employee{
    String name;
    int id;
    double salary;
    employee(String nav,int I,double pay){
        name=nav;
        id=I;
        salary=pay;
    }
}

public class constructor {
    public static void main(String[] args) {
employee e1=new employee("samarth",4,230000.90);
        System.out.println(e1.name);
    }
}
