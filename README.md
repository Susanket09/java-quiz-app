# Quiz App (Java Swing + JDBC)

A desktop quiz application. Questions are stored in a database and loaded
with JDBC. It shows score, answer review and a Top 5 leaderboard.

## Technologies
Java, Swing, JDBC, SQL, SQLite

## How to run
1. Install JDK and download sqlite-jdbc-3.36.0.3.jar into the same folder.
2. Compile all files:
   `javac *.java`
3. Create the tables (first time only):
   `java -cp ".;sqlite-jdbc-3.36.0.3.jar" SetupDB`
4. Add the questions (first time only):
   `java -cp ".;sqlite-jdbc-3.36.0.3.jar" InsertQuestions`
5. Run the quiz:
   `java -cp ".;sqlite-jdbc-3.36.0.3.jar" QuizApp`
6. Clear the leaderboard (optional):
   `java -cp ".;sqlite-jdbc-3.36.0.3.jar" ResetScores`

Note: on Linux/Mac use `:` instead of `;` in the classpath.

## Team
- Susanket 
- Ratikanta
- Chiranjib
