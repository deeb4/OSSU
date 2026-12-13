import tester.*;

/*
Problem 2.4 on page 17

Problem 3.1 on page 25

Problem 4.4 on page 34

Problem 5.3 on page 43

Problem 10.6 on page 102

Problem 11.2 on page 113

Problem 14.7 on page 140
*/

// Problem 2.4 on page 17
class Automobile{
  String model;
  int price; // in dollars
  double mileage; // in miles per gallon
  boolean used;
  
  Automobile(String model, int price, double mileage, boolean used){
    this.model = model;
    this.price = price;
    this.mileage = mileage;
    this.used = used;
  }
}

// Problem 3.1 on page 25
// real estate assistant
class House{
  String kind;
  int rooms;
  Address address;
  int askingPrice;
  
  House(String kind, int rooms, Address address, int askingPrice){
    this.kind = kind;
    this.rooms = rooms;
    this.address = address;
    this.askingPrice = askingPrice;
  }
}

class Address{
  int streetNumber;
  String streetName;
  String city;
  
  Address(int streetNumber, String streetName, String city){
    this.streetNumber = streetNumber;
    this.streetName = streetName;
    this.city = city;
  }
}

// Problem 5.3 on page 43
class Listing{
  House house;
  int askingPrice;
  String agentName;
  
  Listing(House house, int askingPrice, String agentName){
    this.house = house;
    this.askingPrice = askingPrice;
    this.agentName = agentName;
  }
}


// Problem 4.4 on page 34
//bank account
interface IAccount{
}

class Checking implements IAccount{
  int id;
  String name;
  int currentBalance;
  int minimumBalance;
  
  Checking(int id, String name, int currentBalance, int minimumBalance){
    this.id = id;
    this.name = name;
    this.currentBalance = currentBalance;
    this.minimumBalance = minimumBalance;
  }
}

class Saving implements IAccount{
  int id;
  String name;
  int currentBalance;
  double interestRate;
  
  Saving(int id, String name, int currentBalance, double interestRate){
    this.id = id;
    this.name = name;
    this.currentBalance = currentBalance;
    this.interestRate = interestRate;
  }
}

class CD implements IAccount{
  int id;
  String name;
  int currentBalance;
  int minimumBalance;
  double interestRate;
  String maturityDate;
  
  CD(int id, String name, int currentBalance, double interestRate, String maturityDate){
    this.id = id;
    this.name = name;
    this.currentBalance = currentBalance;
    this.interestRate = interestRate;
    this.maturityDate = maturityDate;
  }
}

// Figure 22 on page 43
// weather record
interface IWR{
  
}
// empty weather record
class MTWR implements IWR{
  MTWR(){}
}

class ConsWR implements IWR{
  WeatherRecord fst;
  IWR rst;
  
  ConsWR(WeatherRecord fst, IWR rst){
    this.fst = fst;
    this.rst = rst;
  }
}

class WeatherRecord{
  Date d;
  TemperatureRange today;
  TemperatureRange normal;
  TemperatureRange record;
  int precipitation;
  
  WeatherRecord(Date d, TemperatureRange today, TemperatureRange normal, TemperatureRange record, int precipitation) {
    this.d = d;
    this.today = today;
    this.normal = normal;
    this.record = record;
    this.precipitation = precipitation;
  }
  
  //Problem 11.2 on page 113
   /*
     TEMPLATE:
     Fields:
     ... this.d ...      -- Date
     ... this.today ...  -- TemperatureRange
     ... this.normal ... -- TemperatureRange
     ... this.record ... -- TemperatureRange
     Methods:
     ... this.withinRange() ... -- boolean
     ... this.rainyDay(int value) ... -- boolean
     ... this.recordDay() ... -- boolean
  */
  
   // determines whether today’s high and low were within the normal range
   boolean withinRange() {
     return this.today.low >= this.normal.low && this.today.high <= this.normal.high;
   }
   // determines whether the precipitation is higher than some given value
   boolean rainyDay(int value) {
     return this.precipitation > value;
   }
   // determines whether the temperature broke either the high or the low record
   boolean recordDay() {
     return this.today.low >= this.record.low && this.today.high <= this.record.high;
   }
}

class Date {
  int day;
  int month;
  int year;
  
  Date(int day, int month, int year) {
    this.day = day;
    this.month = month;
    this.year = year;
  }
}

class TemperatureRange {
  int high;
  int low;
  
  TemperatureRange(int low, int high) {
    this.low = low;
    this.high = high;
  }
}

// Problem 10.6 on page 102
//represent information about an image
class Image {
  int width;  // in pixels
  int height; // in pixels
  String source;
  
  Image(int width, int height, String source) {
    this.width = width;
    this.height = height;
    this.source = source;
  }
  /*
   * TEMPLATE:
   * Fields:
   * ... this.width ...  -- int
   * ... this.height ... -- int
   * ... this.source ... -- String
   * 
   * Methods:
   * ... this.sizeString(Image) -- String
   */
  
  String sizeString(Image image) {
    if (image.width * image.height <= 10000)
      return "small";
    
    else if (image.width * image.height <= 1000000)
      return "medium";
   
    else return "large";
  }
}

// Problem 14.7 on page 140
// keep track of the items in the grocery chain
// weight in grams, price in cents
interface IItem {
  int unitPrice();
  boolean lowerUnitPrice(int amount);
}

class IceCream implements IItem{
  String brandName;
  String flavor;
  int weight;
  int price;
  
  IceCream(String brandName, String flavor, int weight, int price){
    this.brandName = brandName;
    this.flavor = flavor;
    this.weight = weight;
    this.price = price;
  }
  
