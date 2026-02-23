package documents;

import references.Client;
import references.Nomenclature;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;


public class ShoppingList {
    private final UUID id;
    private Client client;
    private final List<Nomenclature> list = new ArrayList<>();

    public ShoppingList() {
        this.id = UUID.randomUUID();
    }

    public List<Nomenclature> getList() {
        return list;
    }

    public void addNomenclature(Nomenclature nomenclature) {
        list.add(nomenclature);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ShoppingList shoppingList)) return false;
        return Objects.equals(shoppingList.id, id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
