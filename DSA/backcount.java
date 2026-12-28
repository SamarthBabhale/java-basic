class backcount{
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            //int count=i+1;
            for(int j=0;j<=i;j++){
                System.out.print(i-j+1);
                //count--;
            }
            System.out.println();
        }
    }
}