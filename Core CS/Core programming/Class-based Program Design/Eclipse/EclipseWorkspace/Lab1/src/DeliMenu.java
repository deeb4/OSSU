import tester.*;
/*
 * +-------------------+
 * | DeliMenu          |
 * +-------------------+
 * | Soup soup         |----> Soups
 * | Salad salad       |--+   name
 * | Sandwich sandwich |  |   price
 * +-------------------+  |
                   v      v
             Sandwiches  Salads
 *               name    name
 *               price   price
 *
 *
 *
 */

// to represent a menu
interface IMenu {
}

// to represent a soup
class Soup implements IMenu{
  String name;
  boolean vegeterian;
  int price;
  
  Soup(String name, boolean vegeterian, int price){
    this.name = name;
    this.vegeterian = vegeterian;
    this.price = price;
  }
}

// to represent salad
class Salad implements IMenu{
  String name;
  boolean vegeterian;
  int price;
  
  Salad(String name, boolean vegeterian, int price){
    this.name = name;
    this.vegeterian = vegeterian;
    this.price = price;
  }
}

// to represent a sandwich
class Sandwich implements IMenu{
  String name;
  String bread;
  String fill1;
  String fill2;
  int price;
  
  Sandwich(String name, String bread, String fill1, String fill2, int price){
    this.name = name;
    this.bread = bread;
    this.fill1 = fill1;
    this.fill2 = fill2;
    this.price = price;
  }
}

class ExamplesIMenu{
  ExamplesIMenu() {}
  
  IMenu soup1 = new Soup("Soup1", true, 40);
  IMenu soup2 = new Soup("Soup2", false, 60);
  
  IMenu salad1 = new Salad("Salad1", true, 50);
  IMenu salad2 = new Salad("Salad2", false, 80);
  
  IMenu sandwich1 = new Sandwich("Sandwich1", "Bread1", "peanut", "mustard", 250);
  IMenu sandwich2 = new Sandwich("Sandwich2", "Bread2", "mayo", "lettuce", 200);
}




















