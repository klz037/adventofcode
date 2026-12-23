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
                    int rep = map.get(id) + 1;
                    map.replace(id, rep);
                    if (rep > max1_rep){
                        max1_rep = rep;
                        max1 = id;
                    } else if (rep > max2_rep){
                        max2_rep = rep;
                        max2 = id;
                    } else if (rep > max3_rep){
                        max3_rep = rep;
                        max3 = id;
                    }
                } else {
                    map.put(id, 1);
                }


            }
            System.out.println(max1*max2*max3);


        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
