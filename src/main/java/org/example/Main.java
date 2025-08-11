package org.example;
 import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner lea = new Scanner(System.in);
        int n1,n2,n3;
        System.out.print("ingrese el primer numero");
        n1 = lea.nextInt();
        System.out.println("ingrese el segundo numero");
        n2 = lea.nextInt();
        System.out.println("ingrese el tercer numero");
        n3 = lea.nextInt();


        if (n1 < n2)
        {
            if(n1 < n3)
            {
                System.out.println(n1 + "es el menor: ");

            }
            else
            {
                System.out.println(n3 + "es el menor: ");
            }

        }
        else {
            if(n2 < n3 ){
                if (n2 < n3){
                    System.out.println(n2 + "es el menor: ");
                }
                else {
                    System.out.println(n3 + "es e menor: ");

                }
            }
        }

    }
}