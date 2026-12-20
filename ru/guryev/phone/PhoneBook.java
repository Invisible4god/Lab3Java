package ru.guryev.phone;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private final Map<String, String> nameToPhone = new LinkedHashMap<>();

    public String add(String phone, String name) {
        String old = nameToPhone.get(name);
        nameToPhone.put(name, phone);
        return old;
    }

    public boolean remove(String name) {
    if (name == null || name.isEmpty()) {
        return false;
    }
    if (!nameToPhone.containsKey(name)) {
        return false;
    }
    nameToPhone.remove(name);
    return true;
}

    public String getPhone(String name) {
        return nameToPhone.get(name);
    }

    public boolean containsName(String name) {
        return nameToPhone.containsKey(name);
    }

    public boolean containsPhone(String phone) {
        return nameToPhone.containsValue(phone);
    }

    public int size() {
        return nameToPhone.size();
    }

    public String[] allPairs() {
        String[] result = new String[nameToPhone.size()];
        int i = 0;
        for (Map.Entry<String, String> e : nameToPhone.entrySet()) {
            result[i++] = e.getValue() + " - " + e.getKey();
        }
        return result;
    }

    public String[] allPhones() {
        return nameToPhone.values().toArray(new String[0]);
    }

    public String[] allNames() {
        return nameToPhone.keySet().toArray(new String[0]);
    }

    public String[] namesStartingWith(String prefix) {
        List<String> list = new ArrayList<>();
        for (String name : nameToPhone.keySet()) {
            if (name.startsWith(prefix)) {
                list.add(name);
            }
        }
        return list.toArray(new String[0]);
    }

    @Override
    public String toString() {
        if (nameToPhone.isEmpty()) return "[]";
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (Map.Entry<String, String> e : nameToPhone.entrySet()) {
            if (!first) sb.append(", ");
            sb.append(e.getValue()).append(" - ").append(e.getKey());
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
}