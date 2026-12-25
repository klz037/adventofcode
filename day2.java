import java.util.HashMap;


public class day2 {

    private static int calc_step(char start, char end){
        if (start == end) return 6;
        String pattern = "roygbv";
        int startidx = 0, endidx = 0;
        for (int i=0; i<pattern.length(); i++){
            if (pattern.charAt(i) == start) startidx = i;
            if (pattern.charAt(i) == end) endidx = i;
        }
        if (endidx-startidx < 0) return (pattern.length()-startidx) + endidx;
        return endidx-startidx;
    }

    private static int max_steps(String path){
        int count = 0;

        char waypoint = 'r';
        for (int i=0; i < path.length(); i++){
            int res = calc_step(waypoint, path.charAt(i));
            waypoint = path.charAt(i);
            //roygbv... repeat
            //System.out.println(res);
            count += res;
        }
        return count;
    }

    private static int furthest_path(String path){
        int count = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i=0; i<path.length(); i++){
            if (map.containsKey(path.charAt(i))){
                map.replace(path.charAt(i), map.get(path.charAt(i))+1);
            } else {
                map.put(path.charAt(i), 1);
            }
        }

        System.out.println(map);
        //highest priority: 
        count += 6*map.get('r');
        map.remove('r');
        while (!map.isEmpty()){
            char max = 'r';
            int max_count = 0;
            for (char c : map.keySet()){
                if (map.get(c) > max_count){
                    max_count = map.get(c);
                    System.out.println(max);
                    max = c;
                }
            }
            count += map.get(max);
            map.remove(max);
        }

        return count;
    }
    public static void main(String[] args){
        String path = "yrrvrrrrggrrvogvryryvrgryvyoroyrvrygrrooyggvgrgygooyrrgryoryovryryrrrrrggoryoryryrrvvrrogrryrrvrrrrogvgogrgrggyyyoryrrrvroyoyogvrrrrovgogyyrryorovovyrvovroryroyryryvrrvrrryvoyrgyyyrorgyvrogrvrgrvyvyvryrgyvrrygyryvgvvryyvyyvgrgogoryryrvgrogryrogorgrrrrrgoyvryvrororgvrooryrgyyvvooyyvorvrroovoggyyyvrvvyvyrrgrrgrvrvvyyyryygygrrgvrorryvrryyyrrooovgvggroryorgrrogryrvryoggvorgvyyryyygoorvooryorgryrryvrogyorrryvgvrvvyyryyygvyvoorrgvrgyyryryyrvorovryryvrrvryrryrggryvryorvrvoyogggovyvyrrryrggyyryygvvyoyorgyvrvvyrggygrrvygrggryyoyygvoyyorryrrggovoryorvgyggyyvororgoyrgyrgovoryvrorrryoygryggorvrroygyorrvrvyrgyyryygggyyryovrgryryrgorygrrygyvvogyvrgvyrgrvyyogrggrovrovrrryrvrgyrrrgrgrvryorgyyrvyyyorvogrryvvryyovogvogggogyoyryryvrgryygrrovvyrogoggrovovryvvyrygvgoogggyovyvrryogrrovroyrgyggggyryyryygvyroyrrrggryvgvyyggyvrrovyvvgyrgrvgrogvryyvvryyoryggvyroggygrgvygorvgryrrgrgrorrvoovyyoyvrrvyyoryrogroggoyyorryroyor";
        
        int max_steps = max_steps(path);
        int max_possible_steps = furthest_path(path);
        System.out.println(max_possible_steps);
    }   
}
