package org.example.cursorscode.Mapcodes;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Hashmapcode {
    public static void main(String[] args) {
        HashMap<Integer,String> student=new HashMap<>();
        student.put(101,"rahul");
        student.put(102,"roshan");
        student.put(103,"samarth");
        student.put(104,"pushpak");
        student.put(105,"laukike");
        System.out.println(student);
        //output in object format
        Set<Integer> integers = student.keySet();
        System.out.println(integers);
        Set<Map.Entry<Integer,String>> entries=student.entrySet();
        System.out.println(entries);
        Iterator<Map.Entry<Integer, String>> iterator = entries.iterator();
        while (iterator.hasNext()){
            Integer data= iterator.next().getKey();
            System.out.println(data);
            String value=iterator.next().getValue();
            System.out.println(value);

        }

    }
}
