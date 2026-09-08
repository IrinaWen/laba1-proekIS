public class Client {

    private int clientId;
    private String name;
    private String activityType;
    private String address;
    private String phone;

    //  конструктор

    public Client(int clientId, String name, String activityType,
                  String address, String phone) {

        check(validateClientId(clientId), "Некорректный ID клиента");
        check(validateName(name), "Некорректное название");
        check(validateActivityType(activityType), "Некорректный вид деятельности");
        check(validateAddress(address), "Некорректный адрес");
        check(validatePhone(phone), "Некорректный телефон");

        this.clientId = clientId;
        this.name = name;
        this.activityType = activityType;
        this.address = address;
        this.phone = phone;
    }

    // перегруженный клиент: пункт 6
    public Client (String data){
        String[]parts = data.split(";");
        if (parts.length!=5){
            throw new IllegalArgumentException("Некорректный формат данных клиента");
        }
        setClientId(Integer.parseInt(parts[0]));
        setName(parts[1]);
        setActivityType(parts[2]);
        setAddress(parts[3]);
        setPhone(parts[4]);
    }

    // ВАЛИДАЦИЯ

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

    // для всех проверка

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

    public String getActivityType() {
        return activityType;
    }

    public String getAddress() {
        return address;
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

    public void setActivityType(String activityType) {
        check(validateActivityType(activityType), "Некорректный вид деятельности");
        this.activityType = activityType;
    }

    public void setAddress(String address) {
        check(validateAddress(address), "Некорректный адрес");
        this.address = address;
    }

    public void setPhone(String phone) {
        check(validatePhone(phone), "Некорректный телефон");
        this.phone = phone;
    }

    // вывод на экран.
    // краткая версия:

    public String toShortString (){
        return "Client №" + clientId + " : " + name;
    }

    // полная версия
    @Override
    public String toString () {
        return "Client{" +
                "clientId=" + clientId +
                ", name='" + name + '\'' +
                ", activityType='" + activityType + '\'' +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }

    @Override
    public boolean equals (Object obj){
        if (this == obj)
            return true;

        if (!(obj instanceof Client)) {
            return false;
        }
        Client other = (Client) obj;
        return clientId == other.clientId &&
                name.equals(other.name) &&
                activityType.equals(other.activityType) &&
                address.equals(other.address) &&
                phone.equals(other.phone);
    }
}