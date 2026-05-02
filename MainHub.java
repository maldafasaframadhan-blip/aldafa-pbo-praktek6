public class MainHub {
    public static void main(String[] args) {

        // Upcasting: objek SmartLamp disimpen di wadah SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.10");

        // Panggil turnOn() dari wadah SmartDevice
        device.turnOn();

        // DOWNCASTING: Paksa wadah SmartDevice ganti jadi Connectable
        // biar bisa manggil connectWifi() yang nggak ada di SmartDevice!
        Connectable connectable = (Connectable) device;
        connectable.connectWifi();
    }
}