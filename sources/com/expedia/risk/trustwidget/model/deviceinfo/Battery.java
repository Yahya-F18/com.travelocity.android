package com.expedia.risk.trustwidget.model.deviceinfo;

/* loaded from: classes6.dex */
public class Battery {
    private int health;
    private String level;
    private int plugged;
    private boolean present;
    private int status;
    private String technology;
    private int temperature;
    private int voltage;

    public int getHealth() {
        return this.health;
    }

    public String getLevel() {
        return this.level;
    }

    public int getPlugged() {
        return this.plugged;
    }

    public boolean getPresent() {
        return this.present;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTechnology() {
        return this.technology;
    }

    public int getTemperature() {
        return this.temperature;
    }

    public int getVoltage() {
        return this.voltage;
    }

    public void setHealth(int i14) {
        this.health = i14;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    public void setPlugged(int i14) {
        this.plugged = i14;
    }

    public void setPresent(boolean z14) {
        this.present = z14;
    }

    public void setStatus(int i14) {
        this.status = i14;
    }

    public void setTechnology(String str) {
        this.technology = str;
    }

    public void setTemperature(int i14) {
        this.temperature = i14;
    }

    public void setVoltage(int i14) {
        this.voltage = i14;
    }
}
