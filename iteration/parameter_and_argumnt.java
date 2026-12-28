class hello{
    void hi(String name){//parameter
        System.out.println(name+"hello");
    }
}

public class parameter_and_argumnt {
    public static void main(String[] args) {
        hello h=new hello();
        h.hi("rahul");//Argument

    }
}
