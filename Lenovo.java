package com.mygame;

public class Lenovo implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public Lenovo() { this.volume = 50; }

    @Override
    public void powerOn() { isPowerOn = true; System.out.println("Lenovo ON... ThinkPad"); }
    @Override
    public void powerOff() { isPowerOn = false; System.out.println("Lenovo Shutdown..."); }
    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (this.volume < MAX_VOL) this.volume += 10;
            System.out.println("Volume Lenovo: " + this.volume);
        } else { System.out.println("Nyalakan laptop dulu!"); }
    }
    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (this.volume > MIN_VOL) this.volume -= 10;
            System.out.println("Volume Lenovo: " + this.volume);
        } else { System.out.println("Nyalakan laptop dulu!"); }
    }
}
