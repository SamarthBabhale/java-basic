package org.example.cursorscode.Hashset;

import java.util.LinkedHashSet;

public class LikedHashset {
    public static void main(String[] args) {
        LinkedHashSet<String> courses=new LinkedHashSet<>();

        courses.add("java");
        courses.add("ML");
        courses.add("AI/DS");
        courses.add("DL");
        courses.add("Full stack");
        courses.add("Langchain");
        courses.add("AI/DS");
        System.out.println(courses);
    }
}
