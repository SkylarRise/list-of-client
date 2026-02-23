import documents.ShoppingList;
import references.Client;
import references.Nomenclature;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class ClientProcessing {

    static void addToLogger(String txtMessage, boolean thisError) {
        if (thisError) SimpleLogger.error(txtMessage);
        if (!thisError) SimpleLogger.info(txtMessage);
    }

    static void processing(List<ShoppingList> shoppingLists) {

        Map<Client, Integer> map = new HashMap<>();

        for (ShoppingList currentSP : shoppingLists) {

            Client client = currentSP.getClient();

            if (client == null) {
                String txtMessage = String.format("Не удалось получить клиента. При обработке листа покупок %s",
                        currentSP.toString());

                addToLogger(txtMessage, true);

                continue;
            }

            int personalSale = client.getPersonalSale();

            if (personalSale <= 0) {
                String txtMessage = String.format("Скидка клиента %s меньше либо равна нулю.",
                        client.toString());

                addToLogger(txtMessage, true);

                continue;
            }

            int sum = currentSP.getList().stream()
                    .mapToInt(n -> n.getPrice())
                    .sum();
            int result = sum - (sum * personalSale / 100);

            map.merge(client, result, Integer::sum);

        }

        Map<String, Integer> nameCount = new HashMap<>();

        for (ShoppingList sp : shoppingLists) {
            Client c = sp.getClient();
            nameCount.merge(c.getName(), 1, Integer::sum);
        }

        for (Map.Entry<Client, Integer> entry : map.entrySet()) {
            Client c = entry.getKey();
            int total = entry.getValue();

            if (nameCount.get(c.getName()) == 1) {
                System.out.println(c.getName() + " : " + total);
            } else {
                System.out.println(c.getName() + " " + c.getSurname() + " : " + total);
            }
        }

    }
}

public class Main {

    /**
     * Тестовые данные для реализации задачи:
     * 1) Создается документ "Shopping list".
     * 2) Устанавливается Client.
     * 3) Добавляется Nomenclature.
     * 4) Возвращается список документов ShoppingList.
     */
    public static List<ShoppingList> clientList() {

        ShoppingList listIgor = new ShoppingList();
        listIgor.setClient(new Client("Усков", "Игорь", 5));
        listIgor.addNomenclature(new Nomenclature("Хлеб", 40));
        listIgor.addNomenclature(new Nomenclature("Вода", 50));
        listIgor.addNomenclature(new Nomenclature("Масло", 190));

        ShoppingList listEgor = new ShoppingList();
        listEgor.setClient(new Client("Симкин", "Егор", 2));
        listEgor.addNomenclature(new Nomenclature("Лимонад", 50));
        listEgor.addNomenclature(new Nomenclature("Сухарики", 25));
        listEgor.addNomenclature(new Nomenclature("Мыло", 30));

        ShoppingList listPavel = new ShoppingList();
        listPavel.setClient(new Client("Симкин", "Павел", 3));
        listPavel.addNomenclature(new Nomenclature("Стиральный порошок", 350));
        listPavel.addNomenclature(new Nomenclature("Носки", 150));

        ShoppingList listPavelTwo = new ShoppingList();
        listPavelTwo.setClient(new Client("Симкин", "Павел", 12));
        listPavelTwo.addNomenclature(new Nomenclature("Нож", 2400));
        listPavelTwo.addNomenclature(new Nomenclature("Отвертка", 240));

        return new ArrayList<>(List.of(listIgor, listEgor, listPavel, listPavelTwo));
    }

    public static void main(String[] args) {

        // Обработка списка клиентов.
        ClientProcessing.processing(clientList());

    }
}
