import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void  Odd(int a) {//kenti ricxvebi
        for (int i = 1; i <= a; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }

        }
    }
    public static void  Odd1(int a) {//meore versia
        for (int i = 1; i <= a; i+=2) {
            System.out.println(i);

        }
    }
    public static double AVG(double[] array) {//sashualo aritmetikuli
        double sum = 0.0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        sum = sum/array.length;
        return sum;
    }
    public static int MinValue(int[]array) {// minimaluri mnishvneloba
        int min = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] < array[0]) {
                min = array[i];
            }
        }
        return min;
    }
    public static int MaxValue(ArrayList<Integer> array) {// min mnishvneloba array listit
        int sum =0;
        for (int i = 0; i < array.size(); i++) {
            sum += array.get(i);
        }
        return sum;
    }
    public static void Rand(int a) {//random ricxvebi 100 mde
        for (int i = 0; i < 10; i++) {  // 10 რენდომ რიცხვი
            double randomNumber = Math.random() * a;

            System.out.println(randomNumber);
        }
    }


    public static void main(String[] args) {
        Odd(11);
        Odd1(6);
        double[] array = {1.3, 3.6, 7.6,1.7,1.1,0.6};
        int [] array1 = {-1,-2,-3,-5,-10,-23};
        System.out.println(AVG(array));
        System.out.println(MinValue(array1));
        Rand(100);


        ArrayList<Integer> array2 = new ArrayList<>();
        for(int num : array1){
            array2.add(num);
        }
        Collections.sort(array2);
        System.out.println(array2.get(0));

    }
}
