# Step-by-Step Execution Guide

## Prerequisites Check
Before starting, ensure:
1. Docker Desktop is installed and running
2. You have the `d:\MIU\BDT\Lab3` directory with all files
3. At least 8GB RAM allocated to Docker
4. Ports 8088, 9000, 50070 are available

## Step 1: Start Docker Container

### Option A: Using Quick Start (Easiest for Windows)
```powershell
# Navigate to Lab directory
cd d:\MIU\BDT\Lab3

# Run quick start script
.\quick-start.bat
```

### Option B: Manual Docker Compose
```powershell
# Navigate to Lab directory
cd d:\MIU\BDT\Lab3

# Build and start container
docker compose up -d

# Enter container
docker compose exec hadoop bash
```

## Step 2: Initialize Hadoop (Inside Container)

Once you're inside the container bash shell:

```bash
# Navigate to workspace
cd /workspace

# Make init script executable
chmod +x init-hadoop.sh

# Run initialization
./init-hadoop.sh
```

**Expected output:**
```
===============================
HADOOP SETUP AND INITIALIZATION
===============================
Copying Hadoop configuration files...
Formatting NameNode...
Starting SSH daemon...
Starting HDFS...
Starting YARN...
...
NameNode
DataNode
ResourceManager
NodeManager
SecondaryNameNode

Ready for MapReduce Lab 3!
```

## Step 3: Verify Setup

```bash
# Check Java installation
java -version
# Should show: openjdk version "11.0.x"

# Check Hadoop installation
hadoop version
# Should show: Hadoop 3.3.4

# Check running services
jps
# Should show 5 Java processes: NameNode, DataNode, ResourceManager, NodeManager, SecondaryNameNode
```

## Step 4: Prepare HDFS

```bash
# Navigate to workspace
cd /workspace

# Create weather data directory in HDFS
hdfs dfs -mkdir -p /weather

# Upload dataset
hdfs dfs -put NCDC-Weather.txt /weather/

# Verify upload
hdfs dfs -ls -h /weather/
```

## Step 5: Run MapReduce Programs

### Complete Run (All Questions)
```bash
# Make test script executable
chmod +x terun.sh

# Run all questions
./terun.sh
```

This will:
1. Create project folder (lab3_avg_temp)
2. Compile all Java files
3. Create JAR file
4. Run all 5 MapReduce programs
5. Display results

### Individual Question Execution

**Question 1: Basic MapReduce**
```bash
cd /workspace/lab3_avg_temp
javac -classpath $(hadoop classpath) -d . AvgTempBasic.java
jar -cvf AvgTempLab3.jar *.class
hdfs dfs -rm -r /output_q1
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1
hdfs dfs -cat /output_q1/part-r-00000
```

**Question 2: With Combiner**
```bash
# After compiling AvgTempCombiner.java
hdfs dfs -rm -r /output_q2
hadoop jar AvgTempLab3.jar AvgTempCombiner /weather /output_q2
hdfs dfs -cat /output_q2/part-r-00000
```

**Question 3: In-Mapper Combining**
```bash
# After compiling AvgTempInMapper.java
hdfs dfs -rm -r /output_q3
hadoop jar AvgTempLab3.jar AvgTempInMapper /weather /output_q3
hdfs dfs -cat /output_q3/part-r-00000
```

**Question 4: Custom Sorting (Descending Years)**
```bash
# After compiling and including YearWritable
hdfs dfs -rm -r /output_q4
hadoop jar AvgTempLab3.jar AvgTempSort /weather /output_q4
hdfs dfs -cat /output_q4/part-r-00000
```

**Question 5: Custom Partitioner (2 Reducers)**
```bash
# After compiling YearPartitioner
hdfs dfs -rm -r /output_q5
hadoop jar AvgTempLab3.jar AvgTempPartition /weather /output_q5

# View both reducer outputs
echo "=== Reducer 1 (years < 1930) ==="
hdfs dfs -cat /output_q5/part-r-00000

echo "=== Reducer 2 (years >= 1930) ==="
hdfs dfs -cat /output_q5/part-r-00001
```

## Step 6: Monitor Execution

### View Logs
```bash
# Logs are in $HADOOP_HOME/logs/
cd /opt/hadoop/logs

# View NameNode logs
tail -f hadoop-root-namenode-*.log

# View DataNode logs
tail -f hadoop-root-datanode-*.log
```

### Web Interfaces (from Windows browser)
- **HDFS NameNode**: http://localhost:50070
- **YARN ResourceManager**: http://localhost:8088
- **Job History**: http://localhost:19888

### Check HDFS Status
```bash
# Report HDFS status
hdfs dfsadmin -report

# List directory contents
hdfs dfs -ls -R /

# Check output of specific job
hdfs dfs -cat /output_q1/part-r-00000
```

## Step 7: Collect Results

