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
    public static void main(String[] args){
        String path = "yrrvrrrrggrrvogvryryvrgryvyoroyrvrygrrooyggvgrgygooyrrgryoryovryryrrrrrggoryoryryrrvvrrogrryrrvrrrrogvgogrgrggyyyoryrrrvroyoyogvrrrrovgogyyrryorovovyrvovroryroyryryvrrvrrryvoyrgyyyrorgyvrogrvrgrvyvyvryrgyvrrygyryvgvvryyvyyvgrgogoryryrvgrogryrogorgrrrrrgoyvryvrororgvrooryrgyyvvooyyvorvrroovoggyyyvrvvyvyrrgrrgrvrvvyyyryygygrrgvrorryvrryyyrrooovgvggroryorgrrogryrvryoggvorgvyyryyygoorvooryorgryrryvrogyorrryvgvrvvyyryyygvyvoorrgvrgyyryryyrvorovryryvrrvryrryrggryvryorvrvoyogggovyvyrrryrggyyryygvvyoyorgyvrvvyrggygrrvygrggryyoyygvoyyorryrrggovoryorvgyggyyvororgoyrgyrgovoryvrorrryoygryggorvrroygyorrvrvyrgyyryygggyyryovrgryryrgorygrrygyvvogyvrgvyrgrvyyogrggrovrovrrryrvrgyrrrgrgrvryorgyyrvyyyorvogrryvvryyovogvogggogyoyryryvrgryygrrovvyrogoggrovovryvvyrygvgoogggyovyvrryogrrovroyrgyggggyryyryygvyroyrrrggryvgvyyggyvrrovyvvgyrgrvgrogvryyvvryyoryggvyroggygrgvygorvgryrrgrgrorrvoovyyoyvrrvyyoryrogroggoyyorryroyor";
        int count = 0;

        char waypoint = 'r';
        for (int i=0; i < path.length(); i++){
            int res = calc_step(waypoint, path.charAt(i));
            waypoint = path.charAt(i);
            //roygbv... repeat
            //System.out.println(res);
            count += res;
        }
        System.out.println(count);
    }    
}
