import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.Math;


public class day4 {

    private static int min_per_line(String line){
        for (int div=1; div<line.length(); div++){
            char[] mods = new char[div]; //map for every modulo, php

            for (int i=0; i<line.length(); i++){
                //if (line.charAt(i) == '?') continue;
                //System.out.printf("Div=" + div + ", i=" + i + "\n");
                //System.out.println("c=" + line.charAt(i) + ", "  + mods[i%div] + "\n");
                if (mods[i % div] != '\u0000'
                    && line.charAt(i) != '?' && mods[i % div] != line.charAt(i)) break;

                if (line.charAt(i) != '?') {
                    mods[i % div] = line.charAt(i);
                }

                if (i == line.length()-1) return div;
            }
        }
        System.out.println("Error.");
        System.out.println(line);
        return line.length();
    }

    public static void pt1(){
        int count = 0;

        File file = new File("pier.txt");
        try (Scanner scanner = new Scanner(file)){
            while (scanner.hasNextLine()){
                String line = scanner.nextLine();
                count += min_per_line(line);
            }
           
        } catch(FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }

        System.out.println(count);
    }

    public static void main(String[] args){
        /*
        String test1 = "gv??rr";
        int res = min_per_line(test1);
        System.out.println(res);
        */

        pt1();
    }
}