public class Building {
    String name;
    String address;
    int numberOfFloors;

    // Method untuk menambah data
    void addBuilding(String name, String address, int numberOfFloors) {
        this.name = name;
        this.address = address;
        this.numberOfFloors = numberOfFloors;
    }

    // Method untuk menampilkan data
    void showBuilding() {
        System.out.println("================================");
        System.out.println("Building Name: " + name);
        System.out.println("Building Address: " + address);
        System.out.println("Number of Floors: " + numberOfFloors);
        System.out.println("================================");
    }
}