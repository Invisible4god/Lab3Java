package ru.guryev.weapon;

public abstract class Weapon {
    protected int ammo;   // 8.2: было private, стало protected

    public Weapon(int ammo) {
        if (ammo < 0) throw new RuntimeException("Патронов не может быть < 0");
        this.ammo = ammo;
    }

    public abstract void shoot();

    public int ammo() {
        return ammo;
    }

    
    public boolean getAmmo() {
        if (ammo == 0) return false;
        ammo--;
        return true;
    }

    public int load(int ammo) {
        if (ammo < 0) throw new RuntimeException("Патронов не может быть < 0");
        int tmp = this.ammo;
        this.ammo = ammo;
        return tmp;
    }
}