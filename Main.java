package com.mygame;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Pilih salah satu: new Lenovo(), new Toshiba(), atau new MacBook()
        Laptop lenovo = new Lenovo(); 
        //Laptop toshiba = new Toshiba();
        Laptop macbook = new MacBook();
        LaptopUser user = new LaptopUser(lenovo);
       user = new LaptopUser(macbook);
        
        Scanner input = new Scanner(System.in);
        String action;
        boolean loop = true;

        System.out.println("=== KONTROL LAPTOP ===");
        while (loop) {
            System.out.print("Input (ON/OFF/UP/DOWN/EXIT): ");
            action = input.nextLine().toUpperCase();

            switch (action) {
                case "ON": user.turnOnLaptop(); break;
                case "OFF": user.turnOffLaptop(); break;
                case "UP": user.makeLaptopLouder(); break;
                case "DOWN": user.makeLaptopSilence(); break;
                case "EXIT": loop = false; break;
                default: System.out.println("Perintah salah!");
            }
        }
        System.out.println("Program Selesai.");
    }
}