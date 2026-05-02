// SmartLamp adalah anak dari SmartDevice, sekaligus tanda tangan kontrak Connectable
public class SmartLamp extends SmartDevice implements Connectable {

    // Constructor, langsung kasih IP ke induknya pakai super()
    public SmartLamp(String ipAddress) {
        super(ipAddress);
    }

    // Bayar hutang ke SmartDevice, wajib diisi karena turnOn() di atas abstract
    @Override
    public void turnOn() {
        System.out.println("Lampu menyala terang dengan IP " + ipAddress);
    }

    // Bayar hutang ke Connectable, wajib diisi karena udah tanda tangan kontraknya
    @Override
    public void connectWifi() {
        System.out.println("Lampu terhubung ke WiFi rumah");
    }
}