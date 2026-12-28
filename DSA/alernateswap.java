public class alernateswap {
    public static void main(String[] args) {
        
        int start=0,sec=1;
        int[] arr={1};
        if(arr.length==1){
            System.out.println(arr[0]);
        }
        
        while((arr.length-1)>start){
            int x=arr[start];
            arr[start]=arr[sec];
            arr[sec]=x;
            start+=2;
            sec+=2;

        }
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
        }

    }
    
}
