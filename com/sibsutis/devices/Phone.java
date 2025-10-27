package sibsutis.devices;

public class Phone extends Device{

    public Phone(int id, int price){
        super(id, price, null);
    }

    public Phone(int id, int price, String ip){
        super(id, price, ip);
    }

    @Override
    public String getDeviceType(){
        return "Телефон";
    }

    @Override
    public String sprint(){
        return String.format("Phone{id = %d, price = %d, ip = %d}", 
            device, price, ip != null ? ip : "null");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        
        return true;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}