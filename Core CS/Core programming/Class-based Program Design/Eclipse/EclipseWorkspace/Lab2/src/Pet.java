import tester.Tester;

class PersonP {
  String name;
  IPet pet;
  int age;
  
  PersonP(String name, IPet pet, int age) {
    this.name = name;
    this.pet = pet;
    this.age = age;
  }
  
  //is this Person older than the given Person?
  boolean isOlder(PersonP other) {
    /* Template:
     * Fields:
     * this.name
     * this.pet
     * this.age
     * Methods:
     * this.isOlder(PersonP other)
     * Methods of fields:
     * this.pet.getName()
     * Methods of parameters:
     * other.perish()
     */
    return this.age > other.age;
  }
  //does the name of this person's pet match the given name?
  boolean sameNamePet(String name) {
    /* Template:
     * Fields:
     * this.name
     * this.pet
     * this.age
     * Methods:
     * this.isOlder(PersonP other)
     * this.sameNamePet(String name)
     * Methods of fields:
     * this.pet.getName()
     */
    return this.pet.getName() == name;
  }
  // produces a person whose pet has perished.
  PersonP perish() {
    /* Template:
     * Fields:
     * this.name
     * this.pet
     * this.age
     * Methods:
     * this.isOlder(PersonP other)
     * this.sameNamePet(String name)
     * Methods of fields:
     * this.pet.getName()
     */
    return new PersonP(this.name, new NoPet(), this.age);
  }
}

interface IPet {
  String getName();
}

class NoPet implements IPet {
  public String getName() {
    return "No Pet";
  }
}

class Cat implements IPet {
  String name;
  String kind;
  boolean longhaired;
  
  Cat(String name, String kind, boolean longhaired) {
    this.name = name;
    this.kind = kind;
    this.longhaired = longhaired;
  }
  public String getName() {
    return this.name;
  }
}

class Dog implements IPet {
  String name;
  String kind;
  boolean male;
  
  Dog(String name, String kind, boolean male) {
    this.name = name;
    this.kind = kind;
    this.male = male;
  }
  public String getName() {
    return this.name;
  }
}

class ExamplesPets {
  IPet cat1 = new Cat("Cat1", "Kind1", true);
  IPet cat2 = new Cat("Cat2", "Kind2", false);
  IPet dog1 = new Dog("Dog1", "Kind3", true);
  IPet dog2 = new Dog("Dog2", "Kind4", false);
  
  PersonP person1 = new PersonP("Person1", this.cat1, 20);
  PersonP person2 = new PersonP("Person2", this.cat2, 15);
  
  boolean testIsOlder(Tester t) {
    return t.checkExpect(this.person1.isOlder(person2), true)
        && t.checkExpect(this.person2.isOlder(person1),false);
  }
  boolean testSamePetName(Tester t) {
    return t.checkExpect(this.person1.sameNamePet("Cat1"), true)
        && t.checkExpect(this.person1.sameNamePet("Cat2"), false);
  }
  boolean testPerish(Tester t) {
    return t.checkExpect(this.person1.perish(),
                         new PersonP(person1.name, new NoPet(), person1.age))
        && t.checkExpect(this.person2.perish(),
            new PersonP(person2.name, new NoPet(), person2.age));
  }
}