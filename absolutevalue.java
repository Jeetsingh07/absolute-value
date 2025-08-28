// import java.util.Scanner;

// public class condition {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter the value of x: ");
//         int x = sc.nextInt();

//         System.out.print("Enter the value of y: ");
//         int y = sc.nextInt();

//         if (x == y) {
//             System.out.println("x and y are equal");
//         } else {
//             System.out.println("x and y are not equal");
//         }

//         sc.close(); // good practice
//     }
// }




// take integer input and print the absolute vale of that integer 

import java.util.Scanner;
public class absolutevalue {
    public static void main (String[]args){
        Scanner sb =new Scanner (System.in);
        System.out.print("enter the value of n");
        int n=sb.nextInt();
        if(n>=0)System.out.println(n);
        else System.out.println(-n);
        sb.close();
    }
}