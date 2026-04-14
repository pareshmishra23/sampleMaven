import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {

    public static List<List<Integer>> findpair(int [] nums, int target){
        System.out.println(nums);

        Set<Integer> seen = new HashSet<>();
        Set<String> uniquepair= new HashSet<>();

        List<List<Integer>> result= new ArrayList<>();

        for (int num : nums){
            int complements= target-num;
            System.out.println(complements);

            if (seen.contains(complements)){
                int a=Math.min(num,complements);
                int b= Math.max(num,complements);
                System.out.println("-->"+a+" ," +b);
                String key= a+"+"+b;

                if(!uniquepair.contains(key)){
                    System.out.println("Keys->"+ key);
                    uniquepair.add(key);
                    result.add(Arrays.asList(a,b));
                }
            }
            seen.add(num);
        }
        return result;

    }

    public static void main(String[] args) {

        Main m= new Main();
        System.out.println("Hello world!");
        System.out.println("My code ");
        int [] input={2,7,11,15,3,6,4,3};
        int target=9;
        System.out.println(input[0]);
        List<List<Integer>> x=  findpair(input, target) ;

        for (List<Integer> pair:x){
            System.out.println(pair);
        }

    }
}