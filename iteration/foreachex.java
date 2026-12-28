public class foreachex {
    public static void main(String[] args) {
        int arr[]=new int[6];
        arr=new int[]{12,3,42,12,3,21};
        for(int i:arr){
            System.out.println(i);
        }
        int marks[]={90,90,94,88};
        for(int x:marks){
            System.out.println(x);
        }
        System.out.println(arr.length);//size of array
    }
}
