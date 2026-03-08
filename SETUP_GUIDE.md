# CS523 MapReduce Lab 3 - Docker Container Setup

## Overview
This setup provides a complete Docker environment for running the CS523 MapReduce Lab 3 with:
- **Java 11 JDK** for compilation
- **Hadoop 3.3.4** in pseudo-distributed mode
- **SSH** configured for Hadoop communication
- Volume mounting for easy file access from Windows host

## Quick Setup (3 Steps)

### 1. Build and Start Container
```powershell
cd d:\MIU\BDT\Lab3
docker compose up -d
```

### 2. Enter Container and Initialize Hadoop
```powershell
docker compose exec hadoop /bin/bash
```

Inside the container:
```bash
cd /workspace
chmod +x init-hadoop.sh
./init-hadoop.sh
```

### 3. Run Lab Tests
```bash
chmod +x terun.sh
./terun.sh
```

## What's Installed

### Java Development
- OpenJDK 11
- Full JDK with compilation tools

### Hadoop Ecosystem
- Hadoop 3.3.4
- HDFS (Hadoop Distributed File System)
- YARN (Yet Another Resource Negotiator)
- MapReduce Framework

### System Tools
- SSH (for Hadoop cluster communication)
- Git, wget, curl
- Build tools for Java compilation

## Directory Structure

```
d:\MIU\BDT\Lab3\
├── Dockerfile              # Container image definition
├── docker-compose.yml      # Docker Compose configuration
├── DOCKER_SETUP.md         # Detailed setup guide
├── SETUP_GUIDE.md          # This file
├── init-hadoop.sh          # Hadoop initialization script
├── core-site.xml           # Hadoop core configuration
├── hdfs-site.xml           # HDFS configuration
├── mapred-site.xml         # MapReduce configuration
├── yarn-site.xml           # YARN configuration
├── terun.sh                # Lab test execution script
├── NCDC-Weather.txt        # Input dataset
└── lab3_avg_temp/          # Output directory (created after first run)
    ├── AvgTempBasic.java   # Q1: Basic MapReduce
    ├── AvgTempCombiner.java # Q2: With Combiner
    ├── AvgTempInMapper.java # Q3: In-Mapper Combining
    ├── YearWritable.java    # Custom Writable class
    ├── YearPartitioner.java # Q5: Custom Partitioner
    └── SumCountWritable.java # Helper class for combining
```

## Lab Questions

### Q1: Basic MapReduce
Calculate average temperature per year without optimizations.
```bash
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1
```

### Q2: MapReduce with Combiner
Add custom combiner for efficiency (combines results before reducer).

### Q3: In-Mapper Combining
Implement combining logic inside mapper for better performance.

### Q4: Custom Sorting
Sort output by year in descending order (latest first).

### Q5: Custom Partitioner
Use 2 reducers: Reducer 1 for years < 1930, Reducer 2 for years ≥ 1930.

## Hadoop Commands Reference

### HDFS Operations
```bash
# List contents
hdfs dfs -ls /

# Create directory
hdfs dfs -mkdir /weather

# Upload file
hdfs dfs -put NCDC-Weather.txt /weather/

# View file
hdfs dfs -cat /weather/part-r-00000

# Delete
hdfs dfs -rm -r /output_q1
```

### Java Compilation
```bash
cd /workspace/lab3_avg_temp
javac -classpath $(hadoop classpath) -d . AvgTempBasic.java
```

### JAR Creation
```bash
jar -cvf AvgTempLab3.jar *.class
```

### Job Submission
```bash
hadoop jar AvgTempLab3.jar AvgTempBasic /weather /output_q1
```

## Monitoring

### Check Hadoop Status
```bash
# View running Java processes
jps

# HDFS status
hdfs dfsadmin -report

# YARN applications
yarn application -list
```

### Web Interfaces (from Windows browser)
- HDFS: http://localhost:50070
- YARN: http://localhost:8088
- Job History: http://localhost:19888

## Docker Management

### View Running Containers
```powershell
docker ps
```

### View Container Logs
```powershell
docker compose logs -f
```

### Stop Container
```powershell
docker compose down
```

### Restart Container
```powershell
docker compose restart
docker compose exec hadoop /bin/bash
```

### Remove Container and Image
```powershell
docker compose down
docker rmi mapreduce-lab3:latest
```

## Troubleshooting

### Problem: "Cannot find JAVA_HOME"
**Solution:** JAVA_HOME is set automatically. Check with:
```bash
echo $JAVA_HOME
java -version
```

### Problem: "Permission denied" on scripts
**Solution:** Make scripts executable:
```bash
chmod +x *.sh
```

### Problem: HDFS startup failure
**Solution:** Check logs and reformat:
```bash
hdfs namenode -format -force
./init-hadoop.sh
```

### Problem: Container won't start
**Solution:**
```powershell
# Rebuild
docker compose down
docker compose up -d --build

# Or check logs
docker compose logs
```

## Important Notes

1. **Data Persistence**: Files created in `/workspace` persist on your Windows drive
2. **First Run**: initialization takes ~1-2 minutes
3. **Ports**: Ensure ports 8088, 9000, 50070 are not in use on your system
4. **SSH Key**: Pre-generated for Hadoop communication
5. **Replication Factor**: Set to 1 (single node pseudo-distributed mode)

## Performance Tips

1. Allocate sufficient Docker resources (memory, CPU)
2. For large datasets, increase `HADOOP_HEAPSIZE` if needed
3. Monitor container resources: `docker stats mapreduce-lab3`

## Support

Refer to [DOCKER_SETUP.md](DOCKER_SETUP.md) for more detailed information and advanced configurations.

---

**Ready to start?** Run: `docker compose up -d` then `docker compose exec hadoop /bin/bash`
