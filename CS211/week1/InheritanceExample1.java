package CS211.week1;

class Parent {
    int num = 1;
}

class Child extends Parent {
    int num = 2;
    public void output() {
        System.out.println(this.num+super.num);
        System.out.println(super.num);
    }
}

public class InheritanceExample1 {
    public static void main (String[] args) {
        Child c = new Child();
        c.output();
    }
}
