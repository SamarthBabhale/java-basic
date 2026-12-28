package org.example;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Listdemo {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<Integer>();
        //java collections store objects not primitive
        //Integer is wrapper class
        list.add(10);
        list.add(20);
        list.add(90);
        list.add(80);
        list.add(0);
        System.out.println(list);
    }
}
