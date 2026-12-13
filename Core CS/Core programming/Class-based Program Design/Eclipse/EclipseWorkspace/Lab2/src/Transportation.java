import tester.Tester;

interface IMOT {
  boolean isMoreFuelEfficientThan(int mpg);
  boolean motIsMoreFuelEfficientThan(IMOT mot);
  int getMpg();
}

class Bicycle implements IMOT {
  String brand;
  
  Bicycle(String brand) {
    this.brand = brand;
  }
  
  public boolean isMoreFuelEfficientThan(int mpg) {
    return true;
  }
  public boolean motIsMoreFuelEfficientThan(IMOT mot) {
    return true;
  }
  public int getMpg() {
    return 999999; // unlimited
  }
}

class Car implements IMOT {
  String make;
  int mpg;
  
  Car(String make, int mpg) {
    this.make = make;
    this.mpg = mpg;
  }
  
  public boolean isMoreFuelEfficientThan(int mpg) {
    return this.mpg >= mpg;
  }
  public boolean motIsMoreFuelEfficientThan(IMOT mot) {
    return this.mpg >= mot.getMpg();
  }
  public int getMpg() {
    return this.mpg;
  }
}

class PersonT{
  String name;
  IMOT mot;
  
  PersonT(String name, IMOT mot) {
    this.name = name;
    this.mot = mot;
  }
  boolean motMeetsFuelEfficiency(int mpg) {
    return this.mot.isMoreFuelEfficientThan(mpg);
  }
}

class ExamplesPersonT {
  IMOT diamondback = new Bicycle("Diamondback");
  IMOT toyota = new Car("Toyota", 30);
  IMOT lamborgini = new Car("Lamborgini", 17);
  
  PersonT bob = new PersonT("Bob", this.diamondback);
  PersonT bin = new PersonT("Bin", this.toyota);
  PersonT becca = new PersonT("Becca", this.lamborgini);
  
  boolean testIsMoreFuelEfficientThan(Tester t) {
    return t.checkExpect(this.diamondback.isMoreFuelEfficientThan(15), true)
        && t.checkExpect(this.toyota.isMoreFuelEfficientThan(15), true)
        && t.checkExpect(this.lamborgini.isMoreFuelEfficientThan(15), true)
        && t.checkExpect(this.diamondback.isMoreFuelEfficientThan(25), true)
        && t.checkExpect(this.toyota.isMoreFuelEfficientThan(25), true)
        && t.checkExpect(this.lamborgini.isMoreFuelEfficientThan(25), false);
  }
  boolean testMotIsMoreFuelEfficientThan(Tester t) {
    return t.checkExpect(this.diamondback.motIsMoreFuelEfficientThan(this.toyota), true)
        && t.checkExpect(this.diamondback.motIsMoreFuelEfficientThan(this.lamborgini), true)
        && t.checkExpect(this.toyota.motIsMoreFuelEfficientThan(this.diamondback), false)
        && t.checkExpect(this.toyota.motIsMoreFuelEfficientThan(this.lamborgini), true)
        && t.checkExpect(this.lamborgini.motIsMoreFuelEfficientThan(this.diamondback), false)
        && t.checkExpect(this.lamborgini.motIsMoreFuelEfficientThan(this.toyota), false);
  }
}