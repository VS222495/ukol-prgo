import java.util.ArrayList;
import java.util.List;

public class ArrayWrapper {

    private final List<Integer> numbers;


    public ArrayWrapper(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public ArrayWrapper forEach(IFunction function) {
        for (int i = 0; i < numbers.size(); i++) {
            function.iterate(numbers.get(i));
        }
        return this;
    }

    public ArrayList Map(IMapFunction function) {
        ArrayList a = new ArrayList<>();
        for (int i = 0; i < numbers.size(); i++) {
            a.add(function.iterate(numbers.get(i)));
        }
        return a;
    }

    // 1. Map – [1, 2, 3] (*2) => [2, 4, 6]
    public int Reduce(int aaaa, IReduce function) {
        int vysledek = aaaa;
        for (int i = 0; i < numbers.size(); i++) {
            vysledek = function.iterate(vysledek, numbers.get(i));
        }
        return vysledek;
    }

    // 2. Reduce – [1, 2, 3] (+) => 6

    public boolean Any(IAny function) {
        for (int i = 0; i < numbers.size(); i++) {
            if (function.iterate(numbers.get(i))) {
                return true;
            }
        }
   return false;
    }
        // 3. Any – [1, 2, 3] (% 2 == 0) => true
        public boolean All(IAny function) {
            for (int i = 0; i < numbers.size(); i++) {
                if (!function.iterate(numbers.get(i))) {
                    return false;
                }
            }
            return false;
        }
        // 4. All – [1, 2, 3] (% 2 == 0) => false
         public int FindFirst(IAny function){
             for (int i = 0; i < numbers.size(); i++) {
                if (function.iterate(numbers.get(i))){
                  return i+1;

                }
             }
        return 0;
         }
    // 5. FindFirst – [1, 2, 3] (% 2 == 0) => 2

    public ArrayList Filter(Ifilter function) {
        ArrayList a = new ArrayList<>();
        for (int i = 0; i < numbers.size(); i++) {
            if (function.iterate(numbers.get(i))) {
               a.add(numbers.get(i));
            }
        }
        return a;
    }
    }
