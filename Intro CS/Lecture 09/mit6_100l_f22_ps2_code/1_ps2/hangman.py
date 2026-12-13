# Problem Set 2, hangman.py
# Name:
# Collaborators:
# Time spent:

import random
import string

# -----------------------------------
# HELPER CODE
# -----------------------------------

WORDLIST_FILENAME = "words.txt"

def load_words():
    """
    returns: list, a list of valid words. Words are strings of lowercase letters.

    Depending on the size of the word list, this function may
    take a while to finish.
    """
    print("Loading word list from file...")
    # inFile: file
    inFile = open(WORDLIST_FILENAME, 'r')
    # line: string
    line = inFile.readline()
    # wordlist: list of strings
    wordlist = line.split()
    print(" ", len(wordlist), "words loaded.")
    return wordlist

def choose_word(wordlist):
    """
    wordlist (list): list of words (strings)

    returns: a word from wordlist at random
    """
    return random.choice(wordlist)

# -----------------------------------
# END OF HELPER CODE
# -----------------------------------


# Load the list of words to be accessed from anywhere in the program
wordlist = load_words()

def has_player_won(secret_word, letters_guessed):
    """
    secret_word: string, the lowercase word the user is guessing
    letters_guessed: list (of lowercase letters), the letters that have been
        guessed so far

    returns: boolean, True if all the letters of secret_word are in letters_guessed,
        False otherwise
    """
    # FILL IN YOUR CODE HERE AND DELETE "pass"
    for l in secret_word:
        if l not in letters_guessed:
            return False
    return True


def get_word_progress(secret_word, letters_guessed):
    """
    secret_word: string, the lowercase word the user is guessing
    letters_guessed: list (of lowercase letters), the letters that have been
        guessed so far

    returns: string, comprised of letters and asterisks (*) that represents
        which letters in secret_word have not been guessed so far
    """
    # FILL IN YOUR CODE HERE AND DELETE "pass"
    s = ''
    for l in secret_word:
        if l in letters_guessed:
            s += l
        else:
            s += '*'
    return s


def get_available_letters(letters_guessed):
    """
    letters_guessed: list (of lowercase letters), the letters that have been
        guessed so far

    returns: string, comprised of letters that represents which
      letters have not yet been guessed. The letters should be returned in
      alphabetical order
    """
    # FILL IN YOUR CODE HERE AND DELETE "pass"
    remaining_letters = ''
    for l in string.ascii_lowercase:
        if l not in letters_guessed:
            remaining_letters += l
    return remaining_letters



def hangman(secret_word, with_help):
    """
    secret_word: string, the secret word to guess.
    with_help: boolean, this enables help functionality if true.

    Starts up an interactive game of Hangman.

    * At the start of the game, let the user know how many
      letters the secret_word contains and how many guesses they start with.

      len(secret_word)

    * The user should start with 10 guesses.

    tries = 10
    tries -= 1

    * Before each round, you should display to the user how many guesses
      they have left and the letters that the user has not yet guessed.

      show tries, remaining_letters

    * Ask the user to supply one guess per round. Remember to make
      sure that the user puts in a single letter (or help character '!'
      for with_help functionality)

      print("one guess per round), len(input_letter) = 1

    * If the user inputs an incorrect consonant, then the user loses ONE guess,
      while if the user inputs an incorrect vowel (a, e, i, o, u),
      then the user loses TWO guesses.

      if input_letter not in secret_word
        if input_letter in 'a, e, i, o, u':
          tries -= 2
        else:
          tries -= 1
          
    * The user should receive feedback immediately after each guess
      about whether their guess appears in the computer's word.

      if input_letter in secret_word
        show True
      else:
        show False

    * After each guess, you should display to the user the
      partially guessed word so far.

      show letters_guessed

      show get_available_letters()

    -----------------------------------
    with_help functionality
    -----------------------------------
    * If the guess is the symbol !, you should reveal to the user one of the
      letters missing from the word at the cost of 3 guesses. If the user does
      not have 3 guesses remaining, print a warning message. Otherwise, add
      this letter to their guessed word and continue playing normally.

      if input = !:
        letters_guessed += choose_word(list(secret_word)) or secret_word.split()
        while tries >= 0
          tries -= 1
          if tries == 0
          print("Warning message")
        if tries == -1
          out

    Follows the other limitations detailed in the problem write-up.
    """
    # FILL IN YOUR CODE HERE AND DELETE "pass"

    print("Welcome to Hangman!")
    print("I am thinking of a word that is", len(secret_word), "letters long.")

    guesses_remaining = 10
    letters_guessed = []

    while guesses_remaining > 0:

        print("------")

        if guesses_remaining > 1:
            print("You have", guesses_remaining, "guesses left.")
        else:
            print("You have", guesses_remaining, "guess left.")
        available_letters = get_available_letters(letters_guessed)
        print("Available letters:", available_letters)
        input_letter = input("Please guess a letter: ").lower()

        if (len(input_letter) != 1 or not input_letter.isalpha()) and input_letter != '!':
            print("Oops! That is not a valid letter. Please input a letter from the alphabet:", get_word_progress(secret_word, letters_guessed))
            continue

        elif input_letter == '!':
            if with_help:
                if guesses_remaining < 3:
                    print("Oops! Not enough guesses left:", get_word_progress(secret_word, letters_guessed))
                    continue
                for l in secret_word:
                    if l in available_letters:
                        letters_guessed.append(l)
                        guesses_remaining -= 3
                        print("Letter revealed:", l)
                        print(get_word_progress(secret_word, letters_guessed))
                        break
            else:
                print("No helps.")
                continue

        elif input_letter in letters_guessed:
            print("Oops! You've already guessed that letter:", get_word_progress(secret_word, letters_guessed))
            continue

        elif input_letter not in secret_word:
            print("Oops! That letter is not in my word:", get_word_progress(secret_word, letters_guessed))
            if input_letter in 'aeiou':
                guesses_remaining -= 2
            else:
                guesses_remaining -= 1
            letters_guessed.append(input_letter)
            continue

        elif input_letter in secret_word:
            letters_guessed.append(input_letter)
            print("Good guess:", get_word_progress(secret_word, letters_guessed))

        if has_player_won(secret_word, letters_guessed):
            break

    print("------")
    if guesses_remaining == 0:
        print("Sorry, you ran out of guesses. The word was", secret_word)
    else:
        print("Congratulations, you won!")
        print("Your total score for this game is:", (guesses_remaining + 4 * len(set(secret_word))) + 3 * len(secret_word))


# When you've completed your hangman function, scroll down to the bottom
# of the file and uncomment the lines to test

if __name__ == "__main__":
    # To test your game, uncomment the following three lines.

    secret_word = choose_word(wordlist)
    with_help = True
    hangman(secret_word, with_help)

    # After you complete with_help functionality, change with_help to True
    # and try entering "!" as a guess!

    ###############

    # SUBMISSION INSTRUCTIONS
    # -----------------------
    # It doesn't matter if the lines above are commented in or not
    # when you submit your pset. However, please run ps2_student_tester.py
    # one more time before submitting to make sure all the tests pass.
    pass

