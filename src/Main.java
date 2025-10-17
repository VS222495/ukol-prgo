import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3};
        ArrayWrapper array = new ArrayWrapper(
                Arrays.asList(numbers)
        );

      ArrayList map =   array.Map(number -> number * 2);
        System.out.println(map);


      int reduc = array.Reduce(0 , ((bb, number) ->  bb + number));
        System.out.println(reduc);


        boolean any = array.Any( number -> number % 2 ==0);
        System.out.println(any);

        boolean all = array.All( number -> number % 2 ==0);
        System.out.println(all);

        int find = array.FindFirst(number -> number % 2 == 0);
        System.out.println(find);

        ArrayList filter =   array.Filter(number -> number % 2 == 0);
        System.out.println(filter);
    }

}