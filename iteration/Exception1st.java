public class Exception1st {
    public static void main(String[] args) {
        int a=10;
        int b=0;
        try {
            int result = a / b;
        } catch (Exception e) {
            System.out.println("Not divisible by 0");
        }


    }
}
