#!/bin/bash

echo "==============================="
echo "CS523 MAPREDUCE LAB 3 SCRIPT"
echo "==============================="

PROJECT=lab3_avg_temp
INPUT=NCDC-Weather.txt

echo "Creating project folder..."
mkdir -p $PROJECT
cd $PROJECT

echo "Cleaning previous builds..."
rm -rf *.class *.jar output*

echo "Compiling Java files..."

javac -classpath $(hadoop classpath) -d . AvgTempBasic.java
javac -classpath $(hadoop classpath) -d . AvgTempCombiner.java
javac -classpath $(hadoop classpath) -d . AvgTempInMapper.java
javac -classpath $(hadoop classpath) -d . YearWritable.java
javac -classpath $(hadoop classpath) -d . YearPartitioner.java
javac -classpath $(hadoop classpath) -d . SumCountWritable.java

echo "Creating JAR..."

jar -cvf AvgTempLab3.jar *

echo "Uploading dataset to HDFS..."

hdfs dfs -rm -r /weather
hdfs dfs -mkdir /weather
hdfs dfs -put $INPUT /weather/

echo "Running Question 1: Basic MapReduce"

hdfs dfs -rm -r /output_q1
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1

echo "Output Q1:"
hdfs dfs -cat /output_q1/part-r-00000

echo "Running Question 2: MapReduce with Combiner"

hdfs dfs -rm -r /output_q2
hadoop jar AvgTempLab3.jar AvgTempCombiner /weather /output_q2

echo "Output Q2:"
hdfs dfs -cat /output_q2/part-r-00000

echo "Running Question 3: In-Mapper Combining"

hdfs dfs -rm -r /output_q3
hadoop jar AvgTempLab3.jar AvgTempInMapper /weather /output_q3

echo "Output Q3:"
hdfs dfs -cat /output_q3/part-r-00000

echo "Running Question 4: Custom Sorting (Descending Years)"

hdfs dfs -rm -r /output_q4
hadoop jar AvgTempLab3.jar AvgTempSort /weather /output_q4

echo "Output Q4:"
hdfs dfs -cat /output_q4/part-r-00000

echo "Running Question 5: Custom Partitioner with 2 Reducers"

hdfs dfs -rm -r /output_q5
hadoop jar AvgTempLab3.jar AvgTempPartition /weather /output_q5

echo "Reducer 1 Output:"
hdfs dfs -cat /output_q5/part-r-00000

echo "Reducer 2 Output:"
hdfs dfs -cat /output_q5/part-r-00001

echo "==============================="
echo "LAB 3 COMPLETED"
echo "==============================="