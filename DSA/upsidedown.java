public class upsidedown {
    public static void main(String[] args) {
        for(int i=1;i<5;i++){
            int x=4-i+1;
            for(int j=x;j<4;j++){
                System.out.print(" ");
            }
            for(int k=4-x;k<4;k++){
                System.out.print("*");
            }
            System.out.println();

        }
    }
    
}
