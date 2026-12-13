import tester.*;
/**
 * HtDC Lectures
 * Lecture 3: Data Definitions: Unions
 * 
 * Copyright 2013 Viera K. Proulx
 * This program is distributed under the terms of the 
 * GNU Lesser General Public License (LGPL)
 * 
 * @since 29 August 2013
 */

// to represent an ancestor tree
interface IAT { }

// to represent an unknown member of an ancestor tree
class Unknown implements IAT{
  Unknown() { }
}

// to represent a person with the person's ancestor tree
class PersonAT implements IAT{
  String name;
  IAT mom;
  IAT dad;

  PersonAT(String name, IAT mom, IAT dad){
    this.name = name;
    this.mom = mom;this.dad = dad;
  }
}

// examples and tests for the class hierarchy that represents 
// ancestor trees
class ExamplesAncestors{
  ExamplesAncestors(){}

  IAT unknown = new Unknown();
  IAT mary = new PersonAT("Mary", this.unknown, this.unknown);
  IAT robert = new PersonAT("Robert", this.unknown, this.unknown);
  IAT john = new PersonAT("John", this.unknown, this.unknown);

  IAT jane = new PersonAT("Jane", this.mary, this.robert);

  IAT dan = new PersonAT("Dan", this.jane, this.john);
}