package org.example.cursorscode.cursorscode;

import java.util.ArrayList;
import java.util.Iterator;

public class Iteratorex {
    public static void main(String[] args) {
        ArrayList v=new ArrayList();
        for(int i=1;i<=10;i++){
            v.add(i);
        }
        Iterator i=v.iterator();
        while (i.hasNext()){
            Integer data= (Integer) i.next();

            System.out.println(data);
            if(data%2==0){
                i.remove(); //remove ele
            }
        }
        System.out.println(v);
        //able to perform read and delete operation
    }
}
