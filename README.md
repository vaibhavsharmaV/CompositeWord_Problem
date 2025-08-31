Thats the approach i took:-
First, I read all the words into a list and stored them in a HashSet for fast lookup.
Then, I sorted the words in descending order of length, so that I could quickly check 
the longest words first.
For each word, I temporarily remove it from the dictionary and check if it can be formed
from other words using recursion and memoization.
Once I find the longest and second longest compound words, I stop.


Design :-
HashSet for fast word lookup.
Sorting words by length to get longest words early.
I use a HashMap to remember past results, so i don’t repeat checks on word endings (suffixes).
The recursive function canForm splits a word into smaller parts (prefixes and suffixes) to see,
if it can be built from other words.


Steps to Run:-
javac WordComposition.java (Converts .java into bytecode(.class))
then, java WordComposition Input_01.txt
              or
java WordComposition Input_02.txt