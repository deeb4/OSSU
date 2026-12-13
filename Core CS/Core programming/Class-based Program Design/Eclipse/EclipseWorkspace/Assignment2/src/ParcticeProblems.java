import tester.Tester;

/*
Problem 10.6 on page 102

Problem 11.2 on page 113

Problem 12.1 on page 125

Problem 14.7 on page 140

Problem 15.2 on page 149

Problem 15.3 on page 149

Problem 15.8 on page 171
*/

// Problem 10.6 on page 102
// represent information about an image
class Image {
  int width; // in pixels
  int height; // in pixels
  String source;
  Image(int width, int height, String source) {
  this.width = width;
  this.height = height;
  this.source = source;
  }
  String sizeString() {
    if      (this.width * this.height <= 10000)   return "small";
    else if (this.width * this.height <= 1000000) return "medium";
    else                                          return "large";
  }
}
// Problem 11.2 on page 113
// Weather
class WeatherRecord {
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
  boolean withinRange() {
    return this.today.high <= this.normal.high
        && this.today.low  >= this.normal.low;
  }
  boolean rainyDay(int precipitation) {
    return this.precipitation > precipitation;
  }
  boolean recordDay() {
    return this.today.high >= this.record.high
        || this.today.low  <= this.record.low;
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
  
  TemperatureRange(int high, int low) {
    this.high = high;
    this.low = low;
  }
}
// Problem 12.1 on page 125
// Collect all fragments of Dot and Circle and complete the class
// hierarchy in figures 47 and 48. Also collect the examples and build 
// a working test suite for the hierarchy.
interface IShape {
  // to compute the area of this shape
  double area();
  // to compute the distance of
  // this shape to the origin
  double distTo0();
  // is the given point within
  // the bounds of this shape?
  boolean in(CartPt p);
  // compute the bounding box
  // for this shape
  Square bb();
}
class Square implements IShape {
  int size;
  CartPt loc; // bottom left
  
  Square(CartPt loc, int size) {
    this.loc = loc;
    this.size = size;
  }
  public double area() {
    return this.size * this.size;
  }
  public double distTo0() {
    return this.loc.distTo0();
  }
  public boolean in(CartPt p){
    return
        this.between(this.loc.x, p.x, this.size)
     && this.between(this.loc.y, p.y, this.size);
  }
  public Square bb() {
    return this;
  }
  // is x in the interval [lft,lft + wdth]?
  boolean between(int lft, int x, int wdth) {
    return lft <= x && x <= lft + wdth;
  }
}
class Circle implements IShape {
  CartPt loc; // center
  int radius;
  
  Circle(CartPt loc, int radius) {
    this.loc = loc;
    this.radius = radius;
  }
  public double area() {
    return Math.PI * this.radius * this.radius;
  }
  public double distTo0() {
    return this.loc.distTo0() - this.radius; // center to origin - radius
  }
  public boolean in(CartPt p){
    return
        this.loc.distanceTo(p) <= this.radius;
  }
  public Square bb() {
    return new Square(this.loc.translate(this.radius), 2 * this.radius);
  }
  // is x in the interval [lft,lft + wdth]?
  boolean between(int lft, int x, int wdth) {
    return lft <= x && x <= lft + wdth;
  }
}
class Dot implements IShape {
  CartPt loc;
  
  Dot(CartPt loc) {
    this.loc = loc;
  }
  public double area() {
    return 0;
  }
  public double distTo0() {
    return this.loc.distTo0();
  }
  public boolean in(CartPt p){
    return this.loc.same(p);
  }
  public Square bb() {
    return new Square(this.loc, 0);
  }
  // is x in the interval [lft,lft + wdth]?
  boolean between(int lft, int x, int wdth) {
    return lft <= x && x <= lft + wdth;
  }
}
class CartPt {
  int x;
  int y;
  
