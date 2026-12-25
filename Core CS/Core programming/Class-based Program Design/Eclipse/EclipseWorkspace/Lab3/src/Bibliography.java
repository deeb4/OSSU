// Uncompleted
import tester.Tester;

interface IDocument {
  IDocument booksOnly();
  String getAuthorLastName();
  String getAuthorFirstName();
  String getTitle();
}
class Book implements IDocument {
  Author author;
  String title;
  String publisher;
  ILoDocument bibliography;
  Book(Author author, String title, String publisher, ILoDocument bibliography) {
    this.author = author;
    this.title = title;
    this.publisher = publisher;
    this.bibliography = bibliography;
  }
  public IDocument booksOnly() {
    return this;
  }
  public String getAuthorLastName() {
    return author.lastName;
  }
  public String getAuthorFirstName() {
    return author.firstName;
  }
  public String getTitle() {
    return this.title;
  }
}
class Wikipedia implements IDocument {
  Author author;
  String title;
  String url;
  ILoDocument bibliography;
  Wikipedia(Author author, String title, String url, ILoDocument bibliography) {
    this.author = author;
    this.title = title;
    this.url = url;
    this.bibliography = bibliography;
  }
  public IDocument booksOnly() {
    return null;
  }
  public String getAuthorLastName() {
    return author.lastName;
  }
  public String getAuthorFirstName() {
    return author.firstName;
  }
  public String getTitle() {
    return this.title;
  }
}
class Author {
  String firstName;
  String lastName;
  Author(String firstName, String lastName) {
    this.firstName = firstName;
    this.lastName = lastName;
  }
}
interface ILoDocument {
  ILoDocument booksOnly();
  String formated();
}
class MtLoDocument implements ILoDocument {
  MtLoDocument() {}
  public ILoDocument booksOnly() {
    return this;
  }
  public String formated() {
    return "";
  }
}
class ConsLoDocument implements ILoDocument {
  IDocument first;
  ILoDocument rest;
  ConsLoDocument(IDocument first, ILoDocument rest) {
    this.first = first;
    this.rest = rest;
  }
  public ILoDocument booksOnly() {
    return new ConsLoDocument(first.booksOnly(), rest.booksOnly());
  }
  public String formated() {
    return first.getAuthorLastName() + ", " + first.getAuthorFirstName() + ".\"" + first.getTitle() + "\".";
  }
}

class ExamplesBibliography {
  // SI generated instances
  // authors
  Author felleisen = new Author("Matthias", "Felleisen");
  Author abelson = new Author("Harold", "Abelson");
  Author bloch = new Author("Joshua", "Bloch");
  Author doe = new Author("Jane", "Doe");
  Author smith = new Author("John", "Smith");

  // the empty bibliography
  ILoDocument mt = new MtLoDocument();

  // books with no sources
  IDocument htdp = new Book(this.felleisen, "How to Design Programs",
      "MIT Press", this.mt);
  IDocument sicp = new Book(this.abelson,
      "Structure and Interpretation of Computer Programs", "MIT Press", this.mt);

  // same author and title as htdp: a duplicate, despite the publisher
  IDocument htdpCopy = new Book(this.felleisen, "How to Design Programs",
      "Another Press", this.mt);

  // a book that cites other books
  IDocument effectiveJava = new Book(this.bloch, "Effective Java",
      "Addison-Wesley",
      new ConsLoDocument(this.sicp, this.mt));

  // a wiki article with no sources
  IDocument stubWiki = new Wikipedia(this.smith, "Stub",
      "https://en.wikipedia.org/wiki/Stub", this.mt);

  // a wiki article that cites books
  IDocument recursionWiki = new Wikipedia(this.doe, "Recursion",
      "https://en.wikipedia.org/wiki/Recursion",
      new ConsLoDocument(this.htdp,
          new ConsLoDocument(this.effectiveJava, this.mt)));

  // a wiki article that cites another wiki article (books two levels down)
  IDocument treeWiki = new Wikipedia(this.smith, "Tree",
      "https://en.wikipedia.org/wiki/Tree",
      new ConsLoDocument(this.recursionWiki, this.mt));

  // lists of documents
  ILoDocument onlyBooks = new ConsLoDocument(this.htdp,
      new ConsLoDocument(this.sicp, this.mt));
  ILoDocument onlyStub = new ConsLoDocument(this.stubWiki, this.mt);
  ILoDocument nested = new ConsLoDocument(this.treeWiki, this.mt);
  ILoDocument withDuplicates = new ConsLoDocument(this.htdp,
      new ConsLoDocument(this.htdpCopy,
          new ConsLoDocument(this.recursionWiki, this.mt)));
  
  boolean testBooksOnly(Tester t) {
    return true;
  }
  boolean testFormated(Tester t) {
    return true;
  }
}