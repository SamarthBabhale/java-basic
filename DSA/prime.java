public class prime {
    public static void main(String[] args) {
        int n=4;
        for(int i=2;i<n;i++){
            if(n%i==0 && i!=n){
                System.out.println("not a prime");
                break;
            }
        }
    }
    
}
