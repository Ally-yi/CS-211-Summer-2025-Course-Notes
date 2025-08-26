package CS211.week6.Practice;

class Burger211<T> {

    private T burgerPrice;

    public void setPrice(T price) {
        this.burgerPrice = price;
    }

    public T getPrice() {
        return this.burgerPrice;
    }
}
public class Burger211Test {

    public static void main(String[] args) {

        Burger211<String> StrPrice = new Burger211<>();
        StrPrice.setPrice("two dollars");
        System.out.println(StrPrice.getPrice());

        Burger211<Integer> IntPrice = new Burger211<>();
        IntPrice.setPrice(2);
        System.out.println(IntPrice.getPrice());

        Burger211<Double> DouPrice = new Burger211<>();
        DouPrice.setPrice(2.5);
        System.out.println(DouPrice.getPrice());
    }
}
