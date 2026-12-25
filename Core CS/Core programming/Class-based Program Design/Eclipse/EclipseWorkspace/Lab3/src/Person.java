import tester.Tester;

// to represent an ancestor tree
interface IAT {
  int count();
  int helperCount();
  int countFemaleAnc();
  int countFemaleAncHelper();
  int femaleAncOver40();
  int femaleAncOver40Helper();
  int numTotalGens();
  int numPartialGens();
  boolean wellFormed();
  boolean wellFormedHelper(int childYob);
  ILoString ancNames();
  IAT youngerIAT(IAT other);
  IAT youngerIATHelper(IAT other, int otherYob);
  IAT youngestParent();
  IAT youngestGrandparent();
  IAT youngestAncAtGen(int gen);
}

interface ILoString {
  ILoString append(ILoString other);
}

class ConsLoString implements ILoString {
  String first;
  ILoString rest;
  
  ConsLoString(String first, ILoString rest) {
    this.first = first;
    this.rest = rest;
  }
  public ILoString append(ILoString other) {
    return new ConsLoString(this.first, this.rest.append(other));
  }
}

class MtLoString implements ILoString {
  MtLoString() { }
  public ILoString append(ILoString other) {
    return other;
  }
}

// to represent an unknown member of an ancestor tree
class Unknown implements IAT{
  Unknown() { }
  
  public int count() {
    return 0;
  }
  public int helperCount() {
    return 0;
  }
  public int countFemaleAnc() {
    return 0;
  }
  public int countFemaleAncHelper() {
    return 0;
  }
  public int femaleAncOver40() {
    return 0;
  }
  public int femaleAncOver40Helper() {
    return 0;
  }
  public int numTotalGens() {
    return 0;
  }
  public int numPartialGens() {
    return 0;
  }
  public boolean wellFormed() {
    return true;
  }
  public boolean wellFormedHelper(int childYob) {
    return true;
  }
  public ILoString ancNames() {
    return new MtLoString();
  }
  public String getName() {
    return "Unknown";
  }
  public IAT youngerIAT(IAT other) {
    return other;
  }
  public IAT youngerIATHelper(IAT other, int otherYob) {
    return other;
  }
  public IAT youngestParent() {
    return this;
  }
  public IAT youngestGrandparent() {
    return this;
  }
  public IAT youngestAncAtGen(int gen) {
    return this;
  }
}

// to represent a person with the person's ancestor tree
class Person implements IAT{
  String name;
  int yob;
  boolean isMale;
  IAT mom;
  IAT dad;

  Person(String name, int yob, boolean isMale, IAT mom, IAT dad){
    this.name = name;
    this.yob = yob;
    this.isMale = isMale;
    this.mom = mom;
    this.dad = dad;
  }
  
