package ru.guryev.people;

public class Name {
    private final String surname;
    private final String firstName;
    private final String patronymic;

    public Name(String firstName) {
        this(null, firstName, null);
    }

    public Name(String firstName, String surname) {
        this(surname, firstName, null);
    }

    public Name(String surname, String firstName, String patronymic) {
        if ((surname == null || surname.isEmpty())
                && (firstName == null || firstName.isEmpty())
                && (patronymic == null || patronymic.isEmpty())) {
            throw new IllegalArgumentException("Хотя бы один параметр имени должен быть задан");
        }
        this.surname = surname;
        this.firstName = firstName;
        this.patronymic = patronymic;
    }

    public String getSurname() {
        return surname;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (surname != null && !surname.isEmpty()) sb.append(surname);
        if (firstName != null && !firstName.isEmpty()) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(firstName);
        }
        if (patronymic != null && !patronymic.isEmpty()) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(patronymic);
        }
        return sb.toString();
    }
}