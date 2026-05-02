// Keyword 'abstract' artinya class ini cuma BLUEPRINT, nggak bisa di-new langsung
public abstract class SmartDevice {

    // Ini alamat IP si device, bisa dipakai sama anak-anaknya nanti
    protected String ipAddress;

    // Constructor buat nyimpen IP-nya waktu pertama dibuat
    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Method ini WAJIB di-override sama anak-anaknya, karena tiap device nyalanya beda-beda
    // Nggak ada {}, langsung titik koma aja (;)
    public abstract void turnOn();
}