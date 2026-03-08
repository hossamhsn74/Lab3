# CS523 MapReduce Lab 3 - Complete Docker Setup

## 🚀 Quick Start (Copy & Paste)

```powershell
cd d:\MIU\BDT\Lab3
docker compose up -d
docker compose exec hadoop bash

# Inside container:
cd /workspace
chmod +x init-hadoop.sh
./init-hadoop.sh
chmod +x terun.sh
./terun.sh
```

---

## 📋 What's Included

### Docker Setup Files
- **Dockerfile** - Container image with Java 11, Hadoop 3.3.4, SSH
- **docker-compose.yml** - Orchestrates container with volume mounts and port mappings
- **quick-start.bat** - Windows batch script to start everything

### Hadoop Configuration Files
- **core-site.xml** - HDFS core settings (namenode address)
- **hdfs-site.xml** - HDFS replication and directory settings
- **mapred-site.xml** - MapReduce configuration
- **yarn-site.xml** - YARN resource manager settings

### Initialization & Execution
- **init-hadoop.sh** - Sets up Hadoop, formats namenode, starts all services
- **terun.sh** - Compiles and runs all 5 MapReduce programs

### Documentation
- **SETUP_GUIDE.md** - Overview and quick setup
- **DOCKER_SETUP.md** - Detailed Docker configuration guide
- **EXECUTION_GUIDE.md** - Step-by-step execution with commands
- **NCDC_FORMAT.md** - Weather data format reference

### Dataset
- **NCDC-Weather.txt** - Input weather data file

---

## 📁 Directory Structure After Setup

```
d:\MIU\BDT\Lab3\
├── Docker Configuration
│   ├── Dockerfile
│   ├── docker-compose.yml
│   └── quick-start.bat
│
├── Hadoop Configuration
│   ├── core-site.xml
│   ├── hdfs-site.xml
│   ├── mapred-site.xml
│   └── yarn-site.xml
│
├── Scripts & Data
│   ├── init-hadoop.sh
│   ├── terun.sh
│   └── NCDC-Weather.txt
│
├── Documentation
│   ├── README.md (this file)
│   ├── SETUP_GUIDE.md
│   ├── DOCKER_SETUP.md
│   ├── EXECUTION_GUIDE.md
│   └── NCDC_FORMAT.md
│
└── lab3_avg_temp/ (created during execution)
    ├── AvgTempBasic.java
    ├── AvgTempCombiner.java
    ├── AvgTempInMapper.java
    ├── YearWritable.java
    ├── YearPartitioner.java
    ├── SumCountWritable.java
    ├── AvgTempLab3.jar
    └── *.class files
```

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────┐
│         Windows Host                    │
│  d:\MIU\BDT\Lab3  (source files)       │
└────────────────────┬────────────────────┘
                     │ Volume Mount
                     ▼
┌─────────────────────────────────────────┐
│   Docker Container (Linux)              │
│  /workspace (mounted directory)         │
│                                         │
│  ┌───────────────────────────────────┐ │
│  │ HDFS (NameNode + DataNode)        │ │
│  │ :9000                             │ │
│  └───────────────────────────────────┘ │
│                                         │
│  ┌───────────────────────────────────┐ │
│  │ YARN (ResourceManager)            │ │
│  │ :8088                             │ │
│  └───────────────────────────────────┘ │
│                                         │
│  ┌───────────────────────────────────┐ │
│  │ MapReduce Jobs                    │ │
│  │ (Compiled Java Programs)          │ │
│  └───────────────────────────────────┘ │
└─────────────────────────────────────────┘
```

---

## 🔧 System Requirements

- **Docker Desktop**: Latest version (with WSL2 or Hyper-V)
- **Memory**: Minimum 4GB, recommended 8GB+ allocated to Docker
- **Disk Space**: ~5GB free space
- **Network Ports**: 8088, 9000, 50070, 50075, 50090, 22
- **Windows Version**: Windows 10/11 Pro or higher

---

## ⚡ Three Ways to Start

### Method 1: Windows Batch File (Easiest)
```powershell
cd d:\MIU\BDT\Lab3
.\quick-start.bat
```

### Method 2: Docker Compose (Recommended)
```powershell
cd d:\MIU\BDT\Lab3
docker compose up -d
docker compose exec hadoop bash
```

### Method 3: Manual Docker
```powershell
docker build -t mapreduce-lab3:latest d:\MIU\BDT\Lab3
docker run -it -v d:\MIU\BDT\Lab3:/workspace `
  -p 8088:8088 -p 9000:9000 -p 50070:50070 `
  --name mapreduce-lab3 mapreduce-lab3:latest
