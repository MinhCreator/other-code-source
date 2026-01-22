import java.util.*;
import java.lang.Sytem;

public class arraylist {
    
    public List<String> color() {
        System.out.println("Enter the size of color list: ");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        ArrayList<String> color = new ArrayList<String>();

        for (int indx = 0; indx < size; indx++) {
            System.out.print("Enter Color " + (indx + 1) + ": ");
            color.add(sc.next());
        }

        return color;
    }

    public void iterate_arr(List<String> arr) {

        for (String clo : arr) {
            System.out.print(clo + " ");
        }
    }
    
    public List<String> insert_first_indx(List<String> arr) {
        System.out.print("Enter the color: ");
        Scanner sc = new Scanner(System.in);
        arr.add(0, sc.next());

        return arr; 
    }

    
    public static void main(String[] args) {
        List<String> colors = new arraylist().color();

        // for (String color : colors) {
            System.out.println(colors);
            
        // }
    }
}