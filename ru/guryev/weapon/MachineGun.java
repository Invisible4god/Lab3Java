package ru.guryev.weapon;

public class MachineGun extends Pistol {
    private final int fireRate;

    public MachineGun() {
        super(30);
        this.fireRate = 30;
    }

    public MachineGun(int maxAmmo) {
        super(maxAmmo);
        this.fireRate = Math.max(1, maxAmmo / 2);
    }

    public MachineGun(int maxAmmo, int fireRate) {
        super(maxAmmo);
        if (fireRate <= 0) {
            throw new IllegalArgumentException("Скорострельность должна быть положительной");
        }
        this.fireRate = fireRate;
    }

    public int getFireRate() {
        return fireRate;
    }

    @Override
    public void shoot() {
        for (int i = 0; i < fireRate; i++) {
            super.shoot();
        }
    }

    //стрелять N секунд
    public void shoot(int seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException("Секунды не могут быть отрицательными");
        }
        int total = seconds * fireRate;
        for (int i = 0; i < total; i++) {
            super.shoot();
        }
    }

    @Override
    public String toString() {
        return "Автомат (патронов: " + currentAmmo() + "/" + getMaxAmmo()
                + ", скорострельность: " + fireRate + ")";
    }
}