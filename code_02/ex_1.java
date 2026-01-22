import java.util.*;
import java.util.ArrayList;

public class ex_1{
    public static double average(int size) {
        double[] arr = null;
        Scanner sn = new Scanner(System.in);
        for (int idx = 0; idx < size; idx++) {
            
            System.out.print("Enter element " + (idx + 1) + ": ");

            arr[idx] = sn.nextDouble();
            
        }


        // cal average

        double temp = 0;

        for (int idx = 0; idx < size; idx++) {
            temp += arr[idx];

        }
        
        return temp;
    }
    

    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in); 
        System.out.println(average(sn.nextInt())); 
    }
}