  public int count() {
    /* Template:
     * Fields:
     * this.name -- String
     * this.yob -- int
     * this.isMale -- boolean
     * this.mom -- IAT
     * this.dad -- IAT
     * Methods:
     * this.count() -- int
     * this.count() -- int
     * Methods of fields:
     * this.mom.count() -- int
     * this.dad.count() -- int
     */
    return this.mom.helperCount() + this.dad.helperCount();
  }
  public int helperCount() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.helperCount() -- int
     * Methods of fields:
     * as before
     * this.dad.helperCount() -- int
     * this.dad.helperCount() -- int
     */
    return 1 + this.mom.helperCount() + this.dad.helperCount();
  }
  public int countFemaleAnc() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.countFemaleAnc() -- int
     * Methods of fields:
     * as before
     * this.dad.countFemaleAnc() -- int
     * this.dad.countFemaleAnc() -- int
     */
    return this.mom.countFemaleAncHelper() + this.dad.countFemaleAncHelper();
  }
  public int countFemaleAncHelper() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.countFemaleAncHelper() -- int
     * Methods of fields:
     * as before
     * this.dad.countFemaleAncHelper() -- int
     * this.dad.countFemaleAncHelper() -- int
     */
    if (!this.isMale)
      return 1 + this.mom.countFemaleAncHelper() + this.dad.countFemaleAncHelper();
    return this.mom.countFemaleAncHelper() + this.dad.countFemaleAncHelper();
  }
  public int femaleAncOver40() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.femaleAncOver40() -- int
     * Methods of fields:
     * as before
     * this.dad.femaleAncOver40() -- int
     * this.dad.femaleAncOver40() -- int
     */
    return this.mom.femaleAncOver40Helper() + this.dad.femaleAncOver40Helper();
  }
  public int femaleAncOver40Helper() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.countFemaleAnc() -- int
     * Methods of fields:
     * as before
     * this.dad.countFemaleAnc() -- int
     * this.dad.countFemaleAnc() -- int
     */
    if (!this.isMale && 2015 - this.yob > 40)
      return 1 + this.mom.femaleAncOver40Helper() + this.dad.femaleAncOver40Helper();
    return this.mom.femaleAncOver40Helper() + this.dad.femaleAncOver40Helper();
  }
  public int numTotalGens() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.numTotalGens() -- int
     * Methods of fields:
     * as before
     * this.dad.numTotalGens() -- int
     * this.dad.numTotalGens() -- int
     */
    return 1 + Math.min(this.mom.numTotalGens(), this.dad.numTotalGens());
  }
  public int numPartialGens() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.numPartialGens() -- int
     * Methods of fields:
     * as before
     * this.dad.numPartialGens() -- int
     * this.dad.numPartialGens() -- int
     */
    return 1 + Math.max(this.mom.numPartialGens(), this.dad.numPartialGens());
  }
  public boolean wellFormed() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.wellFormed() -- boolean
     * Methods of fields:
     * as before
     * this.dad.wellFormed() -- boolean
     * this.dad.wellFormed() -- boolean
     */
    return this.mom.wellFormedHelper(this.yob)
        && this.dad.wellFormedHelper(this.yob);
  }
  public boolean wellFormedHelper(int childYob) {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.wellFormedHelper() -- boolean
     * Methods of fields:
     * as before
     * this.dad.wellFormedHelper() -- boolean
     * this.dad.wellFormedHelper() -- boolean
     */
    return childYob > this.yob
        && this.mom.wellFormedHelper(this.yob)
        && this.dad.wellFormedHelper(this.yob);
  }
  public ILoString ancNames() {
    /* Template:
     * Fields:
     * as before
     * Methods:
     * as before
     * this.ancNames() -- ILoString
     * Methods of fields:
     * as before
     * this.dad.ancNames() -- ILoString
     * this.dad.ancNames() -- ILoString
     */
    return new ConsLoString(this.name, this.mom.ancNames().append(this.dad.ancNames()));
  }
  public IAT youngerIAT(IAT other) {
    return other.youngerIATHelper(this, this.yob);
  }
  public IAT youngerIATHelper(IAT other, int otherYob) {
    if (this.yob > otherYob)
      return this;
    return other;
  }
  public IAT youngestParent() {
    return this.mom.youngerIAT(this.dad);
  }
  public IAT youngestGrandparent() {
    return this.mom.youngestParent().youngerIAT(this.dad.youngestParent());
  }
  public IAT youngestAncAtGen(int gen) {
    if (gen == 0)
      return this;
    return this.mom.youngestAncAtGen(gen-1).youngerIAT(this.dad.youngestAncAtGen(gen-1));
  }
}

// examples and tests for the class hierarchy that represents 
// ancestor trees
class ExamplesIAT{
  IAT enid = new Person("Enid", 1904, false, new Unknown(), new Unknown());
  IAT edward = new Person("Edward", 1902, true, new Unknown(), new Unknown());
  IAT emma = new Person("Emma", 1906, false, new Unknown(), new Unknown());
  IAT eustace = new Person("Eustace", 1907, true, new Unknown(), new Unknown());

