//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Client client = new Client(144, "Xeno", "Scientist", "Stanley's chest muscles", "+79530750811");
        Client client2 = new Client(
                "145;Stanley;Military;Somewhere;+79530750812"
        );

        System.out.println(client);
        System.out.println(client.toShortString());

        System.out.println("Сравнениния");
        System.out.println(client.equals(client2));
    }

}