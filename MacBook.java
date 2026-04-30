package com.mygame;

public class MacBook implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public MacBook() {
        // Set volume awal
        this.volume = 60;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("MacBook ON... Hello World!");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("MacBook is shutting down...");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (this.volume == MAX_VOL) {
                System.out.println("Volume Full (100%)");
            } else {
                this.volume += 10;
                System.out.println("Volume MacBook sekarang: " + this.volume);
            }
        } else {
            System.out.println("Nyalakan MacBook terlebih dahulu!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (this.volume == MIN_VOL) {
                System.out.println("Volume 0%");
            } else {
                this.volume -= 10;
                System.out.println("Volume MacBook sekarang: " + this.volume);
            }
        } else {
            System.out.println("Nyalakan MacBook terlebih dahulu!");
        }
    }
}