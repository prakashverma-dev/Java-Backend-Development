package com.P02.Variables_Scope;


class Geek {
    
    // Static variable
    static String geek = "Sweta Dash";
  
    public static void main(String[] args)
    {
        // Access static variable without creating an object
        System.out.println("Geek Name is: " + Geek.geek);

        // static int c = 0; 
        // Error: static variables cannot be declared inside a method
    }
}