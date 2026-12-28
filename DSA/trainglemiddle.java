public class trainglemiddle {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
           
            for (int j = rows - i; j > 0; j--) {
                System.out.print(" ");
            }
           
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            for(int x=1;x<i;x++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
