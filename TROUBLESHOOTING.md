# 🔧 Troubleshooting & Commands Cheat Sheet

## Quick Commands

### Container Management
```powershell
# Start container
docker compose up -d

# Enter container
docker compose exec hadoop bash

# View logs
docker compose logs -f

# Stop container
docker compose down

# Restart container
docker compose restart

# Remove everything
docker compose down -v
docker rmi mapreduce-lab3:latest
```

### Inside Container - Hadoop Services
```bash
# Check status
jps                              # View running processes
hdfs dfsadmin -report            # HDFS status
yarn application -list           # YARN applications

# Start services
$HADOOP_HOME/sbin/start-dfs.sh   # Start HDFS
$HADOOP_HOME/sbin/start-yarn.sh  # Start YARN

# Stop services
$HADOOP_HOME/sbin/stop-dfs.sh    # Stop HDFS
$HADOOP_HOME/sbin/stop-yarn.sh   # Stop YARN

# Restart everything
./init-hadoop.sh                 # Full restart
```

### HDFS Commands
```bash
# Directory operations
hdfs dfs -ls /                           # List root
hdfs dfs -ls -R /                        # Recursive list
hdfs dfs -mkdir -p /weather              # Create directory
hdfs dfs -rm -r /output_q1               # Delete directory

# File operations
hdfs dfs -put NCDC-Weather.txt /weather/ # Upload
hdfs dfs -get /output_q1 ./              # Download
hdfs dfs -cat /file                      # View file
hdfs dfs -tail /file                     # Last 1KB
hdfs dfs -head /file                     # First 1KB

# File system
hdfs dfs -du -h /                        # Disk usage
hdfs dfsadmin -safemode leave            # Exit safe mode
```

### Java Compilation & JAR Creation
```bash
# Compilation
javac -classpath $(hadoop classpath) -d . AvgTempBasic.java

# JAR creation
jar -cvf AvgTempLab3.jar *.class

# JAR inspection
jar -tf AvgTempLab3.jar                  # List contents
jar -tvf AvgTempLab3.jar | grep Main     # Check for Main-Class
```

### MapReduce Jobs
```bash
# Run job
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1

# View job status
yarn application -list
yarn application -status <app_id>

# Kill job
yarn application -kill <app_id>

# View logs
yarn logs -applicationId <app_id>
```

---

## Common Problems & Solutions

### Problem: "docker: command not found"
```
❌ Docker not installed or not in PATH

✅ Solution:
   1. Download Docker Desktop from docker.com
   2. Install and restart computer
   3. Verify: docker --version
```

### Problem: "Cannot connect to Docker daemon"
```
❌ Docker service not running

✅ Solutions:
   # Windows
   1. Open Docker Desktop application
   2. Wait for it to fully start
   3. Try again
   
   # Or restart:
   docker ps  # If fails, Docker isn't running
```

### Problem: "Unable to find image"
```
❌ Docker image not built

✅ Solution:
   cd d:\MIU\BDT\Lab3
   docker compose up -d --build
```

### Problem: Port already in use
```
❌ 8088, 9000, or 50070 already in use

✅ Solution 1 - Find and kill process:
   # Windows PowerShell
   netstat -ano | findstr :8088
   taskkill /PID <PID> /F
   
✅ Solution 2 - Change Docker ports:
   # Edit docker-compose.yml
   # Change "8088:8088" to "8089:8088" etc.
   docker compose down
   docker compose up -d
```

### Problem: "Permission denied" on scripts
```
❌ Shell scripts not executable

✅ Solution:
   chmod +x *.sh
   chmod +x terun.sh
   chmod +x init-hadoop.sh
```

### Problem: "Cannot find JAVA_HOME"
```
❌ Java environment variable not set

✅ Solution:
   # Check if set
   echo $JAVA_HOME
   
   # If empty, set manually
   export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64
   
   # Verify
   java -version
```