  CartPt(int x, int y) {
    this.x = x;
    this.y = y;
  }
  // to compute the distance of this point to the origin
  double distTo0(){
  return Math.sqrt((this.x * this.x) + (this.y * this.y));
  }
  // are this CartPt and p the same?
  boolean same(CartPt p) {
  return (this.x == p.x) && (this.y == p.y);
  }
  // compute the distance between this CartPt and p
  double distanceTo(CartPt p) {
    return
        Math.sqrt((this.x - p.x) * (this.x - p.x) + (this.y - p.y) * (this.y - p.y));
  }
  // create a point that is delta pixels (up,left) from this
  CartPt translate(int delta) {
    return new CartPt(this.x - delta, this.y - delta);
  }
}
//Problem 14.7 on page 140
//keep track of the items in the grocery chain
//weight in grams, price in cents
interface IItem {
  int unitPrice();
  boolean lowerUnitPrice(int amount);
}

class IceCream implements IItem {
  String brandName;
  String flavor;
  int weight;
  int price;

  IceCream(String brandName, String flavor, int weight, int price) {
    this.brandName = brandName;
    this.flavor = flavor;
    this.weight = weight;
    this.price = price;
}

  /*
    TEMPLATE:
    
    Fields:
    ... this.brandName ... -- String
    ... this.flavor ...    -- String
    ... this.weight ...    -- int
    ... this.price ...     -- int
    
    Methods:
    unitPrice()      -- int
    lowerUnitPrice() -- boolean
    cheaperThan(IceCream i)    -- boolean
  */

  public int unitPrice() {
    return this.price / this.weight;
  }

  public boolean lowerUnitPrice(int amount) {
    return this.price < amount;
  }

  boolean cheaperThan(IceCream i) {
    return this.price < i.price;
  }
}

class Coffee implements IItem {
  String brandName;
  boolean decaffeinated;
  int weight;
  int price;