```

---

## 📚 Lab Questions Overview

| Question | Topic | Focus | Output |
|----------|-------|-------|--------|
| 1 | Basic MapReduce | Foundation | Year, Average Temp |
| 2 | With Combiner | Efficiency | Optimized calculation |
| 3 | In-Mapper Combining | Advanced | Local aggregation |
| 4 | Custom Sorting | Ordering | Descending years |
| 5 | Custom Partitioner | Distribution | 2 reducers (< 1930, ≥ 1930) |

---

## 🎯 Execution Workflow

### Step 1: Start Container
```bash
docker compose up -d
docker compose exec hadoop bash
```

### Step 2: Initialize Hadoop
```bash
cd /workspace
chmod +x init-hadoop.sh
./init-hadoop.sh
```
Expected: 5 Java processes running (NameNode, DataNode, ResourceManager, NodeManager, SecondaryNameNode)

### Step 3: Run All Lab Questions
```bash
chmod +x terun.sh
./terun.sh
```
This automatically:
- Compiles all Java files
- Creates JAR
- Uploads data to HDFS
- Runs all 5 MapReduce programs
- Displays results

### Step 4: Collect Results
```bash
mkdir -p /workspace/results
cp /workspace/lab3_avg_temp/*.java /workspace/results/
cp /workspace/lab3_avg_temp/*.jar /workspace/results/
# Results automatically appear in d:\MIU\BDT\Lab3\results on Windows
```

---

## 🌐 Web Interfaces

Once Hadoop is running, access from your Windows browser:

| Service | Port | Purpose |
|---------|------|---------|
| HDFS NameNode | http://localhost:15070 | Check files, storage usage |
| YARN ResourceManager | http://localhost:18088 | Monitor MapReduce jobs |
| Job History | http://localhost:19888 | View completed job details |

**Note**: Ports are remapped to avoid conflicts (internal ports differ)

---

## 📝 Important Files Overview

### core-site.xml
```xml
<property>
    <name>fs.defaultFS</name>
    <value>hdfs://localhost:9000</value>  <!-- NameNode address -->
</property>
```

### hdfs-site.xml
```xml
<property>
    <name>dfs.replication</name>
    <value>1</value>  <!-- Single node, replication = 1 -->
</property>
```

### mapred-site.xml
```xml
<property>
    <name>mapreduce.framework.name</name>
    <value>yarn</value>  <!-- Use YARN framework -->
</property>
```

---

## 🔍 Monitoring & Debugging

### Check Hadoop Status
```bash
jps  # Should show 5 processes
hdfs dfsadmin -report  # HDFS status
yarn application -list  # Running jobs
```

### View Logs
```bash
tail -f /opt/hadoop/logs/hadoop-*-namenode-*.log
tail -f /opt/hadoop/logs/hadoop-*-datanode-*.log
```

### Check HDFS Contents
```bash
hdfs dfs -ls /
hdfs dfs -ls /weather/
hdfs dfs -cat /weather/NCDC-Weather.txt | head
```

### View Job Output
```bash
hdfs dfs -cat /output_q1/part-r-00000
hdfs dfs -cat /output_q5/part-r-00000  # Reducer 1
hdfs dfs -cat /output_q5/part-r-00001  # Reducer 2
```

---

## 🐛 Common Issues & Solutions

### Issue: "docker: command not found"
```powershell
# Docker not installed or not in PATH
# Install from: https://www.docker.com/products/docker-desktop
```

### Issue: "Cannot connect to HDFS"
```bash
# Inside container, restart Hadoop
./init-hadoop.sh
# Or manually start services
$HADOOP_HOME/sbin/start-dfs.sh
$HADOOP_HOME/sbin/start-yarn.sh
```

### Issue: "Permission denied" on .sh files
```bash
# Make scripts executable
chmod +x *.sh
chmod +x terun.sh
```

### Issue: Java compilation errors
```bash
# Ensure Hadoop classpath is set
echo $(hadoop classpath)
# Check JAVA_HOME
echo $JAVA_HOME
```

### Issue: Port already in use
```powershell
# Find process using port
netstat -ano | findstr :8088
# Or change Docker port mappings in docker-compose.yml
```

### Issue: Container won't start
```powershell
# Check logs
docker compose logs

# Rebuild
docker compose down
docker compose up -d --build
```

---

## 📖 Documentation Files

1. **SETUP_GUIDE.md** - Quick overview and basic setup
2. **DOCKER_SETUP.md** - Detailed Docker configuration and troubleshooting
3. **EXECUTION_GUIDE.md** - Complete step-by-step execution guide
4. **NCDC_FORMAT.md** - Weather data format and parsing details
5. **README.md** - This file (overview and quick reference)

---

## 🔐 Security Notes

- SSH key is auto-generated for Hadoop inter-node communication
- Container has no network access outside Docker (isolated)
- Credentials are not stored in images (generated at runtime)
- For production: Use proper security configurations

---

## 📊 Expected Output

### Question 1 (Basic MapReduce)
```
1950    8.6
1951    8.2
...
2015    12.3
```

### Question 4 (Descending Years)
```
2015    12.3
2014    12.1
...
1950    8.6
```

### Question 5 (2 Partitions)
```
Reducer 1 (part-r-00000): years < 1930
Reducer 2 (part-r-00001): years >= 1930
```

---

## 🚀 Advanced Usage

### Run Individual Questions
```bash
cd /workspace/lab3_avg_temp

# Question 1
javac -classpath $(hadoop classpath) -d . AvgTempBasic.java
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1

# Question 2
javac -classpath $(hadoop classpath) -d . AvgTempCombiner.java
hadoop jar AvgTempLab3.jar AvgTempCombiner /weather /output_q2
```

### Modify Hadoop Configuration
Edit XML files, then restart:
```bash
# Copy modified configs
cp core-site.xml $HADOOP_HOME/etc/hadoop/

# Restart services
$HADOOP_HOME/sbin/stop-dfs.sh
$HADOOP_HOME/sbin/stop-yarn.sh
./init-hadoop.sh
```

### Scale Resources
Edit `docker-compose.yml`:
```yaml
environment:
  - HADOOP_HEAPSIZE=2048  # Increase memory
```

---

## 🎓 Learning Resources

- **Hadoop Official**: https://hadoop.apache.org/
- **MapReduce Tutorial**: https://hadoop.apache.org/docs/stable/hadoop-mapreduce-client/hadoop-mapreduce-client-core/MapReduceTutorial.html
- **NCDC Data**: https://www.ncdc.noaa.gov/

---

## 📞 Support Checklist

Before seeking help:
- [ ] Docker is installed and running
- [ ] Ports 8088, 9000, 50070 are free
- [ ] At least 4GB RAM allocated to Docker
- [ ] All files are in d:\MIU\BDT\Lab3\
- [ ] You can see 5 processes with `jps` command
- [ ] HDFS has the weather data (`hdfs dfs -ls /weather/`)

---

## 📝 Submission Checklist

Collect and submit:
- [ ] All 5 Java source files (AvgTempBasic.java, etc.)
- [ ] All 5 output files (part-r-00000 from each question)
- [ ] All compilation and execution commands
- [ ] Output from Q5 showing both reducers
- [ ] Screenshot of web interfaces or `jps` output

---

## ✅ Summary

You now have a **complete Docker-based Hadoop environment** ready for MapReduce Lab 3:

✅ **Java 11** installed and configured  
✅ **Hadoop 3.3.4** in pseudo-distributed mode  
✅ **HDFS** for distributed storage  
✅ **YARN** for job scheduling  
✅ **SSH** configured for Hadoop communication  
✅ **Volume mounting** for easy file access from Windows  
✅ **Complete documentation** for setup and execution  

**Next Step**: Run `docker compose up -d` and start learning MapReduce!

---

## 📅 File Timestamps

- Setup files created: 2026-03-08
- Based on Hadoop 3.3.4
- Java 11 LTS
- Docker Compose v3.8

---

**Happy MapReducing! 🎉**
