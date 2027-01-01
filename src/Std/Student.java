package Std;

public class Student {
    int id;
    String name;

    public Student(String n, int i){
        id = i;
        name = n;
    }

    public void display(){
        System.out.printf("Name : %s, Id : %d", name, id);
        System.out.println();
    }
}