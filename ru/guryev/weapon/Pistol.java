package ru.guryev.weapon;


public class Pistol extends Weapon {

    private final int maxAmmo;   //максимальная вместимость (не меняется)

    public Pistol(int maxAmmo) {
        super(0); //создаём пустым
        if (maxAmmo < 0) {
            throw new RuntimeException("Вместимость не может быть < 0");
        }
        this.maxAmmo = maxAmmo;
    }

    public Pistol() {
        this(5);
    }

    public int getMaxAmmo() {
        return maxAmmo;
    }

    public int currentAmmo() {
        return ammo();
    }

    public boolean isCharged() {
        return ammo() > 0;
    }


    @Override
    public int load(int count) {
    if (count < 0) {
        throw new IllegalArgumentException("Отрицательного числа патронов быть не может");
    }
    ammo = Math.min(count, getMaxAmmo());
    return count - ammo;
}

    public int unload() {
        int was = ammo;
        ammo = 0;
        return was;
    }

    @Override
    public void shoot() {
        //через protected ammo (8.2)
        if (ammo > 0) {
            System.out.println("Бах!");
            ammo--;
        } else {
            System.out.println("Клац!");
        }

    }

    @Override
    public String toString() {
        return "Пистолет (патронов: " + ammo + "/" + maxAmmo
                + ", " + (isCharged() ? "заряжен" : "разряжен") + ")";
    }
}