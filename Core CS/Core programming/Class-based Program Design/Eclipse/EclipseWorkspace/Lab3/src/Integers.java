import tester.Tester;

/*
 * Suppose you are given a list of integers. Your task is to determine if this list contains:

    A number that is even

    A number that is positive and odd

    A number between 5 and 10, inclusive
    
    the list (list 6 5) satisfies all three requirements, while the list (list 4 3) does not.
 */

interface ILoInteger {
  boolean containsEvenAndPositiveAndBetween5and10();
  boolean containsEven();
  boolean containsPositive();
  boolean containsBetween5and10();
}

class MtLoInteger implements ILoInteger {
  MtLoInteger() {}
  public boolean containsEvenAndPositiveAndBetween5and10() {
    return false;
  }
  public boolean containsEven() {
    return false;
  }
  public boolean containsPositive() {
    return false;
  }
  public boolean containsBetween5and10() {
    return false;
  }
}
class ConsLoInteger implements ILoInteger {
  int first;
  ILoInteger rest;
  ConsLoInteger(int first, ILoInteger rest) {
    this.first = first;
    this.rest = rest;
  }
  public boolean containsEvenAndPositiveAndBetween5and10() {
    return containsEven()
        && containsPositive()
        && containsBetween5and10();
  }
  public boolean containsEven() {
    if (this.first % 2 != 0)
      return this.rest.containsEven();
    return true;
  }
  public boolean containsPositive() {
    if (this.first < 0)
      return this.rest.containsPositive();
    return true;
  }
  public boolean containsBetween5and10() {
    if (this.first < 5 || this.first > 10)
      return this.rest.containsBetween5and10();
    return true;
  }
}

class ExamplesIntegers {
  ILoInteger mt = new MtLoInteger();
  ILoInteger i1 = new ConsLoInteger(6, new ConsLoInteger(7, mt));
  ILoInteger i2 = new ConsLoInteger(5, new ConsLoInteger(10, mt));
  ILoInteger i3 = new ConsLoInteger(5, new ConsLoInteger(7, mt));
  ILoInteger i4 = new ConsLoInteger(4, new ConsLoInteger(10, mt));
  ILoInteger i5 = new ConsLoInteger(5, new ConsLoInteger(11, mt));
  ILoInteger i6 = new ConsLoInteger(-4, new ConsLoInteger(11, mt));
  ILoInteger i7 = new ConsLoInteger(-3, new ConsLoInteger(-10, mt));
  boolean testcontainsEvenAndPositiveAndBetween5and10(Tester t) {
    return t.checkExpect(mt.containsEvenAndPositiveAndBetween5and10(), false)
        && t.checkExpect(i1.containsEvenAndPositiveAndBetween5and10(), true)
        && t.checkExpect(i2.containsEvenAndPositiveAndBetween5and10(), true)
        && t.checkExpect(i3.containsEvenAndPositiveAndBetween5and10(), false)
        && t.checkExpect(i4.containsEvenAndPositiveAndBetween5and10(), true)
        && t.checkExpect(i5.containsEvenAndPositiveAndBetween5and10(), false)
        && t.checkExpect(i6.containsEvenAndPositiveAndBetween5and10(), false)
        && t.checkExpect(i7.containsEvenAndPositiveAndBetween5and10(), false);
  }
  boolean testContainsEven(Tester t) {
    return t.checkExpect(mt.containsEven(), false)
        && t.checkExpect(i1.containsEven(), true)
        && t.checkExpect(i2.containsEven(), true)
        && t.checkExpect(i3.containsEven(), false)
        && t.checkExpect(i4.containsEven(), true)
        && t.checkExpect(i5.containsEven(), false)
        && t.checkExpect(i6.containsEven(), true)
        && t.checkExpect(i7.containsEven(), true);
  }
  boolean testContainsPositive(Tester t) {
    return t.checkExpect(mt.containsPositive(), false)
        && t.checkExpect(i1.containsPositive(), true)
        && t.checkExpect(i2.containsPositive(), true)
        && t.checkExpect(i3.containsPositive(), true)
        && t.checkExpect(i4.containsPositive(), true)
        && t.checkExpect(i5.containsPositive(), true)
        && t.checkExpect(i6.containsPositive(), true)
        && t.checkExpect(i7.containsPositive(), false);
  }
  boolean testContainsBetween5and10(Tester t) {
    return t.checkExpect(mt.containsBetween5and10(), false)
        && t.checkExpect(i1.containsBetween5and10(), true)
        && t.checkExpect(i2.containsBetween5and10(), true)
        && t.checkExpect(i3.containsBetween5and10(), true)
        && t.checkExpect(i4.containsBetween5and10(), true)
        && t.checkExpect(i5.containsBetween5and10(), true)
        && t.checkExpect(i6.containsBetween5and10(), false)
        && t.checkExpect(i7.containsBetween5and10(), false);
  }
}