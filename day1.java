import java.util.Scanner;
import java.io.*;
import java.util.HashMap;

public class day1 {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        File file = new File("day1-input.txt");
        try (Scanner scanner = new Scanner(file)) {
            int max1_rep = 0;
            int max1 = 0;
            int max2_rep = 0;
            int max2 = max1;
            int max3_rep = 0;
            int max3 = max1;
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
                max3 = count;
                max3 = id;
            }

        }
        
        System.out.println(max1*max2*max3);
    }
}
