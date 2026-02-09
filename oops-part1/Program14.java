// 14. Create a class called Counter that stores a number and provides methods to increment, decrement and return the count. Provide the constructor without parameters that sets the values to zero and another constructor with parameters takes the values and starts from there.

class Counter {

    int number;

    Counter() {
        this.number = 0;
    }

    Counter(int number) {
        this.number = number;
    }

    public void incrementer() {
        number++;
    }

    public void decrementer() {
        number--;
    }

    public int getCount() {
        return number;
    }
}

public class Program14 {

    public static void main(String[] args) {
        Counter c = new Counter(5);
        c.decrementer();
        c.incrementer();
        c.incrementer();
        c.incrementer();
        System.out.println("cnt : " + c.getCount());
    }
}