### Problem: "Hadoop: command not found"
```
❌ Hadoop not in PATH

✅ Solution:
   # Check if installed
   ls -la /opt/hadoop/
   
   # Set PATH manually
   export HADOOP_HOME=/opt/hadoop
   export PATH=$HADOOP_HOME/bin:$PATH
   
   # Verify
   hadoop version
```

### Problem: HDFS won't start / NameNode crashes
```
❌ Corruption or formatting issue

✅ Solution:
   # Option 1 - Full reset
   $HADOOP_HOME/sbin/stop-dfs.sh
   rm -rf /tmp/hadoop-*
   hdfs namenode -format -force
   $HADOOP_HOME/sbin/start-dfs.sh
   
   # Option 2 - Exit safe mode
   hdfs dfsadmin -safemode leave
   
   # Check logs
   tail -f /opt/hadoop/logs/hadoop-*-namenode-*.log
```

### Problem: Job submission fails with "Unable to find main class"
```
❌ JAR doesn't contain the main class

✅ Solution:
   # Check JAR contents
   jar -tf AvgTempLab3.jar | grep AvgTempBasic
   
   # Check for Main-Class in manifest
   jar -tvf AvgTempLab3.jar | head -20
   
   # Recreate JAR
   rm AvgTempLab3.jar
   jar -cvf AvgTempLab3.jar *.class
```

### Problem: MapReduce job fails with NullPointerException
```
❌ Issue in mapper/reducer code

✅ Solution:
   1. Check logs:
      yarn logs -applicationId <app_id>
   2. Look for null pointer details
   3. Fix code and recompile:
      javac -classpath $(hadoop classpath) -d . *.java
      rm AvgTempLab3.jar
      jar -cvf AvgTempLab3.jar *.class
   4. Resubmit job
```

### Problem: "Class not found" when compiling
```
❌ Classpath missing Hadoop libraries

✅ Solution:
   # Verify Hadoop classpath
   echo $(hadoop classpath)
   
   # Verbose compilation
   javac -verbose -classpath $(hadoop classpath) -d . AvgTempBasic.java
   
   # Manual classpath if needed
   javac -cp /opt/hadoop/share/hadoop/common/*:/opt/hadoop/share/hadoop/hdfs/*:/opt/hadoop/share/hadoop/mapreduce/* *.java
```

### Problem: "Write access denied" on HDFS
```
❌ Permission issue or safe mode

✅ Solution:
   # Check safe mode
   hdfs dfsadmin -safemode get
   
   # Exit safe mode
   hdfs dfsadmin -safemode leave
   
   # Change permissions
   hdfs dfs -chmod -R 777 /weather
```

### Problem: Container runs out of memory
```
❌ Not enough memory allocated to Docker

✅ Solution:
   1. Open Docker Desktop Settings
   2. Go to Resources
   3. Increase Memory (recommend 8GB)
   4. Click Apply & Restart
   5. Restart container:
      docker compose restart
```

### Problem: "jps shows only one process"
```
❌ HDFS or YARN not started

✅ Solution:
   # Full restart sequence
   $HADOOP_HOME/sbin/stop-all.sh
   sleep 5
   $HADOOP_HOME/sbin/start-dfs.sh
   sleep 5
   $HADOOP_HOME/sbin/start-yarn.sh
   sleep 5
   jps
   
   # Should show 5 processes
```

### Problem: Output files are empty or missing
```
❌ Job didn't complete or data issue

✅ Solution:
   # Check if job completed
   yarn application -list
   
   # View job logs
   yarn logs -applicationId <app_id>
   
   # Check output directory
   hdfs dfs -ls /output_q1
   hdfs dfs -cat /output_q1/part-r-00000
   
   # If missing, rerun job:
   hdfs dfs -rm -r /output_q1
   hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1
```

