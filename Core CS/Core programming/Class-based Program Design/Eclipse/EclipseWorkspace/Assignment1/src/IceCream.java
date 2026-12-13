interface IceCream1{}

class EmptyServing implements IceCream1{
  boolean cone;
  
  EmptyServing(boolean cone){
    this.cone = cone;
  }
}

class Scooped implements IceCream1{
  IceCream1 more;
  String flavor;
  
  Scooped(IceCream1 more, String flavor){
    this.more = more;
    this.flavor = flavor;
  }
}

class ExamplesIceCream{
  ExamplesIceCream(){}
  
  IceCream1 cup = new Scooped(
      new Scooped(
          new Scooped(
              new Scooped(
                  new EmptyServing(
                      false),
                  "caramel swirl"),
              "black raspberry"),
          "coffee"),
      "mint chip");
  
  IceCream1 cone = new Scooped(
      new Scooped(
          new Scooped(
              new EmptyServing(
                  true),
              "strawberry"),
          "vanilla"),
      "chocolate");
}