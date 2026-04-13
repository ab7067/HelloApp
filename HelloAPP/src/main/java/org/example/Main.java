package org.example;
public class Main{
    public static void main( String[] args){
        String name = "Aditi";
        if (args.length>0){
            name=args[0];
        }
        System.out.println("Hello, Aditi!");
    }
}