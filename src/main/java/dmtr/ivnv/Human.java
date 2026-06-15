package dmtr.ivnv;

import java.util.List;

public class Human {
    private final String name;
    private final int age;
    private final boolean isCute;

    public Human(String name, int age, boolean isCute) {
        this.name = name;
        this.age = age;
        this.isCute = isCute;
    }

    public Human incrementAge() {
        return new Human(
                this.name,
                (this.age + 1),
                this.isCute
        );
    }

    void printSomeValues (int i, String str, List<String> list) {
        i = 100;
        System.out.println("int: " + i + "\nstring: " + str + "\nlist: " + list);
    }

    @Override
    public String toString() {
        return "Human{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", isCute=" + isCute +
                '}';
    }

//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//
//    public boolean isCute() {
//        return isCute;
//    }
//
//    public void setCute(boolean cute) {
//        isCute = cute;
//    }
}
