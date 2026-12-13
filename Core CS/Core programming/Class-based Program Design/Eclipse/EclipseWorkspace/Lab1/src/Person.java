import tester.*;

/*


+----------------+
| Person         |
+----------------+
| String name    |
| int age        |
| String gender  |
| Address address|-------+
+----------------+       |
                         |
                         v
                  +--------------+
                  | Address      |
                  |--------------|
                  | String city  |
                  | String state |
                  +--------------+


*/


class Address{
  String city;
  String state;
  
  Address(String city, String state){
    this.city = city;
    this.state = state;
  }
}


class Person{
  String name;
  int age;
  String gender;
  Address address;
  
  Person(String name, int age, String gender, Address address){
    this.name = name;
    this.age = age;
    this.gender = gender;
    this.address = address;
  }
}

class ExamplesPerson{
  ExamplesPerson(){}
  
  Address boston = new Address("Boston", "MA");
  Address warwick = new Address("Warwick", "RI");
  Address nusha = new Address("Nusha", "NH");
  
  Person tim = new Person("Tim", 23, "Male", this.boston);
  Person kate = new Person("Kate", 22, "Female", this.warwick);
  Person rebecca = new Person("Rebecca", 31, "Non-binary", this.nusha);
  Person ramy = new Person("Ramy", 27,"Male", this.boston);
  Person sami = new Person("Sami", 34, "Male", this.warwick);
}