  IAT david = new Person("David", 1925, true, new Unknown(), edward);
  IAT daisy = new Person("Daisy", 1927, false, new Unknown(), new Unknown());
  IAT dana = new Person("Dana", 1933, false, new Unknown(), new Unknown());
  IAT darcy = new Person("Darcy", 1930, false, emma, eustace);
  IAT darren = new Person("Darren", 1935, true, enid, new Unknown());
  IAT dixon = new Person("Dixon", 1936, true, new Unknown(), new Unknown());

  IAT clyde = new Person("Clyde", 1955, true, daisy, david);
  IAT candace = new Person("Candace", 1960, false, dana, darren);
  IAT cameron = new Person("Cameron", 1959, true, new Unknown(), dixon);
  IAT claire = new Person("Claire", 1956, false, darcy, new Unknown());

  IAT bill = new Person("Bill", 1980, true, candace, clyde);
  IAT bree = new Person("Bree", 1981, false, claire, cameron);

  IAT andrew = new Person("Andrew", 2001, true, bree, bill);
  
  boolean testCount(Tester t) {
    return t.checkExpect(andrew.count(), 16)
        && t.checkExpect(david.count(), 1)
        && t.checkExpect(enid.count(), 0)
        && t.checkExpect(new Unknown().count(), 0);
  }
  boolean testCountFemaleAnc(Tester t) {
    return t.checkExpect(andrew.countFemaleAnc(), 8);
  }
  boolean testFemaleAncOver40(Tester t) {
    return t.checkExpect(andrew.femaleAncOver40(), 7);
  }
  boolean testNumGens(Tester t) {
    return t.checkExpect(andrew.numTotalGens(), 3)
        && t.checkExpect(andrew.numPartialGens(), 5)
        && t.checkExpect(enid.numTotalGens(), 1)
        && t.checkExpect(enid.numPartialGens(), 1)
        && t.checkExpect(new Unknown().numTotalGens(), 0)
        && t.checkExpect(new Unknown().numPartialGens(), 0);
  }
  boolean testWellFormed(Tester t) {
    return t.checkExpect(andrew.wellFormed(), true)
        && t.checkExpect(bill.wellFormed(), true)
        && t.checkExpect(new Unknown().wellFormed(), true)
        && t.checkExpect(new Person("new person", 2, true, new Unknown(), andrew).wellFormed(), false);
  }
  boolean testAncNames(Tester t) {
    return t.checkExpect(david.ancNames(), new ConsLoString("David",
                                                  new ConsLoString("Edward",
                                                    new MtLoString())))
        && t.checkExpect(candace.ancNames(), new ConsLoString("Candace",
                                                    new ConsLoString("Dana",
                                                      new ConsLoString("Darren",
                                                        new ConsLoString("Enid",
                                                          new MtLoString())))));
  }
  boolean testYoungerIAT(Tester t) {
    return t.checkExpect(bill.youngerIAT(bree), bree)
        && t.checkExpect(clyde.youngerIAT(cameron), cameron);
  }
  boolean testYoungestParent(Tester t) {
    return t.checkExpect(andrew.youngestParent(), bree)
        && t.checkExpect(bree.youngestParent(), cameron);
  }
  boolean testYoungestGrandparent(Tester t) {
    return t.checkExpect(andrew.youngestGrandparent(), candace)
        && t.checkExpect(bree.youngestGrandparent(), dixon);
  }
  boolean testYoungestAncAtGen(Tester t) {
    return t.checkExpect(andrew.youngestAncAtGen(0), andrew)
        && t.checkExpect(andrew.youngestAncAtGen(1), bree)
        && t.checkExpect(andrew.youngestAncAtGen(2), candace)
        && t.checkExpect(andrew.youngestAncAtGen(3), dixon)
        && t.checkExpect(andrew.youngestAncAtGen(4), eustace);
  }
}