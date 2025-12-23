import java.util.LinkedList;
class Student {
    private String name;
    int age;

    public Student(String name, int age){
        this.name=name;
        this.age=age;
    }

    public String getName()
    {
        return this.name;
    } 
    public void setName(String newName)
    {
        this.name=newName;
    }

    public void display() {
        System.out.println("Name of the student: " + name + " and Age: " + age);
    }
}

class Animal{

    public void sleep()
    {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal{
    String name;
    int age;

    public Dog(String name, int age)
    {
        this.name=name;
        this.age=age;
    }

    public void bark()
    {
        System.out.println(name + " is barking");
    }
}


public class Main {
    public static void main(String[] args) {
        // Student s1 = new Student("Abhi", 19); // declared the Student object
        // System.out.println(s1.getName());
        // s1.setName("Vashista");
        // System.out.println(s1.getName());
        LinkedList<Integer> list = new LinkedList<>();
        for(int i=1; i<=10; i++)
        {
            list.add(i*10);
        }
        for (int i = 0; i < 10; i++) {
            System.out.print(list.get(i) + " ");
        }
        list.addFirst(1000);
        System.out.println();
        for (int i = 0; i < 10; i++) {
            System.out.print(list.get(i) + " ");
        }


        // Dog d1 = new Dog("Tommy", 3);
        // d1.sleep();
        // d1.bark();

        // Animal a1 = new Animal();
        // a1.sleep();

    }
}
