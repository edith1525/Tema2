package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class NumberOfDaysFebruary {
    public static void main(String[] args) {

        int an1 = 1905;
        if (an1 < 1900 || an1 > 2016) {
            System.out.println("Anul trebuie sa fie intre 1900 si 2016");
        } else {
            if((an1 % 4 == 0 && an1 % 100 != 0) || (an1 % 100 ==0 && an1 % 400 == 0)){
                System.out.println("Februarie are 29 de zile in anul " + an1);
            } else {
                System.out.println("Februarie are 28 de zile in anul " + an1);
            }
        }
        int an2 = 2004;
        if (an2 < 1900 || an2 > 2016) {
            System.out.println("Anul trebuie sa fie intre 1900 si 2016");
        } else {
             if ((an2 % 4 == 0 && an2 % 100 != 0) || (an2 % 100 != 0 && an2 % 400 == 0))
             {
                System.out.println("Februarie are 29 de zile in anul " + an2);
            }
            else {
                System.out.println("Februarie are 28 de zile in anul " + an2);
            }

        }
        int an3 = 2005;
        if (an3 < 1900 || an3 > 2016) {
            System.out.println("Anul trebuie sa fie intre 1900 si 2016");
        } else {
            if((an3 % 4 == 0 && an3 % 100 != 0) || (an3 % 400 == 0))
            {
                System.out.println("Februarie are 29 de zile in anul " + an3);
            } else {
                System.out.println("Februarie are 28 de zile in anul " + an3);
            }
        }


        int an4 = 2015;
        if (an4 < 1900 || an4 > 2016) {
            System.out.println("Anul trebuie sa fie cuprins intre 1900 si 2016");
        } else {
            if((an4 % 4 == 0 && an4 % 100 != 0) || (an4 % 400 == 0))
            {
                System.out.println("Februarie are 29 de zile in anul " + an4);
            } else {
                System.out.println("Februarie are 28 de zile in anul " + an4);
            }

        }


    }
}