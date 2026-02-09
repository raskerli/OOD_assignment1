# Random Number Analysis(Assignment 1)

**Name:** Rafig Asgarli
**Date:** February 9, 2026
**Course:** Object Oriented Analysis and Design 

## Video Explanation
https://youtu.be/gK0DQZimfSo

---

## About This Project
It is a basic Java application creating random numbers and analyzing them. Three Java tools were used to generate the numbers and then some statistics were calculated to determine how much they are really random.

## Features
1. Produces Numbers: Produces lists of random numbers with:
   - java.util.Random
   - Math.random()
   - ThreadLocalRandom
2. Computes Statistics: To every list it computes:
   - N: How many numbers there are.
   - Mean: The average value.
   - Standard Deviation: The extent to which the numbers are dispersed.
   - Min/Max: The largest and the smallest.
3. Displays Data: The results are displayed in a tabular form.

## How to Run
1. Compile the code:
   javac Generator.java

2. Run the program:
   java Generator

## What to Expect
The numbers will take the form of this: The larger the sample size (N) the bigger the numbers will be, such as 1,000,000.
- Mean: Close to 0.5
- Standard Deviation: Close to 0.288
- Min: Close to 0.0
- Max: Close to 1.0

## References
I used the official Java documentation and standard math formulas for this project:

- Code Sources:
  - Oracle: Random Class (https://docs.oracle.com/javase/8/docs/api/java/util/Random.html)
  - Oracle: Math.random (https://docs.oracle.com/javase/8/docs/api/java/lang/Math.html#random--)
  - Oracle: ThreadLocalRandom (https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/ThreadLocalRandom.html)

- Math Formulas:
  - Mean: Sum of all numbers divided by N.
  - Standard Deviation: The standard formula for "Sample Standard Deviation".
