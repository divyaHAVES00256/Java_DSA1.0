
import javax.lang.model.util.Elements;

public class ShortestPath {
    public static float[] findDirection(String dir){
        int x = 0;
        int y = 0;
        for (int i = 0; i < dir.length(); i++) {
            // check y axis
            if (dir.charAt(i) == 'N') { 
                y++;
            } 
            else if (dir.charAt(i) == 'S') { 
                y--;
            }

            // check x axis
            else if (dir.charAt(i) == 'E') {
                x++;
            } 
            else { 
                x--;
            }
        }

        return new float[] {x, y};
    }

    public static void main(String[] args) {
        String dir = "WNEWWNNSSENESNSWENSWEENSSNEWWWWWNNNWWWWW";
        
        float coordinates[] = findDirection(dir);
        System.out.println( Math.sqrt(Math.pow(coordinates[0], 2) + Math.pow(coordinates[1], 2)));
        

        
        


    }
}