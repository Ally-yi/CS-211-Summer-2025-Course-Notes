package CS211.week1;

class parent {
    parent(){
        System.out.println("parent constructor");
    }
}


class child extends parent {
    child() {
        System.out.println("child constructor");

    }
}
public class ConstructionExample {
    public static void main(String[] args) {
        child obj = new child();
    }
}

//output：
//parent constructor
//child constructor
//在 Java 中，创建子类对象时，会先自动调用父类构造函数，然后才执行子类构造函数（constructor）。这是因为每个子类构造器都会隐式地调用 super()。