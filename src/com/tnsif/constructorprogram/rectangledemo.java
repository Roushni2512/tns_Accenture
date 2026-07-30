package com.tnsif.constructorprogram;

class Demo {
    int length;
    int breadth;

    Demo(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void area() {
        int area = length * breadth;
        System.out.println("Area = " + area);
    }
}

public class rectangledemo {
    public static void main(String[] args) {
        Demo d = new Demo(10, 20);
        d.area();
    }
}