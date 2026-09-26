
public class Client extends ClientShort {

    private String activityType;
    private String address;

    // КОНСТРУКТОР

    public Client(int clientId, String name, String activityType,
                  String address, String phone) {

        super(phone, name, clientId);

        setActivityType(activityType);
        setAddress(address);
    }

    // перегруженный конструктор: пункт 6

    public Client(String data) {
        super(
                data.split(";")[4],
                data.split(";")[1],
                Integer.parseInt(data.split(";")[0])
        );

        String[] parts = data.split(";");

        if (parts.length != 5) {
            throw new IllegalArgumentException(
                    "Некорректный формат данных клиента"
            );
        }

        setActivityType(parts[2]);
        setAddress(parts[3]);
    }

    // ВАЛИДАЦИЯ

    public static boolean validateActivityType(String activityType) {
        return activityType != null && !activityType.trim().isEmpty();
    }

    public static boolean validateAddress(String address) {
        return address != null && !address.trim().isEmpty();
    }

    // СЕТТЕРЫ

    public void setActivityType(String activityType) {
        if (!validateActivityType(activityType)) {
            throw new IllegalArgumentException(
                    "Некорректный вид деятельности"
            );
        }
        this.activityType = activityType;
    }

    public void setAddress(String address) {
        if (!validateAddress(address)) {
            throw new IllegalArgumentException(
                    "Некорректный адрес"
            );
        }
        this.address = address;
    }

    // ГЕТТЕРЫ

    public String getActivityType() {
        return activityType;
    }

    public String getAddress() {
        return address;
    }

    // КРАТКАЯ ВЕРСИЯ

    public String toShortString() {
        return "Client №" + clientId + " : " + name;
    }

    // ПОЛНАЯ ВЕРСИЯ

    @Override
    public String toString() {
        return "Client{" +
                "clientId=" + clientId +
                ", name='" + name + '\'' +
                ", activityType='" + activityType + '\'' +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }

    // СРАВНЕНИЕ

    @Override
    public boolean equals(Object obj) {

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

