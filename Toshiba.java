package com.mygame;

public class Toshiba implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public Toshiba() {
        // Set volume awal
        this.volume = 40;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("Toshiba ON... Leading Innovation");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("Toshiba is shutting down...");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (this.volume == MAX_VOL) {
                System.out.println("Volume Full (100%)");
            } else {
                this.volume += 10;
                System.out.println("Volume Toshiba sekarang: " + this.volume);
            }
        } else {
            System.out.println("Nyalakan laptop Toshiba terlebih dahulu!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (this.volume == MIN_VOL) {
                System.out.println("Volume 0%");
            } else {
                this.volume -= 10;
                System.out.println("Volume Toshiba sekarang: " + this.volume);
            }
        } else {
            System.out.println("Nyalakan laptop Toshiba terlebih dahulu!");
        }
    }
}