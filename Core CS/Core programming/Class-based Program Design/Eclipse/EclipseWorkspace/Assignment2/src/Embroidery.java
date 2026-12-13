import tester.Tester;

class EmbroideryPiece {
  String name;
  IMotif motif;
  
  EmbroideryPiece(String name, IMotif motif) {
    this.name = name;
    this.motif = motif;
  }
  // computes the average difficulty of all of the cross-stitch and chain-stitch motifs in an EmbroideryPiece
  double averageDifficulty() {
    /* TEMPLATE
     * 
     * Fields:
     * this.name -- String
     * this.motif -- IMotif
     * 
     * Methods:
     * this.averageDifficulty() -- double
     * 
     * Methods for fields:
     * this.motif.totalDifficulty() -- double
     * this.motif.countStitches() -- int
     */
    int count = this.motif.countStitches();
    if (count == 0)
      return 0;
    else
      return this.motif.totalDifficulty() / count;
  }
  // produces one String that has in it all names of cross-stitch and chain-stitch motifs in an EmbroideryPiece
  String embroideryInfo() {
    // same template as above plus
    // Methods for fields:
    // this.motif.embroidaryInfo() -- String
    // "Pillow Cover: bird (cross stitch), tree (chain stitch), rose (cross stitch), poppy (chain stitch), daisy (cross stitch)."
    return this.name + ": " + this.motif.getName() + ".";
  }
}
interface IMotif {
  // computes total cross-stitch and chain-stitch motifs difficulty
  double totalDifficulty();
  // computes count of cross-stitch and chain-stitch motifs
  int countStitches();
  // returns motif's name
  String getName();
}
class CrossStitchMotif implements IMotif {
  String description;
  double difficulty; // a number between 0 and 5, with 5 being the most difficult
  
  CrossStitchMotif(String description, double difficulty) {
    this.description = description;
    this.difficulty = difficulty;
  }
  public double totalDifficulty() {
    return this.difficulty;
  }
  public int countStitches() {
    return 1;
  }
  public String getName() {
    return this.description + " (cross stitch)";
  }
}
class ChainStitchMotif implements IMotif {
  String description;
  double difficulty;
  
  ChainStitchMotif(String description, double difficulty) {
    this.description = description;
    this.difficulty = difficulty;
  }
  public double totalDifficulty() {
    return this.difficulty;
  }
  public int countStitches() {
    return 1;
  }
  public String getName() {
    return this.description + " (chain stitch)";
  }
}
class GroupMotif implements IMotif {
  String description;
  ILoMotif motifs;
  
  GroupMotif(String description, ILoMotif motifs) {
    this.description = description;
    this.motifs = motifs;
  }
  public double totalDifficulty() {
    /* TEMPLATE
     * 
     * Fields:
     * this.description -- String
     * this.motifs -- ILoMotif
     * 
     * Methods:
     * this.totalDifficulty() -- double
     * this.countStitches() -- int
     * 
     * Methods of fields:
     * this.motifs.totalDifficulty() -- double
     * this.motifs.countStitches() -- int
     */
    return this.motifs.totalDifficulty();
  }
  public int countStitches() {
    return this.motifs.countStitches();
  }
  public String getName() {
    return this.motifs.getNames();
  }
}
interface ILoMotif {
  double totalDifficulty();
  int countStitches();
  String getNames();
}
class MtLoMotif implements ILoMotif{
  public double totalDifficulty() {
    return 0.0;
  }
  public int countStitches() {
    return 0;
  }
  public String getNames() {
    return "";
  }
}
class ConsLoMotif implements ILoMotif{
  IMotif first;
  ILoMotif rest;
  
  ConsLoMotif(IMotif first, ILoMotif rest) {
    this.first = first;
    this.rest = rest;
  }
  public double totalDifficulty() {
    return this.first.totalDifficulty() + this.rest.totalDifficulty();
  }
  public int countStitches() {
    return this.first.countStitches() + this.rest.countStitches();
  }
  public String getNames() {
    String firstName = this.first.getName();
    String restNames = this.rest.getNames();
    if (restNames.equals(""))
      return firstName;
    else
      return firstName +  ", " + restNames;
  }
}

class ExamplesEmbroidery {
  EmbroideryPiece pillowCover = new EmbroideryPiece("Pillow Cover",
      new GroupMotif("nature",
        new ConsLoMotif(new CrossStitchMotif("bird", 4.5),
          new ConsLoMotif(new ChainStitchMotif("tree", 3.0),
            new ConsLoMotif(
              new GroupMotif("flowers",
                new ConsLoMotif(new CrossStitchMotif("rose", 5.0),
                  new ConsLoMotif(new ChainStitchMotif("poppy", 4.75),
                    new ConsLoMotif(new CrossStitchMotif("daisy", 3.2),
                      new MtLoMotif())))),
              new MtLoMotif())))));
  boolean testAverageDifficulty(Tester t) {
    return t.checkExpect(pillowCover.averageDifficulty(), (4.5+3.0+5.0+4.75+3.2)/5);
  }
  boolean testEmbroideryInfo(Tester t) {
    return t.checkExpect(pillowCover.embroideryInfo(),
        "Pillow Cover: bird (cross stitch), tree (chain stitch), rose (cross stitch), poppy (chain stitch), daisy (cross stitch).");
  }
}