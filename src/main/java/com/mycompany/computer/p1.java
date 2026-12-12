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
       Storage storage = new HDD(512 ,"ahmad");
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
System.out.println("11. Read Data");
System.out.println("12. Write Data");
System.out.println("13. Replace Storage");
System.out.println("14. Upgrade RAM");
System.out.println("15. Replace CPU");
System.out.println("16. Connect device");
System.out.println("17. Disconnect device");
System.out.println("18. Display Connected Devices");
       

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
        System.out.print("enter amount of data to store: ");
        double store = input.nextDouble();

        if (computer.getStorage().storedata(store)) {
            System.out.println("Data stored successfully!");
        } else {
            System.out.println("Invalid storage operation!");
        }
        break;

    case 9:
        System.out.print("inter amount of data to remove: ");
        int remove = input.nextInt();

        if (computer.getStorage().removedata(remove)) {
            System.out.println("Data removed successfully!");
        } else {
            System.out.println("invalid removal!");
        }
        break;

    case 10:
        System.out.println("exiting Computer Simulator...");
        break;
        
        
case 11:
    computer.getStorage().readData();
    break;

case 12:
    computer.getStorage().writeData();
    break;

case 13:
    System.out.println("choose storage type:\n1. HDD\n2. SSD");
    int type = input.nextInt();

    if (type == 1) {
        computer.replaceStorage(new HDD(512, "ahmad"));
        System.out.println("storage is now HDD");
    } else if (type == 2) {
        computer.replaceStorage(new SSD(512, "ahmad"));
        System.out.println("storage is now SSD");
    } else {
        System.out.println("Invalid choice!");
    }
    break;

case 14:
    System.out.print("Enter new RAM capacity: ");
    int ramCapacity = input.nextInt();
    computer.replaceRam(new Ram(ramCapacity));
    System.out.println("RAM UPDATED!");
    break;

case 15:
    System.out.print("Enter CPU model: ");
    String cpuModel = input.next();

    System.out.print("Enter number of cores: ");
    int cores = input.nextInt();

    System.out.print("Enter clock speed: ");
    int speed = input.nextInt();

    computer.replaceCpu(new Cpu(cpuModel, cores, speed, 4, 0));
    System.out.println("CPU UPDATED !");
    break;

case 16:
    System.out.println("Choose device:\n1. Printer\n2. Keyboard");
    int deviceChoice = input.nextInt();

    System.out.print("Enter device model: ");
    String deviceModel = input.next();

    if (deviceChoice == 1) {
        computer.connectDevice(new Printer(deviceModel));
    } else if (deviceChoice == 2) {
        computer.connectDevice(new Keyboard(deviceModel));
    } else {
        System.out.println("Invalid choice!");
    }
    break;

case 17:
    computer.displayDevices();

    if (computer.getDevices().isEmpty()) {
        System.out.println("no devices");
        break;
    }

    System.out.print("Enter device number to disconnect: ");
    int deviceNumber = input.nextInt();

    if (deviceNumber >= 1 &&
        deviceNumber <= computer.getDevices().size()) {

        Connectable device =
            computer.getDevices().get(deviceNumber - 1);

        computer.disconnectDevice(device);

    } else {
        System.out.println("Invalid device number!");
    }
    break;

case 18:
    computer.displayDevices();
    break;


    default:
        System.out.println("Invalid choice! Try again.");
}
}while(choice !=10 );
    }
    
}
