
public class ClientShort {

    protected int clientId;
    protected String name;
    protected String phone;

    public ClientShort(String phone, String name, int clientId) {
        setPhone(phone);
        setName(name);
        setClientId(clientId);
    }

    // ВАЛИДАЦИЯ

    public static boolean validateClientId(int clientId) {
        return clientId > 0;
    }

    public static boolean validateName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean validatePhone(String phone) {
        return phone != null && phone.matches("\\+?[0-9\\- ]{7,20}");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }

    // ГЕТТЕРЫ

    public int getClientId() {
        return clientId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    // СЕТТЕРЫ

    public void setClientId(int clientId) {
        check(validateClientId(clientId), "Некорректный ID клиента");
        this.clientId = clientId;
    }

    public void setName(String name) {
        check(validateName(name), "Некорректное название");
        this.name = name;
    }

    public void setPhone(String phone) {
        check(validatePhone(phone), "Некорректный телефон");
        this.phone = phone;
    }

    // КРАТКАЯ ВЕРСИЯ

    @Override
    public String toString() {
        return "Client №" + clientId + " : " + name;
    }
}
