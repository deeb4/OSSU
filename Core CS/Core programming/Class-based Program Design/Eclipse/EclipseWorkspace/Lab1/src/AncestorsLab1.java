import tester.*;
/*                     +-------------+
                       |     IAT     |
                       +-------------+
                            \   /
                             \ /
                      ----------------
                      |              |
                      v              v
               +--------------+ +---------+
               | PersonATLab1 | | Unknown |
               |--------------| +---------+
               | String name  |
               | int age      |
               | Person mom   |
               | Person dad   |
               +--------------+               
                       
*/

interface IATLab1 { }

class UnknownLab1 implements IATLab1 {
  UnknownLab1() { }
}

class PersonLab1 implements IATLab1{
  String name;
  int age;
  IATLab1 mom;
  IATLab1 dad;
  
  PersonLab1(String name, int age, IATLab1 mom, IATLab1 dad){
    this.name = name;
    this.age = age;
    this.mom = mom;
    this.dad = dad;
  }
}

class ExamplesAncestorsLab1{
  ExamplesAncestorsLab1() {}
  
  IATLab1 unknown = new UnknownLab1();
  
  IATLab1 jamal = new PersonLab1("Jamal", 30, this.unknown, this.unknown);
  IATLab1 alaa = new PersonLab1("Alaa", 40, this.unknown, this.unknown);
}