### Save Output Files
```bash
# Create local output directory
mkdir -p /workspace/results

# Copy all outputs
hdfs dfs -get /output_q1/* /workspace/results/q1/
hdfs dfs -get /output_q2/* /workspace/results/q2/
hdfs dfs -get /output_q3/* /workspace/results/q3/
hdfs dfs -get /output_q4/* /workspace/results/q4/
hdfs dfs -get /output_q5/* /workspace/results/q5/
```

### Copy Java Source Files
```bash
cp /workspace/lab3_avg_temp/*.java /workspace/results/
```

### Compilation and Execution Commands
```bash
# Document all commands used (create a file with all command sequences)
cat > /workspace/results/COMMANDS.txt << 'EOF'
# Lab 3 MapReduce Commands

## Question 1: Basic MapReduce
javac -classpath $(hadoop classpath) -d . AvgTempBasic.java
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1
hdfs dfs -cat /output_q1/part-r-00000

## Question 2: With Combiner
javac -classpath $(hadoop classpath) -d . AvgTempCombiner.java
hadoop jar AvgTempLab3.jar AvgTempCombiner /weather /output_q2
hdfs dfs -cat /output_q2/part-r-00000

## Question 3: In-Mapper Combining
javac -classpath $(hadoop classpath) -d . AvgTempInMapper.java
hadoop jar AvgTempLab3.jar AvgTempInMapper /weather /output_q3
hdfs dfs -cat /output_q3/part-r-00000

## Question 4: Custom Sorting
javac -classpath $(hadoop classpath) -d . AvgTempSort.java
hadoop jar AvgTempLab3.jar AvgTempSort /weather /output_q4
hdfs dfs -cat /output_q4/part-r-00000

## Question 5: Custom Partitioner (2 Reducers)
javac -classpath $(hadoop classpath) -d . AvgTempPartition.java
hadoop jar AvgTempLab3.jar AvgTempPartition /weather /output_q5
hdfs dfs -cat /output_q5/part-r-00000
hdfs dfs -cat /output_q5/part-r-00001
EOF

cat /workspace/results/COMMANDS.txt
```

## Exiting Container

### Save Your Work
```bash
# All files in /workspace are automatically saved to your Windows drive
# Results are available in: d:\MIU\BDT\Lab3\results\
```

### Exit Container
```bash
# Type exit to leave container
exit
```

### Stop Container (When Done)
```powershell
# From Windows PowerShell
docker compose down

# Or to keep it running for later:
# Just exit the bash shell, container keeps running
```

## Useful Commands Quick Reference

```bash
# HDFS operations
hdfs dfs -ls /                              # List HDFS root
hdfs dfs -mkdir /path                       # Create directory
hdfs dfs -put local_file /hdfs/path        # Upload file
hdfs dfs -get /hdfs/file local_path         # Download file
hdfs dfs -cat /file                         # View file contents
hdfs dfs -rm -r /path                       # Remove file/directory

# MapReduce compilation and execution
javac -classpath $(hadoop classpath) -d . MyClass.java    # Compile
jar -cvf MyJar.jar *.class                  # Create JAR
hadoop jar MyJar.jar ClassName input output  # Run job

# System monitoring
jps                                         # View Java processes
hdfs dfsadmin -report                       # HDFS status
yarn application -list                     # Running YARN apps

# Logs and debugging
tail -f /opt/hadoop/logs/*.log              # View logs
hdfs dfs -tail /output/part-r-00000         # Last 1KB of file
```

## Troubleshooting During Execution

### Issue: Java compilation fails
```bash
# Ensure Hadoop classpath is set correctly
echo $(hadoop classpath)

# Manually compile
javac -cp /opt/hadoop/share/hadoop/common/*:/opt/hadoop/share/hadoop/hdfs/*:/opt/hadoop/share/hadoop/mapreduce/* AvgTempBasic.java
```

### Issue: Job fails with "Unable to find main class"
```bash
# Verify JAR contains the driver class
jar -tf AvgTempLab3.jar | grep AvgTempBasic

# Check for Main-Class in manifest
jar -tvf AvgTempLab3.jar
```

### Issue: HDFS directory not found
```bash
# List what exists
hdfs dfs -ls /

# Create if missing
hdfs dfs -mkdir /weather
hdfs dfs -put NCDC-Weather.txt /weather/
```

### Issue: Reducer doesn't start
```bash
# Check ResourceManager
yarn application -list

# Check logs
tail -f /opt/hadoop/logs/*reducer*.log

# Check YARN configuration
cat /opt/hadoop/etc/hadoop/yarn-site.xml
```

## Expected Output Example

```
=== Question 1 Output ===
1950    8.6
1951    8.2
1952    8.4
...

=== Question 4 Output (Descending) ===
2015    12.3
2014    12.1
...
1950    8.6

=== Question 5 Output (Partitioned) ===
Reducer 1: 1900-1929 data
Reducer 2: 1930-2015 data
```

---

**Now ready to start! Run: `.\quick-start.bat` or `docker compose up -d`**
