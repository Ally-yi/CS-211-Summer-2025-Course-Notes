package CS211.week1;

class Parent_ {
    int x = 1;

    void sayHi() {
    }
    void output(){

    }

}

class Student extends Parent_ {
    int x = 2;

    void sayHi() {
        System.out.println("Hi from Student");
    }

    @Override
    void output() {
        System.out.println(super.x);
        System.out.println(this.x);
    }
}

public class PolymorphismExample {
    public static void main(String[] args) {
        Parent_ p = new Student();   //Polymorphism: superclass name =  new subclass();
        System.out.println(p.x);  // 👉 输出 1：变量类型是 superclass
        p.sayHi();// 👉 输出 Hi from Student：对象类型是 subclass
        p.x=80;
        p.output();

        Student s =new Student();
        s.x=80;
        s.output();

    }
}
