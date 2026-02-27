public class SmartHomeHub {
    public static class SmartDevice {
        private String brand;
        private boolean isOn;

        public SmartDevice(String brand, boolean isOn) {
            this.brand = brand;
            this.isOn = isOn;
        }
        public String toString() {
            return "Brand: " + brand + ", " + (isOn ? "On," : "Off,");
        }
    }
    public static class Hub<T> {
        public T device;

        public void storeDevice(T item) {
            device = item;
        }
        public T getDevice() {
            return device;
        }
        public void statusReport() {
            if (device != null) {
                System.out.println(device + " is stored.");
            }
            else {
                System.out.println("Device not found");
            }
        }
    }
}
