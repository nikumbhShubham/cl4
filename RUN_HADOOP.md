# 🎓 Comprehensive Guide: Running MapReduce on College Hadoop Systems

This guide provides the **exact, perfect, step-by-step instructions** to run your MapReduce programs on a pre-installed Hadoop cluster (like in your college lab). 

Follow these steps carefully from start to finish for each practical.

---

## 🛠️ PHASE 1: Start Hadoop & Prepare HDFS (Run Once)

When you sit at the college computer, open the terminal.

**1. Navigate to your project folder:**
```bash
# Change path based on where your files are located
cd ~/cl4
# OR cd /home/hadoop/cl4
```

**2. Start Hadoop Services:**
For modern Hadoop 3.x systems, start the daemons separately:
```bash
start-dfs.sh
start-yarn.sh
```
*(If you are on an older system, you can use `start-all.sh`). Verify they are running by typing `jps`.*

**3. Create a folder in HDFS for your inputs:**
```bash
hdfs dfs -mkdir -p /input
```

---

## 🏗️ PHASE 2: General Process to Compile & Run ANY Java MapReduce

No matter which practical it is, the process to compile and execute is always the same sequence:

### Step A: Put the local input file into HDFS & Verify
```bash
hdfs dfs -put local_input_file.txt /input/
hdfs dfs -ls /input/
# Optional: Verify contents
hdfs dfs -cat /input/local_input_file.txt
```

### Step B: Compile the Java Code
**CRITICAL:** Always remove old `.class` files before compiling so wrong classes don't enter your JAR.
```bash
rm *.class
javac -classpath $(hadoop classpath) -d . YourProgram.java
```

### Step C: Create a JAR file
Hadoop needs all those `.class` files packaged into a single `.jar` file to distribute to the cluster.
```bash
jar -cvf myjob.jar *.class
```

### Step D: Run the Hadoop Job
**CRITICAL:** The output folder must **NOT** exist before running. Always delete it before rerunning a job:
```bash
hdfs dfs -rm -r /output_folder_name
hadoop jar myjob.jar YourProgram /input/local_input_file.txt /output_folder_name
```
*(Note: `YourProgram` must **exactly match** the `public class` name in your Java file).*

### Step E: View the Output
```bash
hdfs dfs -cat /output_folder_name/part-r-00000
```

---

## 🚀 PHASE 3: Exact Commands for Your Specific Practicals

Here is the exact cheat sheet for your specific files.

### 📝 Practical 2: WordCount
**Files needed:** `WordCount.java`, `input_p2.txt`

1. **Upload & Verify Input:**
   ```bash
   hdfs dfs -put input_p2.txt /input/
   hdfs dfs -ls /input/
   ```
2. **Clear old classes, Compile & JAR:**
   ```bash
   rm *.class
   javac -classpath $(hadoop classpath) -d . WordCount.java
   jar -cvf wordcount.jar *.class
   ```
3. **Clean Output & Run:**
   ```bash
   hdfs dfs -rm -r /output_wordcount
   hadoop jar wordcount.jar WordCount /input/input_p2.txt /output_wordcount
   ```
4. **Check Result:**
   ```bash
   hdfs dfs -cat /output_wordcount/part-r-00000
   ```

---

### ✖️ Practical 3: Matrix Multiplication
**Files needed:** `MatrixMultiply.java` (Lab manual version), `input_p3.txt`

1. **Upload & Verify Input:**
   ```bash
   hdfs dfs -put input_p3.txt /input/
   ```
2. **Clear old classes, Compile & JAR:**
   ```bash
   rm *.class
   javac -classpath $(hadoop classpath) -d . MatrixMultiply.java
   jar -cvf matrix.jar *.class
   ```
3. **Clean Output & Run:**
   ```bash
   hdfs dfs -rm -r /output_matrix
   # For MatrixMultiply.java (hardcoded dimensions):
   hadoop jar matrix.jar MatrixMultiply /input/input_p3.txt /output_matrix
   
   # Note: If using MatrixMultiplication.java (the dynamic generic version), 
   # you must provide dimensions:
   # hadoop jar matrix.jar MatrixMultiplication /input/input_p3.txt /output_matrix 2 3 2
   ```
4. **Check Result:**
   ```bash
   hdfs dfs -cat /output_matrix/part-r-00000
   ```

---

### 🎓 Practical 4: Student Grades
**Files needed:** `StudentGrades.java` (or `GradeDriver.java`), `input_p4.txt`

1. **Upload Input:**
   ```bash
   hdfs dfs -put input_p4.txt /input/
   ```
2. **Clear old classes, Compile & JAR:**
   ```bash
   rm *.class
   javac -classpath $(hadoop classpath) -d . StudentGrades.java
   jar -cvf grades.jar *.class
   ```
3. **Clean Output & Run:**
   ```bash
   hdfs dfs -rm -r /output_grades
   # Ensure the class name matches your main class exactly
   hadoop jar grades.jar StudentGrades /input/input_p4.txt /output_grades
   ```
4. **Check Result:**
   ```bash
   hdfs dfs -cat /output_grades/part-r-00000
   ```

---

### 🚢 Practical 5: Titanic Analysis
**Files needed:** `TitanicAnalysis.java`, `titanic.csv`

**⚠️ CRITICAL VIVA NOTE:** The input CSV *must* preserve quotes (e.g., `1,0,3,"Braund, Mr. Owen Harris",male,22`). The Java code uses an advanced Regex to ignore commas inside these quotes. If quotes are removed, parsing will break!

1. **Upload Input:**
   ```bash
   hdfs dfs -put titanic.csv /input/
   ```
2. **Clear old classes, Compile & JAR:**
   ```bash
   rm *.class
   javac -classpath $(hadoop classpath) -d . TitanicAnalysis.java
   jar -cvf titanic.jar *.class
   ```
3. **Clean Output & Run:**
   ```bash
   hdfs dfs -rm -r /output_titanic
   hadoop jar titanic.jar TitanicAnalysis /input/titanic.csv /output_titanic
   ```
4. **Check Result:**
   ```bash
   hdfs dfs -cat /output_titanic/part-r-00000
   ```
