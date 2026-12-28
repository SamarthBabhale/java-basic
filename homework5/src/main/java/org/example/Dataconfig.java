package org.example;

public class Dataconfig {
    static String dbName;
    static {
        dbName="SQL";
    }
    static void showdbName(){
        System.out.println(dbName);
    }

    public static void main(String[] args) {
        Dataconfig.showdbName();
    }
}
