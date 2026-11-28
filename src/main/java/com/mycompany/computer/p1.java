/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.computer;

import java.util.Scanner;

/**
 *
 * @author mansor
 */
public class p1 {

    public static void main(String[] args) {
       Cpu cpu = new Cpu("i5 9900",5,2000,4,0);
       Ram ram = new Ram (32);
       Storage storage = new Storage(512 ,"ahmad");
       Computer computer = new Computer(cpu,ram,storage,"white build rx470");
       Scanner input = new Scanner(System.in);
       System.out.println("1. Power On");
System.out.println("2. Shut Down");
System.out.println("3. Display Computer Specifications");
System.out.println("4. Display RAM Information");
System.out.println("5. Allocate RAM");
System.out.println("6. Release RAM");
System.out.println("7. Display Storage Information");
System.out.println("8. Store Data");
System.out.println("9. Remove Data");
System.out.println("10. Exit");
int choice;
do{
     choice = input.nextInt();
       switch (choice) {
    case 1:
        computer.on();
        break;

    case 2:
        computer.off();
        break;

    case 3:
        computer.discom();
        break;

    case 4:
        computer.getRam().disram();
        break;

    case 5:
        System.out.print("Enter amount of RAM to allocate: ");
        double allocate = input.nextDouble();

        if (computer.getRam().allmem(allocate)) {
            System.out.println("Memory allocated successfully!");
        } else {
            System.out.println("Invalid allocation!");
        }
        break;

    case 6:
        System.out.print("Enter amount of RAM to release: ");
        double release = input.nextDouble();

        if (computer.getRam().relmem(release)) {
            System.out.println("Memory released successfully!");
        } else {
            System.out.println("Invalid release!");
        }
        break;

    case 7:
        computer.getStorage().disstorage();
        break;

    case 8:
        System.out.print("Enter amount of data to store: ");
        double store = input.nextDouble();

        if (computer.getStorage().storedata(store)) {
            System.out.println("Data stored successfully!");
        } else {
            System.out.println("Invalid storage operation!");
        }
        break;

    case 9:
        System.out.print("Enter amount of data to remove: ");
        int remove = input.nextInt();

        if (computer.getStorage().removedata(remove)) {
            System.out.println("Data removed successfully!");
        } else {
            System.out.println("Invalid removal!");
        }
        break;

    case 10:
        System.out.println("Exiting Computer Simulator...");
        break;

    default:
        System.out.println("Invalid choice! Try again.");
}
}while(choice !=10 );
    }
}
