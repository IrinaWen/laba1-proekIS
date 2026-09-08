public class Client {

    private int clientId;
    private String name;
    private String activityType;
    private String address;
    private String phone;

    // конструктор

    public Client(int clientId, String name, String activityType, String address, String phone) {

        if (!validateClientId(clientId)) {
            throw new IllegalArgumentException("Некорректный ID клиента");
        }

        if (!validateName(name)) {
            throw new IllegalArgumentException("Некорректное название");
        }

        if (!validateActivityType(activityType)) {
            throw new IllegalArgumentException("Некорректный вид деятельности");
        }

        if (!validateAddress(address)) {
            throw new IllegalArgumentException("Некорректный адрес");
        }

        if (!validatePhone(phone)) {
            throw new IllegalArgumentException("Некорректный телефон");
        }

        this.clientId = clientId;
        this.name = name;
        this.activityType = activityType;
        this.address = address;
        this.phone = phone;
    }
    // ГЕТТЕРЫ

    public int getClientId() {
        return clientId;
    }

    public String getName() {
        return name;
    }

    public String getActivityType() {
        return activityType;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    //  СЕТТЕРЫ (С ВАЛИДАЦИЕЙ)

    public void setClientId(int clientId) {

        if (!validateClientId(clientId)) {
            throw new IllegalArgumentException("Некорректный ID клиента");
        }

        this.clientId = clientId;
    }

    public void setActivityType(String activityType) {

        if (!validateActivityType(activityType)) {
            throw new IllegalArgumentException("Некорректный вид деятельности");
        }

        this.activityType = activityType;
    }

    public void setAddress(String address) {

        if (!validateAddress(address)) {
            throw new IllegalArgumentException("Некорректный адрес");
        }

        this.address = address;
    }

    public void setPhone(String phone) {

        if (!validatePhone(phone)) {
            throw new IllegalArgumentException("Некорректный телефон");
        }

        this.phone = phone;
    }

    // ЗДЕСЬ ВАЛИДАЦИЯ
    public static boolean validateClientId(int clientId) {
        return clientId > 0;
    }

    public static boolean validateName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean validateActivityType(String activityType) {
        return activityType != null && !activityType.trim().isEmpty();
    }

    public static boolean validateAddress(String address) {
        return address != null && !address.trim().isEmpty();
    }

    public static boolean validatePhone(String phone) {
        return phone != null && phone.matches("\\+?[0-9\\- ]{7,20}");
    }

}