  Coffee(String brandName, boolean decaffeinated, int weight, int price) {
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

  Juice(String brandName, String flavor, String packaging, int weight, int price) {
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

  public int unitPrice() {
    return this.price / this.weight;
  }

  public boolean lowerUnitPrice(int amount) {
    return this.price < amount;
  }
  
  boolean cheaperThan(Juice j) {
    return this.price < j.price;
  }
}
// Problem 15.2 on page 149
interface ILog {
  // to compute the total number of miles recorded in this log
  double miles();
  //to extract those entries in this log for the given month and year
  ILog oneMonth(int month, int year);
  // to compute distance run in a given month
  double totalDistance(int month, int year);
  // to compute the length of the longest run ever
  double longest();
}
class MTLog implements ILog {
  MTLog() {}
  public double miles() {
    return 0.0;
  }
  public ILog oneMonth(int month, int year) {
    return this;
  }
  public double totalDistance(int month, int year) {
    return 0.0;
  }
  public double longest() {
    return 0.0;
  }
}
class ConsLog implements ILog {
  Entry fst;
  ILog rst;
  ConsLog(Entry fst, ILog rst) {
    this.fst = fst;
    this.rst = rst;
  }
  public double miles() {
    return this.fst.distance + this.rst.miles();
  }
  public ILog oneMonth(int m, int y) {
    if (this.fst.sameMonthAndYear(m, y)) {
      return new ConsLog(this.fst, this.rst.oneMonth(m, y));
    }
    else {
      return this.rst.oneMonth(m, y);
    }
  }
  public double totalDistance(int month, int year) {
    return this.oneMonth(month, year).miles();
  }
  public double longest() {
    /* TEMPLATE:
     * 
     * Fields:
     * this.fst
     * this.rst
     * 
     * Methods:
     * this.miles() -- double
     * this.oneMonth() -- ILog
     * this.totalDistance() -- double
     * this.longest() -- double
     * 
     * Fields of fields:
     * this.fst.d
     * this.fst.distance
     * this.fst.duration
     * this.fst.comment
     * 
     * Methods for fields:
     * this.fst.sameMonthAndYear(int month, int year)
     */
    return Math.max(this.fst.distance, this.rst.longest());
  }
}
class Entry {
  DateRt d;
  double distance; // miles
  int duration; // minutes
  String comment;
  
  Entry(DateRt d, double distance, int duration, String comment) {
    this.d = d;
    this.distance = distance;
    this.duration = duration;
    this.comment = comment;
  }
  //was this entry made in the given month and year?
  boolean sameMonthAndYear(int month, int year) {
    return this.d.sameMonthAndYear(month, year);
  }
}
class DateRt {
  int day;
  int month;
  int year;
  DateRt(int day, int month, int year) {
    this.day = day;
    this.month = month;
    this.year = year;
  }
  boolean sameMonthAndYear(int month, int year) {
    return (this.month == month) && (this.year == year);
  }
}
// Problem 15.8 on page 171
// a river system
interface IRiver {
  // count how many sources to this river
  int sources();
}
// a location on a river
class Location {
  int x;
  int y;
  String name;
  
  Location(int x, int y, String name) {
    this.x = x;
    this.y = y;
    this.name = name;
  }
}
// the source of a river
class Source implements IRiver {
  Location loc;
  
  Source(Location loc) {
    this.loc = loc;
  }
  // counts sources to this source (contributes 1 to the total count)
  public int sources() {
    return 1;
  }
}
// a confluence of two rivers
class Confluence implements IRiver {
  Location loc;
  IRiver left;
  IRiver right;
  
  Confluence(Location loc, IRiver left, IRiver right) {
    this.loc = loc;
    this.left = left;
    this.right = right;
  }
  // counts sources to this confluence (the sources of both tributaries)
  public int sources() {
    /* TEMPLATE
     * 
     * Fields:
     * this.loc   -- Location
     * this.left  -- IRiver
     * this.right -- IRiver
     * 
     * Methods of fields:
     * this.left.sources()  -- IRiver
     * this.right.sources() -- IRiver
     */
    return this.left.sources() + this.right.sources();
  }
}
// the end of a river
class Mouth implements IRiver {
  Location loc;
  IRiver river;
  
  Mouth(Location loc, IRiver river) {
    this.loc = loc;
    this.river = river;
  }
  // counts sources of this mouth (the sources of its river)
  public int sources() {
    /* TEMPLATE
     * 
     * Fields:
     * this.loc   -- Location
     * this.river  -- IRiver
     * 
     * Methods of fields:
     * this.river.sources() -- IRiver
     */
    return this.river.sources();
  }
}

class ExamplesProblems {
  // Problem 10.6 on page 102
  Image image1 = new Image(80, 60, "Camera1");
  Image image2 = new Image(512, 256, "Camera2");
  Image image3 = new Image(1000, 1500, "Camera3");
  boolean testSizeString(Tester t) {
    return t.checkExpect(this.image1.sizeString(), "small")
        && t.checkExpect(this.image2.sizeString(), "medium")
        && t.checkExpect(this.image3.sizeString(), "large");
  }
  // Problem 11.2 on page 113
  // Dates
  Date jan1 = new Date(1, 1, 2022);
  Date jul15 = new Date(15, 7, 2022);
  Date dec25 = new Date(25, 12, 2022);
  Date mar3 = new Date(3, 3, 2022);

  // Temperature ranges (high, low)
  TemperatureRange mildToday = new TemperatureRange(70, 55);
  TemperatureRange mildNormal = new TemperatureRange(75, 50);
  TemperatureRange mildRecord = new TemperatureRange(95, 30);

  TemperatureRange hotToday = new TemperatureRange(101, 80);
  TemperatureRange hotNormal = new TemperatureRange(88, 70);
  TemperatureRange hotRecord = new TemperatureRange(100, 62);

  TemperatureRange coldToday = new TemperatureRange(35, 20);
  TemperatureRange coldNormal = new TemperatureRange(45, 30);
  TemperatureRange coldRecord = new TemperatureRange(70, 5);

  TemperatureRange lowToday = new TemperatureRange(50, 2);
  TemperatureRange lowNormal = new TemperatureRange(60, 40);
  TemperatureRange lowRecord = new TemperatureRange(85, 5);

  // Weather records
  WeatherRecord mildDay = new WeatherRecord(this.mar3, this.mildToday,
      this.mildNormal, this.mildRecord, 0);
  WeatherRecord hotDay = new WeatherRecord(this.jul15, this.hotToday,
      this.hotNormal, this.hotRecord, 0);
  WeatherRecord coldRainyDay = new WeatherRecord(this.dec25, this.coldToday,
      this.coldNormal, this.coldRecord, 3);
  WeatherRecord recordLowDay = new WeatherRecord(this.jan1, this.lowToday,
      this.lowNormal, this.lowRecord, 1);

  boolean testWithinRange(Tester t) {
    return t.checkExpect(this.mildDay.withinRange(), true)
        && t.checkExpect(this.hotDay.withinRange(), false)
        && t.checkExpect(this.coldRainyDay.withinRange(), false)
        && t.checkExpect(this.recordLowDay.withinRange(), false);
  }
  boolean testRainyDay(Tester t) {
    return t.checkExpect(this.coldRainyDay.rainyDay(2), true)
        && t.checkExpect(this.coldRainyDay.rainyDay(3), false) // equal, not greater
        && t.checkExpect(this.coldRainyDay.rainyDay(5), false)
        && t.checkExpect(this.mildDay.rainyDay(0), false);
  }
  boolean testRecordDay(Tester t) {
    return t.checkExpect(this.hotDay.recordDay(), true)        // new record high
        && t.checkExpect(this.recordLowDay.recordDay(), true)  // new record low
        && t.checkExpect(this.mildDay.recordDay(), false)
        && t.checkExpect(this.coldRainyDay.recordDay(), false);
  }
  // Problem 12.1 on page 125
  CartPt p00 = new CartPt(0, 0);
  CartPt p34 = new CartPt(3, 4);
  CartPt p68 = new CartPt(6, 8);
  CartPt p1010 = new CartPt(10, 10);

  IShape d1 = new Dot(this.p34);
  IShape d2 = new Dot(this.p00);
  IShape c1 = new Circle(this.p68, 3);
  IShape c2 = new Circle(this.p1010, 2);
  IShape s1 = new Square(this.p34, 10);
  IShape s2 = new Square(this.p00, 4);

  // CartPt
  boolean testCartPt(Tester t) {
    return t.checkInexact(this.p34.distTo0(), 5.0, 0.001)
        && t.checkExpect(this.p34.same(new CartPt(3, 4)), true)
        && t.checkExpect(this.p34.same(this.p00), false)
        && t.checkInexact(this.p00.distanceTo(this.p34), 5.0, 0.001)
        && t.checkExpect(this.p34.translate(1), new CartPt(2, 3));
  }

  boolean testArea(Tester t) {
    return t.checkInexact(this.d1.area(), 0.0, 0.001)
        && t.checkInexact(this.c1.area(), 28.274, 0.001)   // 9 * pi
        && t.checkInexact(this.c2.area(), 12.566, 0.001)   // 4 * pi
        && t.checkInexact(this.s1.area(), 100.0, 0.001)
        && t.checkInexact(this.s2.area(), 16.0, 0.001);
  }

  boolean testDistTo0(Tester t) {
    return t.checkInexact(this.d1.distTo0(), 5.0, 0.001)
        && t.checkInexact(this.d2.distTo0(), 0.0, 0.001)
        && t.checkInexact(this.c1.distTo0(), 7.0, 0.001)      // 10 - 3
        && t.checkInexact(this.c2.distTo0(), 12.142, 0.001)   // 14.142 - 2
        && t.checkInexact(this.s1.distTo0(), 5.0, 0.001);
  }

  boolean testIn(Tester t) {
    return
        // Dot
        t.checkExpect(this.d1.in(new CartPt(3, 4)), true)
        && t.checkExpect(this.d1.in(this.p00), false)
        // Circle (center (6,8), radius 3)
        && t.checkExpect(this.c1.in(this.p68), true)
        && t.checkExpect(this.c1.in(new CartPt(8, 8)), true)     // distance 2
        && t.checkExpect(this.c1.in(new CartPt(9, 8)), true)     // on the edge
        && t.checkExpect(this.c1.in(new CartPt(10, 8)), false)   // outside
        // Square (corner (3,4), size 10)
        && t.checkExpect(this.s1.in(new CartPt(5, 6)), true)
        && t.checkExpect(this.s1.in(new CartPt(13, 14)), true)   // far corner
        && t.checkExpect(this.s1.in(new CartPt(14, 6)), false)
        && t.checkExpect(this.s1.in(new CartPt(2, 6)), false);
  }

  boolean testBb(Tester t) {
    return t.checkExpect(this.d1.bb(), new Square(this.p34, 0))
        && t.checkExpect(this.c1.bb(), new Square(new CartPt(3, 5), 6))
        && t.checkExpect(this.c2.bb(), new Square(new CartPt(8, 8), 4))
        && t.checkExpect(this.s1.bb(), this.s1);   // a square is its own box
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
  // Problem 15.2 on page 149
  // Problem 15.3 on page 149
  DateRt dt1 = new DateRt(5, 5, 2003);
  DateRt dt2 = new DateRt(6, 6, 2003);
  DateRt dt3 = new DateRt(23, 6, 2003);
  Entry e1 = new Entry(dt1, 5.0, 25, "Good");
  Entry e2 = new Entry(dt2, 3.0, 24, "Tired");
  Entry e3 = new Entry(dt3, 26.0, 156, "Great");
  ILog l1 = new MTLog();
  ILog l2 = new ConsLog(e1,l1);
  ILog l3 = new ConsLog(e2,l2);
  ILog l4 = new ConsLog(e3,l3);
  
  boolean testMiles(Tester t) {
    return t.checkInexact(l1.miles(), 0.0, 0.1)
        && t.checkInexact(l2.miles(), 5.0, .1)
        && t.checkInexact(l3.miles(), 8.0, .1)
        && t.checkInexact(l4.miles(), 34.0, .1);
  }
  boolean testOneMonth(Tester t) {
    return t.checkExpect(l1.oneMonth(6, 2003), l1)
        && t.checkExpect(l2.oneMonth(6, 2003), new MTLog())
        && t.checkExpect(l3.oneMonth(6, 2003), new ConsLog(e2, new MTLog()))
        && t.checkExpect(l4.oneMonth(6, 2003), new ConsLog(e3, new ConsLog(e2, new MTLog())));
  }
  boolean testTotalDistance(Tester t) {
    return t.checkExpect(l1.totalDistance(6, 2003), 0.0)
        && t.checkExpect(l2.totalDistance(6, 2003), 0.0)
        && t.checkExpect(l3.totalDistance(6, 2003), 3.0)
        && t.checkExpect(l4.totalDistance(6, 2003), 29.0);
  }
  boolean testLongest(Tester t) {
    return t.checkExpect(l1.longest(), 0.0)
        && t.checkExpect(l2.longest(), 5.0)
        && t.checkExpect(l3.longest(), 5.0)
        && t.checkExpect(l4.longest(), 26.0);
  }
  // Problem 15.8 on page 171
  Location lm = new Location(7, 5, "m");
  Location la = new Location(5, 5, "a");
  Location lb = new Location(3, 3, "b");
  Location ls = new Location(1, 1, "s");
  Location lt = new Location(1, 5, "t");
  Location lu = new Location(3, 7, "u");
  
  IRiver s = new Source(ls);
  IRiver t = new Source(lt);
  IRiver u = new Source(lu);
  IRiver b = new Confluence(lb,s,t);
  IRiver a = new Confluence(la,b,u);
  Mouth mth = new Mouth(lm,a);
  
  boolean testSource(Tester t) {
    return t.checkExpect(s.sources(), 1)
        && t.checkExpect(a.sources(), 3)
        && t.checkExpect(b.sources(), 2)
        && t.checkExpect(mth.sources(), 3);
  }
}