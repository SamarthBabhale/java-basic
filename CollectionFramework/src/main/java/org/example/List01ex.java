package org.example;

import java.util.ArrayList;
import java.util.List;

public class List01ex {
    public static void main(String[] args) {
        List<String> playlist=new ArrayList<>();
        playlist.add("video 1");
        playlist.add("video 2");
        playlist.add("video 3");
        playlist.add("video 4");
        System.out.println(playlist);
        //same for array list fast address can be calculated using index
        System.out.println(playlist.get(3));
        //default capacity 10

    }
}
