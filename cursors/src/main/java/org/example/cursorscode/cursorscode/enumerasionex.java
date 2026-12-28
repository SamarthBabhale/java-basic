package org.example.cursorscode.cursorscode;

import java.util.Enumeration;
import java.util.Vector;

public class enumerasionex {
    public static void main(String[] args) {
        //legacy classes
        Vector v=new Vector();
        for(int i=1;i<=10;i++){
            v.add(i);
        }
        Enumeration e=v.elements();//asign to first ele of vector
        while (e.hasMoreElements() ){
            //check ele present by hasmoreelements()
            Integer data= (Integer) e.nextElement();
            System.out.print(data+" ");
        }
        //only read can perform
    }
}
