//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Client client = new Client(144, "Xeno", "Scientist", "Stanley's chest muscles", "+79530750811");

        System.out.println(client.getName());
        System.out.println(client.getPhone());
    }

}