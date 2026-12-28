

/**
 * fibonachi01
 */
public class fibonachi01 {
    int fibo(int s,int e,int n){
        if (n==0) {
            return 0;
        }
        int x=3;
        int sum=s+e;
        if(x==n){
        System.out.println("next is: "+sum);
        }
        s=e;
        e=sum;
         int step=fibo(s,e,x);
         return step;

    }
    public static void main(String[] args) {
        int n=6;
        fibonachi01 fib=new fibonachi01();
        fib.fibo(0,1,8);
        
    }
    
}