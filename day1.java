import java.util.Scanner;
import java.io.*;
import java.util.HashMap;

public class day1 {
    public static void main(String[] args){
        HashMap<Integer, Integer> map = new HashMap<>();
        
        File file = new File("day1-input.txt");
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int id = Integer.parseInt(line);
                if (map.containsKey(id)){
                    map.replace(id, map.get(id)+1);
                } else {
                    map.put(id, 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        
        System.out.println(mostCommon(map));  
        System.out.println(leastCommon(map)); 
    }
    private static int mostCommon(HashMap<Integer, Integer> map) {
        int max1 = 0;
        int max1_count = 0;
        int max2 = 0;
        int max2_count = 0;
        int max3 = 0;
        int max3_count = 0;


        for (int id : map.keySet()){
            int count = map.get(id);
            if (count > max1_count){
                max3 = max2;
                max3_count = max2_count;
                max2 = max1;
                max2_count = max1_count;
                max1 = id;
                max1_count = count;
            }else if (count > max2_count){
                max3 = max2;
                max3_count = max2_count;
                max2 = id;
                max2_count = count;
            } else if (count > max3_count){
                max3_count = count;
                max3 = id;
            }

        }
        
        return max1*max2*max3;
    }

    private static long leastCommon(HashMap<Integer, Integer> map){
        int min1 = Integer.MAX_VALUE;
        int min1_count = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        int min2_count = Integer.MAX_VALUE;
        int min3 = Integer.MAX_VALUE;
        int min3_count = Integer.MAX_VALUE;


        for (int id : map.keySet()){
            int count = map.get(id);
            if (count < min1_count){
                min3 = min2;
                min3_count = min2_count;
                min2 = min1;
                min2_count = min1_count;
                min1 = id;
                min1_count = count;
            }else if (count < min2_count){
                min3 = min2;
                min3_count = min2_count;
                min2 = id;
                min2_count = count;
            } else if (count < min3_count){
                min3_count = count;
                min3 = id;
            }

        }
        
        long res = (long)min1*min2*min3; 
        return res;
    }
}
