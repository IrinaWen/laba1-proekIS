public class ClientShort {
    private int clientId;
    private String name;
    private String phone;

    public ClientShort(String phone, String name, int clientId) {
        this.phone = phone;
        this.name = name;
        this.clientId = clientId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

}
