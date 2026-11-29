package ac.rca.oop.encapsulation;

public class Laptop {
   private int serialNumber;
   private String manufacturer;
   private String model;
   private int manufacturedYear;

   public Laptop () {};

   public Laptop(int serialNumber, String manufacturer, String model, int manufacturedYear) {
      this.serialNumber = serialNumber;
      this.manufacturer = manufacturer;
      this.model = model;
      this.manufacturedYear = manufacturedYear;
   }

   public Laptop(int serialNumber, String manufacturer, String model) {
      this.serialNumber = serialNumber;
      this.manufacturer = manufacturer;
      this.model = model;
   }

   public int getSerialNumber() {
      return serialNumber;
   }

   public void setSerialNumber(int serialNumber) {
      this.serialNumber = serialNumber;
   }

   public String getManufacturer() {
      return manufacturer;
   }

   public void setManufacturer(String manufacturer) {
      this.manufacturer = manufacturer;
   }

   public String getModel() {
      return model;
   }

   public void setModel(String model) {
      this.model = model;
   }

   public int getManufacturedYear() {
      return manufacturedYear;
   }

   public void setManufacturedYear(int manufacturedYear) {
      this.manufacturedYear = manufacturedYear;
   }

   @Override
   public String toString() {
      return "\nLaptop{" +
              "\n serialNumber = " + serialNumber +
              ",\n manufacturer = '" + manufacturer + '\'' +
              ",\n model = '" + model + '\'' +
              ",\n manufacturedYear = " + manufacturedYear + "\n" +
              '}' + '\n';
   }
}