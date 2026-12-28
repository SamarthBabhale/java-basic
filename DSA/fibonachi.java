public class fibonachi {
    public static void main(String[] args) {
       int a=0,b=1;
       for(int i=0;i<10;i++){
        int nextsum=a+b;
        System.out.println(nextsum);
        a=b;
        b=nextsum;
       }
    }
    
}
