# MapReduce Lab 3 - Docker Setup Guide

## Prerequisites
- Docker Desktop installed and running
- Windows PowerShell or Command Prompt

## Quick Start

### Step 1: Build and Run the Docker Container

**Option A: Using Docker Compose (Recommended)**

```powershell
# Navigate to the Lab3 directory
cd d:\MIU\BDT\Lab3

# Build and start the container
docker compose up -d

# Enter the container
docker compose exec hadoop /bin/bash
```

**Option B: Using Docker CLI directly**

```powershell
# Build the image
docker build -t mapreduce-lab3:latest .

# Run the container
docker run -it --name mapreduce-lab3 `
  -v d:\MIU\BDT\Lab3:/workspace `
  -p 8088:8088 `
  -p 9000:9000 `
  -p 50070:50070 `
  mapreduce-lab3:latest
```

### Step 2: Initialize Hadoop Inside the Container

Once inside the container:

```bash
cd /workspace

# Make initialization script executable
chmod +x init-hadoop.sh

# Run initialization script
./init-hadoop.sh
```

### Step 3: Verify Hadoop Installation

```bash
# Check Hadoop version
hadoop version

# Check Java version
java -version

# Check running Java processes
jps
```

Expected output from `jps`:
```
NameNode
DataNode
ResourceManager
NodeManager
SecondaryNameNode
```

### Step 4: Run the MapReduce Lab

```bash
# Make the test run script executable
chmod +x terun.sh

# Run the MapReduce programs
./terun.sh
```

## Troubleshooting

### Issue: SSH connection refused
**Solution:**
```bash
# Restart SSH inside container
service ssh restart
```

### Issue: HDFS not starting
**Solution:**
```bash
# Check NameNode logs
cat $HADOOP_HOME/logs/hadoop-*-namenode-*.log

# Reformat NameNode (WARNING: deletes all data)
hdfs namenode -format -force
```

### Issue: Java not found
**Solution:**
```bash
# Verify Java installation
which java
echo $JAVA_HOME

# Set JAVA_HOME if needed
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64
```

## Working with the Container

### Access Files from Windows
All files in `d:\MIU\BDT\Lab3` are available in `/workspace` inside the container.

### Stop the Container
```powershell
# Using Docker Compose
docker compose down

# Using Docker CLI
docker stop mapreduce-lab3
docker rm mapreduce-lab3
```

### Restart the Container
```powershell
# Using Docker Compose
docker compose restart

# Using Docker CLI
docker start mapreduce-lab3
docker attach mapreduce-lab3
```

### View Container Logs
```powershell
# Using Docker Compose
docker compose logs -f

# Using Docker CLI
docker logs -f mapreduce-lab3
```

## Useful Hadoop Commands

### HDFS Commands
```bash
# Check HDFS status
hdfs dfsadmin -report

# List files in HDFS
hdfs dfs -ls /

# Create a directory
hdfs dfs -mkdir /weather

# Upload files to HDFS
hdfs dfs -put NCDC-Weather.txt /weather/

# View file contents
hdfs dfs -cat /weather/NCDC-Weather.txt

# Remove files/directories
hdfs dfs -rm -r /output_q1
```

### Hadoop Job Monitoring
```bash
# Check job history
hadoop job -list all

# View running jobs
yarn application -list

# Kill a job
yarn application -kill <application_id>
```

## Web Interfaces (from Windows browser)
- **HDFS NameNode**: http://localhost:15070
- **YARN ResourceManager**: http://localhost:18088
- **Job History**: http://localhost:19888

## Lab Questions Implementation

### Question 1: Basic MapReduce
```bash
cd /workspace/lab3_avg_temp
javac -classpath $(hadoop classpath) -d . AvgTempBasic.java
jar -cvf AvgTempLab3.jar *.class
hdfs dfs -rm -r /output_q1
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1
hdfs dfs -cat /output_q1/part-r-00000
```

### Question 2-5: Similar pattern
Refer to `terun.sh` for complete command sequences.

## Environment Variables

Inside the container, the following are pre-configured:
- `JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64`
- `HADOOP_HOME=/opt/hadoop`
- `PATH` includes Hadoop and Java bin directories

## Notes

1. The Docker container uses Hadoop 3.3.4 in pseudo-distributed mode
2. HDFS replication factor is set to 1 (single node)
3. SSH is configured for Hadoop inter-node communication
4. All work should be done in `/workspace` directory which maps to your Windows host directory
