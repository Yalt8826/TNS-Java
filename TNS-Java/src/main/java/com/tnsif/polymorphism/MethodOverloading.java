package com.tnsif.polymorphism;

class Calculator {
    int add (int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
}

public class MethodOverloading{
    public static void main(String[] args) {
            Calculator c = new Calculator();
            System.out.println(c.add(10,10)+"   "+c.add(10,10,10)+"   "+c.add(10.2,10.2));
    }
}
