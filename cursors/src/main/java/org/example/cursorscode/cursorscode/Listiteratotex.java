package org.example.cursorscode.cursorscode;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Listiteratotex {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        for (int i = 10; i <= 100; i += 10) {
            l.add(i);
        }

        System.out.println("------Forward direction--------");
        ListIterator<Integer> listIterator = l.listIterator();


        while (listIterator.hasNext()) {
            Integer data = listIterator.next();
            System.out.println(data + " ");
        }

        System.out.println("----------backward direction--------");
        // Now the cursor is at the end, so hasPrevious() is true
        while (listIterator.hasPrevious()) {
            int data = listIterator.previous();
            System.out.println(data);
        }
    }
}
