package references;

import java.util.Objects;
import java.util.UUID;

public class Nomenclature {
    private final UUID id;
    private String name;
    int price;

    public Nomenclature(String name, int price) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Nomenclature nomenclature)) return false;
        return Objects.equals(nomenclature.id, id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Наименование: %s; Цена: %s", name, price);
    }
}
