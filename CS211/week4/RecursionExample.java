package CS211.week4;

//Recursion：递归
//Stack（栈）：存储局部变量、方法调用信息
//Heap（堆）：存储对象 和 new 出来的数据

public class RecursionExample {
    // Recursive method to calculate factorial
    public static int factorial(int n) { // Factorial：阶乘
        if (n == 0) { // Base case
            return 1;
        } else {
            return n * factorial(n - 1); // Recursive call
        }
    }

    public static void main(String[] args) {
        int number = 5;
        int result = factorial(number);
        System.out.println("Factorial of " + number + " is: " + result);
    }
}
