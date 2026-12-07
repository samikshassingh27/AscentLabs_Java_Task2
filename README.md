# Text Toolkit – Java

**Internship:** Java Development Internship  
**Organization:** Ascent Labs  
**Task:** Task 2 – Text Toolkit  
**Submitted By:** Samiksha Santosh Singh

## About the Project

Text Toolkit is a menu-driven Java application that performs different text analysis operations on a sentence entered by the user. The application helps users reverse sentences, identify palindrome words, count vowels, find the longest word, count words and characters and calculate word frequency. The program continues running until the user chooses the Exit option.

## Features

1. **Full Text Analysis** – Displays all text analysis results together.
2. **Palindrome Checker** – Identifies palindrome words in the entered sentence.
3. **Vowel Counter** – Counts vowels (A, E, I, O, U).
4. **Sentence Reverser** – Reverses the complete sentence.
5. **Longest Word Finder** – Finds the longest word in the sentence.
6. **Word Counter** – Counts the total number of words.
7. **Character Counter** – Counts characters excluding whitespace.
8. **Word Frequency Counter** – Counts occurrences of a selected word.
9. **New Sentence Input** – Allows users to enter a different sentence.
10. **Exit Option** – Terminates the application.

## Technologies Used

- Java 21
- IntelliJ IDEA
- Scanner Class
- String and StringBuilder
- Loops and Conditional Statements
- Switch Statement
- Methods
- Collections Framework (LinkedHashMap)

## Project Structure
```text
AscentLabs_Java_Task2/
│
├── src/
│   └── Main.java
├── screenshots/
├── README.md
├── REFLECTION.md
├── .gitignore
└── sample-run.txt
```

## How to Run
1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 21 or a compatible JDK is configured.
4. Open `src/Main.java`.
5. Run the `main()` method.
6. Enter a sentence and select an operation from the menu.

Alternatively, run from the terminal:
```bash
javac -d out src/Main.java
java -cp out Main
```

##  Sample Input

```text
We ate lunch at noon
```

## Sample Output

```text
___________________________
| WELCOME TO TEXT TOOLKIT |
___________________________

Enter a sentence: We ate lunch at noon

______________ MENU ______________
1. Display Full Text Analysis
2. Check Palindrome
3. Count Vowels
4. Reverse Sentence
5. Find Longest Word
6. Count Words
7. Count Characters
8. Find Word Frequency
9. Enter a New Sentence
0. Exit
__________________________________
Enter your choice: 1

__________ FULL TEXT ANALYSIS __________

Original Sentence: We ate lunch at noon

Reversed Sentence: noon ta hcnul eta eW

Palindrome Words:
Yes! noon is a palindrome.

Total Vowels: 7
Longest Word: lunch
Total Words: 5
Total Characters (excluding spaces): 16

Word Frequency:
we : 1
ate : 1
lunch : 1
at : 1
noon : 1

________________________________________

______________ MENU ______________
1. Display Full Text Analysis
2. Check Palindrome
3. Count Vowels
4. Reverse Sentence
5. Find Longest Word
6. Count Words
7. Count Characters
8. Find Word Frequency
9. Enter a New Sentence
0. Exit
__________________________________
Enter your choice: 0

Thank you for using Text Toolkit!
Goodbye!
```

## Concepts Learned

- Taking user input using Scanner.
- Working with Java Strings.
- Using StringBuilder to reverse text.
- Creating reusable methods.
- Using loops and conditional statements.
- Implementing menu-driven applications.
- Working with Java Collections.
- Handling whitespace and punctuation in text processing.

## Author

**Samiksha Santosh Singh**

Java Development Intern – Ascent Labs

## Internship Task

Task 2 – Text Toolkit

#AscentLabs #JavaDevelopment #JavaProgramming