### Problem: Data not found in HDFS
```
❌ NCDC-Weather.txt not uploaded

✅ Solution:
   # Check if file exists
   hdfs dfs -ls /weather/
   
   # If missing, upload it
   cd /workspace
   hdfs dfs -mkdir -p /weather
   hdfs dfs -put NCDC-Weather.txt /weather/
   
   # Verify
   hdfs dfs -tail /weather/NCDC-Weather.txt
```

### Problem: Partitioner not working (Q5)
```
❌ Running in local mode or reducer issue

✅ Solution:
   # Ensure running in pseudo-distributed mode
   # Check hadoop-env.sh
   cat $HADOOP_HOME/etc/hadoop/hadoop-env.sh | grep MODE
   
   # Set explicitly in driver code:
   // Job job = Job.getInstance(conf, "name");
   // job.setJarByClass(AvgTempPartition.class);
   // job.setPartitionerClass(YearPartitioner.class);
   // job.setNumReduceTasks(2);  // IMPORTANT!
   
   # Recompile and run
```

---

## Performance Tuning

### If jobs are slow:
```bash
# Increase memory
export HADOOP_HEAPSIZE=2048

# Check resource allocation
yarn node -list -states RUNNING

# View task attempts
yarn logs -applicationId <app_id> -show_application_log_info
```

### If combiner isn't helping (Q2/Q3):
```bash
# Verify combiner is being called (check logs)
yarn logs -applicationId <app_id> | grep Combiner

# If not appearing, ensure proper setup in driver
```

---

## Testing Workflow

```bash
# 1. Compile
javac -classpath $(hadoop classpath) -d . AvgTemp*.java YearWritable.java SumCountWritable.java

# 2. Create JAR
jar -cvf AvgTempLab3.jar *.class

# 3. Test each question individually
for Q in q1 q2 q3 q4 q5; do
    hdfs dfs -rm -r /output_$Q
    # Run job (command varies per Q)
    echo "=== Results for $Q ==="
    hdfs dfs -cat /output_$Q/part-r-*
done
```

---

## Verification Checklist

```bash
# ✅ Hadoop is running
jps  # Should show 5 processes

# ✅ HDFS is accessible
hdfs dfs -ls /

# ✅ Data is uploaded
hdfs dfs -ls /weather/
hdfs dfs -tail /weather/NCDC-Weather.txt

# ✅ Java compilation works
javac -classpath $(hadoop classpath) -d . *.java

# ✅ JAR is created
ls -la AvgTempLab3.jar

# ✅ Job can submit
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_test
```

---

## Emergency Reset

```bash
# Complete restart (WARNING: deletes all data)
docker compose down -v

# Rebuild from scratch
docker compose up -d --build

# Enter and reinitialize
docker compose exec hadoop bash
cd /workspace
chmod +x init-hadoop.sh
./init-hadoop.sh
```

---

## Resources Location

```bash
# Hadoop home
/opt/hadoop

# Logs
/opt/hadoop/logs/

# Configuration
/opt/hadoop/etc/hadoop/

# Data directories
/tmp/hadoop-namenode
/tmp/hadoop-datanode

# Workspace (shared with Windows)
/workspace
```

---

## Quick Reference Card

| Task | Command |
|------|---------|
| Start Docker | `docker compose up -d` |
| Enter container | `docker compose exec hadoop bash` |
| Check Hadoop | `jps` |
| Check HDFS | `hdfs dfsadmin -report` |
| List files | `hdfs dfs -ls /weather/` |
| Compile | `javac -classpath $(hadoop classpath) -d . *.java` |
| Create JAR | `jar -cvf AvgTempLab3.jar *.class` |
| Run job | `hadoop jar AvgTempLab3.jar ClassName input output` |
| View output | `hdfs dfs -cat /output_q1/part-r-00000` |
| View logs | `yarn logs -applicationId <app_id>` |
| Stop container | `docker compose down` |

---

**💡 Pro Tip**: Bookmark this file for quick reference!
