package CS211.week1;

class A {
    public int j = 2;

    A() {
        j++;
        System.out.println("A:"+ j);
    }
}

class B extends A {
    int i = 1;
    B() {
        super.j++;    // 修改的是 A 类中的 i
        this.i++;     // 修改的是 B 类中的 i
        System.out.println("super_B:"+super.j);
        System.out.println("B:"+i);
    }
}

public class ParentReference_SubclassObject_ConstructorExample {
    public static void main(String[] args) {
        A a = new A();
        A b = new B();

        System.out.println(a.j);
        //在a中j=3,但不会继承另一个对象的值。所以说b的j中还是public int j = 2;
        System.out.println(b.j);
    }
}
