//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    public static void main(String[] args) {

        Client client = new Client(
                144,
                "Xeno",
                "Scientist",
                "puryry",
                "+79530750811"
        );

        Client client2 = new Client(
                "145;Stanley;Military;Somewhere;+79530750812"
        );

        System.out.println(client);
        System.out.println(client.toShortString());

        System.out.println("Сравнение");
        System.out.println(client.equals(client2));

        // Проверка ClientShort
        ClientShort shortClient = new ClientShort(
                "+79530750811",
                "Xeno",
                144
        );

        System.out.println(shortClient);
    }
}
