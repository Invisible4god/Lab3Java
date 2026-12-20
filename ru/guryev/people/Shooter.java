package ru.guryev.people;

import ru.guryev.weapon.Weapon;

public class Shooter {
    private String name;
    private Weapon weapon;

    public Shooter(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void shoot() {
        if (weapon == null) {
            System.out.println(name + ": не могу участвовать в перестрелке");
        } else {
            System.out.print(name + ": ");
            weapon.shoot();
        }
    }

    @Override
    public String toString() {
        return "Стрелок " + name + (weapon != null ? " с " + weapon : " без оружия");
    }
}