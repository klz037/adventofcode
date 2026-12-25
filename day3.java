import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.Math;

public class day3{
    private static int squares(int[][] map, int len){
        int res = 0;

        for (int x=0; x<len; x++){
            for (int y=0; y<len; y++){
                if (map[x][y] != 1) continue;
                // check diagonal
                for (int d=1; d<len-Math.max(x,y); d++){
                    // query point (px,py)
                    if (map[x+d][y+d] != 1) continue;
                    //System.out.println(x + ", " + y);
                    // check corners (px-x,y+d) & (x+d, py-y)
                    if (map[x+d][y] == 1 && map[x][y+d] == 1){
                        res += 1;
                    }
                }
            }
        }
        return res;
    }
    public static void main(String[] args){
        int len = 0;
        File file = new File("forest.txt");
        int[][] forest;
        try (Scanner scanner = new Scanner(file)){
            String l = scanner.nextLine();
            len = l.length();

            forest = new int[len][len];
            int lines = 0;
            for (int i=0; i<len; i++){
                if (l.charAt(i) == '#'){
                    forest[lines][i] = 1;
                } else {
                    forest[lines][i] = 0;
                }
            }
            lines++;

            while (scanner.hasNextLine()){
                String line = scanner.nextLine();
                for (int i=0; i<line.length(); i++){
                    if (line.charAt(i) == '#'){
                        forest[lines][i] = 1;
                    } else {
                        forest[lines][i] = 0;
                    }
                }
                lines++;
            }
            //@assert lines == len;
        } catch (FileNotFoundException e) {
            forest = new int[0][0];
            System.out.println("File not found: " + e.getMessage());
        }

        /*len = 5;
        int[][] map1 = {
            {1, 0, 1, 0, 1},
            {0, 0, 0, 0, 0},
            {1, 0, 1, 0, 1},
            {0, 0, 0, 0, 0},
            {1, 0, 1, 0, 1}
        };*/

        int res = squares(forest, len);
        System.out.println(res);
    
    }

}