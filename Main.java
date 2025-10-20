import java.util.ArrayList;
import java.util.function.Consumer;

interface StringFunction{
    String run(String s);
}

interface PrintArray{
    void print(ArrayList<Integer> numbers);
}

public class Main {
    public static void main(String[] args){
        System.out.println("Hello World");
        StringFunction exclaim = (s) -> s + "!";
        StringFunction ask = (s) -> {
            return s + "?";
        };

        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(0);
        numbers.add(1);
        numbers.add(2);

        // Using lambda directly
        PrintArray printfor = (nums) -> {
            nums.forEach((n) -> {System.out.println(n+1);});
        };

        printfor.print(numbers);

        // Using lambda as parameter
        Consumer<Integer> method = (n) -> {System.out.println(n);};
        numbers.forEach(method);

        System.out.println(exclaim.run("Hello"));
        System.out.println(ask.run("Hello"));
        Hello.main(new String[]{});
    }

    public static void printFormatted(String str, StringFunction format){
        System.out.println(format.run(str));
    }
}