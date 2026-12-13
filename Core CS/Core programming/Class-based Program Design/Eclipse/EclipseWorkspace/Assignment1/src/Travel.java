interface IHousing {}

class Hut implements IHousing {
  int capacity;
  int population;
  
  Hut(int capacity, int population) {
    this.capacity = capacity;
    this.population = population;
  }
}

class Inn implements IHousing {
  String name;
  int capacity;
  int population;
  int stalls;
  
  Inn(String name, int capacity, int population, int stalls) {
    this.name = name;
    this.capacity = capacity;
    this.population = population;
    this.stalls = stalls;
  }
}

class Castle implements IHousing {
  String name;
  String familyName;
  int population;
  int stalls;
  int carriages;
  
  Castle(String name, String familyName, int population, int carriages) {
    this.name = name;
    this.familyName = familyName;
    this.population = population;
    this.carriages = carriages;
  }
}

interface ITransportation {}

class Horse implements ITransportation {
  String name;
  String color;
  IHousing from;
  IHousing to;
  
  Horse(String name, String color, IHousing from, IHousing to) {
    this.name = name;
    this.color = color;
    this.from = from;
    this.to = to;
  }
}

class Carriage implements ITransportation {
  int tonnage;
  IHousing from;
  IHousing to;
  
  Carriage(int tonnage, IHousing from, IHousing to) {
    this.tonnage = tonnage;
    this.from = from;
    this.to = to;
  }
}

class ExamplesTravel {
  ExamplesTravel() {}
  
  IHousing hovel = new Hut(5, 1);
  IHousing winterfell = new Castle("Winterfell", "Stark", 500, 6);
  IHousing crossroads = new Inn("Inn At The Crossroads", 40, 20, 12);
}