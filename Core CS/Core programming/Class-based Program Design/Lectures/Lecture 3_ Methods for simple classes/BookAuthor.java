import tester.*;

/*
  +----------------+
  | BookA          | 
  +----------------+
  | String title   |
  | AuthorA author |--+
  | int price      |  |
  +--------------- +  |
                      v
               +-------------+
               | AuthorA     |
               +-------------+
               | String name |
               | int yob     |
               +-------------+
 */


// to represent a book in a bookstore
class BookA {
    String title;
    AuthorA author;
    int price;
    
    // the constructor
    BookA(String title, AuthorA author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    
    /* TEMPLATE:
       Fields:
       ... this.title ...         -- String
       ... this.author ...        -- AuthorA
       ... this.price ...         -- int
       
       Methods:
       ... this.salePrice(int) ...   -- int
       ... this.sameAuthor(BookA) ... -- boolean
       
       Methods for fields:
       ... this.author.sameAuthor(AuthorA) ...    -- boolean
     */
    
    
    // Compute the sale price of this BookA given using 
    // the given discount rate (as a percentage)
    int salePrice(int discount) {
        return this.price - (this.price * discount) / 100;
    }
    //is this book written by the same author as the given book?
    boolean sameAuthor(BookA that) {
        return this.author.sameAuthor(that.author);
    }
}

//to represent a author of a book in a bookstore
class AuthorA {
    String name;
    int yob;
    
    // the constructor
    AuthorA(String name, int yob) {
        this.name = name;
        this.yob = yob;
    }
    
    /* TEMPLATE
     Fields:
     ... this.name ...    -- String
     ... this.yob ...     -- int
     
     Methods:
     ... this.sameAuthor(AuthorA) ... -- boolean
     */
    
    // is this the same author as the given one?
    boolean sameAuthor(AuthorA that) {
        return this.name.equals(that.name)
            && this.yob == that.yob;
    }
}

// examples and tests for the classes that represent
// books and authors
class ExamplesBookAs {
    ExamplesBookAs() {}
    
    // examples of authors
    AuthorA pat = new AuthorA("Pat Conroy", 1948);
    AuthorA dan = new AuthorA("Dan Brown", 1962);
    
    // examples of books
    BookA beaches = new BookA("Beaches", this.pat, 20);
    BookA prince = new BookA("Prince of Tides", this.pat, 15);
    BookA code = new BookA("Da Vinci Code", this.dan, 20);
    
    // test the method sameAuthor in the class BookA
    boolean testSameBookAuthor(Tester t) {
        return t.checkExpect(this.beaches.sameAuthor(this.prince), true)
            && t.checkExpect(this.beaches.sameAuthor(this.code), false);
    }
    
    // test the method sameAuthor in the class Author
    boolean testSameAuthor(Tester t) {
        return t.checkExpect(this.pat.sameAuthor(new AuthorA("Pat Conroy", 1948)), true)
            && t.checkExpect(this.pat.sameAuthor(this.dan), false);
    }
}
