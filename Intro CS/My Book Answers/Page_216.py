class Politician(Person):
    """ A politician is a person who can belong to a
    political party"""
    def __init__(self, name, party = None):
        """name and party are strings"""
        self.name = name
        self.party = party
    def get_party(self):
        """returns the party to which self belongs"""
        return self.party
    def might_agree(self, other):
        """returns True if self and other belong to the same
        part
        or at least one of then does not belong to a
        party"""
        if self.party == other.party or None in (self.party, other.party):
            return True
        return False
