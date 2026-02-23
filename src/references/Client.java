package references;

import documents.ShoppingList;

import java.util.Objects;
import java.util.UUID;

public class Client {
    private final UUID id;
    private int personalSale;
    private String name;
    private String surname;

    public Client(String surname, String name, int personalSale) {
        this.id = UUID.randomUUID();
        this.surname = surname;
        this.name = name;
        this.personalSale = personalSale;
    }

    public Client(String surname, String name) {
        this.id = UUID.randomUUID();
        this.surname = surname;
        this.name = name;
    }

    public int getPersonalSale() {
        return personalSale;
    }

    public void setPersonalSale(int personalSale) {
        this.personalSale = personalSale;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Client client)) return false;
        return Objects.equals(client.id, id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("[%s %s]", name, surname);
    }
}