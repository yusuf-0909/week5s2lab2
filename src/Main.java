public class Main {
    public void main(String[] args) {
        Aviation.Flight flight1 = new Aviation.Flight(250166, "The Hague", "14A", "B12");
        System.out.println(flight1);
        System.out.println();

        SmartHomeHub.SmartDevice s1 = new SmartHomeHub.SmartDevice("Samsung", false);
        SmartHomeHub.Hub<SmartHomeHub.SmartDevice> hub = new SmartHomeHub.Hub<>();
        hub.storeDevice(s1);
        hub.statusReport();
        System.out.println();

        Library.Professor jim = new Library.Professor("Jim Halpert");
        Library.Book b1 = new Library.Book("The Echo Maker", "Richard Powers");
        Library.LibrarySystem sys = new Library.LibrarySystem();
        sys.checkout(jim, b1);
    }
}