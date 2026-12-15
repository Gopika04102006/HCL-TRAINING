//arrays are paased bt reference and not by value
//strings are passed by value and not by reference
import java.util.Scanner;
public  class Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5};
        for (Integer i:arr){ 
            System.out.print(i);
        }
        int[] b=new int[5];
        for(int i=0;i<b.length;i++){
            b[i]=sc.nextInt();
        }
        sc.close();
    }
}
