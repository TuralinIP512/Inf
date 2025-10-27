package sibsutis.devices;

import java.util.Objects;
import sibsutis.Printable;

public abstract class Device implements Printable{
    protected int device;
    protected int price;
    protected String ip; //ip может быть null

    public Device(int id, int price, String ip){
        this.device = id;
        this.price = price;
        this.ip = ip;
    }

    public abstract String getDeviceType();

    public int split(){
        return 0;
    }

    @Override
    public String sprint(){
        return String.format("Device{id=%d, price=%d, ip=%s, type=%s}",
            device, price, ip != null ? ip : "null", getDeviceType());
    }

    //Реализация equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Device other = (Device) obj;
        return device == other.device &&
               price == other.price &&
               Objects.equals(ip, other.ip);
    }

    // Реализация hashCode
    @Override
    public int hashCode() {
        return Objects.hash(device, price, ip);
    }

    public int getId(){
        return device;
    }

    public int getPrice(){
        return price;
    }

    public String getIp(){
        return ip;
    }
}