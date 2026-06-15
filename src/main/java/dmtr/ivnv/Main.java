package dmtr.ivnv;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Human dima = new Human(
                "Chelics",
                23,
                false
        );

//        System.out.println(dima);
//        dima = dima.incrementAge();
//        System.out.println(dima);

        int hours = 12;
        String hello = "Hello";

        List<String> lectures = new ArrayList<>();
        lectures.add("git");
        lectures.add("java");
        lectures.add("files");
        lectures.add("junit");

        dima.printSomeValues(hours, hello, lectures);
        System.out.println("After method hours: " + hours);


//        System.out.println("Name: " + dima.name);
//        System.out.println("Age: " + dima.age);
//        System.out.println("Cute: " + dima.isCute);
//        System.out.println(">>>>>>>>>>>>>>>");
//
//        dima.name = "Dmitry";
//        dima.age = 31;
//        dima.isCute = true;
//
//        System.out.println("Name: " + dima.name);
//        System.out.println("Age: " + dima.age);
//        System.out.println("Cute: " + dima.isCute);
//
//        System.out.println(">>>>>>>>>>>>>>>");
//
//        dima.setName("Georgio");
//        dima.setAge(40);
//        dima.setCute(false);
    }
}
