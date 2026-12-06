# This will be my documentation of this level
## Documentation for everything that is not related to the task - like ERRORS, ISSUES, AND NEW LEARNING. 

### 06/12/2026
- Error with Java/JDK in compiler:
```
PS C:\Users\Bogie\Documents\be-roadmap\be-training-projects> javac Main.java
javac : The term 'javac' is not recognized as the name of a cmdlet, function, script file, or operable program. Check the spelling of the name, or if a path was included, verify that the path is correct and 
try again.
At line:1 char:1
+ javac Main.java
+ ~~~~~
    + CategoryInfo          : ObjectNotFound: (javac:String) [], CommandNotFoundException
    + FullyQualifiedErrorId : CommandNotFoundException
```
```
PS C:\Users\Bogie\Documents\be-roadmap\be-training-projects> java -version
java : The term 'java' is not recognized as the name of a cmdlet, function, script file, or operable program. Check the spelling of the name, or if a path was included, verify that the path is correct and try 
again.
At line:1 char:1
+ java -version
+ ~~~~
    + CategoryInfo          : ObjectNotFound: (java:String) [], CommandNotFoundException
    + FullyQualifiedErrorId : CommandNotFoundException
```
- Solution: Install JDK and add to PATH. Restart Vscode. I can use javac and java in the cli now.
- After changes, you should always run "javac [Class]" to compile it.
- ".class" files are compiled output of "javac [Class]".