  /*
     TEMPLATE:
     ... this.brandName ... -- String
     ... this.flavor ...    -- String
     ... this.weight ...    -- int
     ... this.price ...     -- int
     
     Methods:
     unitPrice()      -- int
     lowerUnitPrice() -- boolean
     cheaperThan(IceCream i)    -- boolean
   */
  
  public int unitPrice(){
    return this.price / this.weight;
  }
  
  public boolean lowerUnitPrice(int amount) {
    return this.price < amount;
  }
  
  boolean cheaperThan(IceCream i) {
    return this.price < i.price;
  }
}

class Coffee implements IItem{
  String brandName;
  boolean decaffeinated;
  int weight;
  int price;
  
  Coffee(String brandName, boolean decaffeinated, int weight, int price){
    this.brandName = brandName;
    this.decaffeinated = decaffeinated;
    this.weight = weight;
    this.price = price;
  }
  
  /*
  TEMPLATE:
  ... this.brandName ... -- String
  ... his.decaffeinated ... -- boolean
  ... this.weight ...    -- int
  ... this.price ...     -- int
  
  Methods:
  unitPrice()      -- int
  lowerUnitPrice(int amount) -- boolean
  cheaperThan(Coffee c)    -- boolean
*/
  
  public int unitPrice(){
    return this.price / this.weight;
  }
  public boolean lowerUnitPrice(int amount) {
    return this.price < amount;
  }
  
  boolean cheaperThan(Coffee c) {
    return this.price < c.price;
  }
}
  
class Juice implements IItem{
  String brandName;
  String flavor;
  String packaging;
  int weight;
  int price;
  
  Juice(String brandName, String flavor, String packaging, int weight, int price){
    this.brandName = brandName;
    this.flavor = flavor;
    this.packaging = packaging;
    this.weight = weight;
    this.price = price;
  }
  
  /*
  TEMPLATE:
  ... this.brandName ... -- String
  ... this.flavor ...    -- String
  ... this.packaging...  -- String
  ... this.weight ...    -- int
  ... this.price ...     -- int
  
  Methods:
  unitPrice()      -- int
  lowerUnitPrice() -- boolean
  cheaperThan(Juice j)    -- boolean
*/
  
  public int unitPrice(){
    return this.price / this.weight;
  }
  
  public boolean lowerUnitPrice(int amount) {
    return this.price < amount;
  }
  
  boolean cheaperThan(Juice j) {
    return this.price < j.price;
  }
}


class ExamplesProblems{
  ExamplesProblems() {}
  // House examples, real estate assistant (Problem 2.4 on page 17)
  Address brookline = new Address(23, "Mable Street", "Brookline");
  Address newton = new Address(5, "Joye Road", "Newton");
  Address waltham = new Address(83, "Winslow Road", "Waltham");
  
  House ranch = new House("Ranch", 7, this.brookline, 375000);
  House clonial = new House("Clonial", 9, this.newton, 450000);
  House cape = new House("Cape", 6, this.waltham, 235000);
  
  // Listing (Problem 5.3 on page 43)
  Listing lst1 = new Listing(this.ranch, 350000, "Agent1");
  
  // IAccount examples (Problem 4.4 on page 34)
  IAccount eral = new Checking(1729, " Earl Gray", 1250, 500);
  IAccount ima = new CD(4104, "Ima Flatt", 10123, 0.04, "June 1, 2005");
  IAccount annie = new Saving(2992, "Annie Proulx", 800, 0.035);
  
  // Figure 22 on page 43
  IWR empty = new MTWR();
  Date d1 = new Date(12, 5, 1976);
  int precipitation = 35;
  TemperatureRange today = new TemperatureRange(11, 25);
  TemperatureRange normal = new TemperatureRange(10, 26);
  TemperatureRange record = new TemperatureRange(12, 26);
  WeatherRecord wr1 = new WeatherRecord(this.d1, this.today, this.normal, this.record, this.precipitation);
  IWR wrs1 = new ConsWR(wr1, this.empty);
  
  // Problem 10.6 on page 102
  Image i1 = new Image(20, 30, "Source1");
  boolean testSizeString(Tester t) {
    return t.checkExpect(i1.sizeString(i1), "small");
  }
  
  // Problem 11.2 on page 113
  Date d2 = new Date(30, 5, 1976);
  int precipitation1 = 30;
  TemperatureRange today1 = new TemperatureRange(12, 25);
  TemperatureRange normal1 = new TemperatureRange(10, 23);
  TemperatureRange record1 = new TemperatureRange(11, 26);
  WeatherRecord wr12 = new WeatherRecord(this.d1, this.today, this.normal, this.record, this.precipitation);
  WeatherRecord wr13 = new WeatherRecord(this.d2, this.today1, this.normal1, this.record1, this.precipitation1);
  boolean testWithinRange(Tester t) {
    return t.checkExpect(wr12.withinRange(), true)
        && t.checkExpect(wr13.withinRange(), false);
  }
  boolean testRainyDay(Tester t) {
    return t.checkExpect(wr12.rainyDay(20), true)
        && t.checkExpect(wr13.rainyDay(40), false);
  }
  boolean testRecordDay(Tester t) {
    return t.checkExpect(wr12.recordDay(), false)
        && t.checkExpect(wr13.recordDay(), true);
  }
  
  //Problem 14.7 on page 140
  IceCream icecream1 = new IceCream("brand1", "Chocolate", 300, 600);
  IceCream icecream2 = new IceCream("brand2", "Chocolate", 400, 400);
  
  boolean testUnitPrice(Tester t) {
    return t.checkExpect(icecream1.unitPrice(), 2);
  }
  
  boolean testLowerUnitPrice(Tester t) {
    return t.checkExpect(icecream1.lowerUnitPrice(500), false);
  }
  
  boolean testCheaperThan(Tester t) {
    return t.checkExpect(icecream1.cheaperThan(icecream2), false);
  }
}