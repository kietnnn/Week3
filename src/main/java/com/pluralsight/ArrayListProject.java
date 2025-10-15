package com.pluralsight;

import java.util.ArrayList;

public class ArrayListProject {
    public static void main(String[] args) {
        ArrayList<student> students = new ArrayList<>();
        student student1 = new student(1,"Kanye", "West","Music");
        students.add(student1);
        students.add(new student(2, "Sean", "Carter", "Business"));

        System.out.println(students);


    }
}
