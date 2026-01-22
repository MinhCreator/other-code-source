import java.util.*;

public class arr_ex {

    // basic create and print array
    public static void printArr() {
        
        List<String> arr = new ArrayList<>();

        arr.add("red");
        arr.add("scarlet");
        arr.add("green");
        arr.add("emerald");
        arr.add("cyan");

        System.out.print(arr);
    }

    // Iterate ArrayList elements
    public static void Iteratearr() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr_int = new ArrayList<>();
        System.out.print("Enter the size of list: ");
        int size = sc.nextInt();
        
        // add element into list
        for (int i = 0; i < size; i++) {
            System.out.print("Enter the element " + (i + 1) + ": ");
            arr_int.add(sc.nextInt());
        }

        // iterate list
        for (int elem : arr_int) {
             System.out.print(elem + " " + "\n");
        }
    }

    //Insert at First Position
    public static ArrayList insert_first_pos() {
        // add code here
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr_int = new ArrayList<>();
        System.out.print("Enter the size of list: ");
        int size = sc.nextInt();
        
        // add element into list
        for (int i = 0; i < size; i++) {
            System.out.print("Enter the element " + (i + 1) + ": ");
            arr_int.add(sc.nextInt());
        }
        
        System.out.println("Enter the element to insert at first position: ");
        arr_int.add(0, sc.nextInt());
            
        return arr_int; 
    }


    public static void main(String[] args) {
        //printArr();
        //Iteratearr();
        System.out.println(insert_first_pos());
    }
}