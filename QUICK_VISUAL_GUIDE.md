# 🎯 Quick Visual Setup Guide

## Your Setup in 30 Seconds

```
┌─────────────────────────────────────────────────────────┐
│  1️⃣ RUN ONE COMMAND                                     │
│  ════════════════════════════════════════════════════   │
│  cd d:\MIU\BDT\Lab3                                    │
│  .\quick-start.bat                                     │
│                                                         │
│  OR if on Mac/Linux:                                    │
│  docker compose up -d                                  │
│  docker compose exec hadoop bash                       │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  2️⃣ INSIDE CONTAINER, RUN 2 COMMANDS                   │
│  ════════════════════════════════════════════════════   │
│  cd /workspace                                          │
│  chmod +x init-hadoop.sh && ./init-hadoop.sh           │
│  chmod +x terun.sh && ./terun.sh                       │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  3️⃣ DONE! ✅                                            │
│  ════════════════════════════════════════════════════   │
│  • Hadoop is running (5 processes)                      │
│  • All 5 MapReduce jobs completed                       │
│  • Results in /output_q1 to /output_q5                  │
│  • Java files in lab3_avg_temp/                         │
│  • Everything synced to Windows                         │
└─────────────────────────────────────────────────────────┘
```

---

## What Each File Does

### 🐳 Docker Files (Setup)
```
Dockerfile ─────→ Defines the container image
                   (Java 11, Hadoop 3.3.4, SSH)

docker-compose.yml → Orchestrates the container
                     (Ports, volumes, networking)

quick-start.bat ──→ Windows launcher
                    (One-click setup)
```

### ⚙️ Configuration Files (Hadoop Settings)
```
core-site.xml ───→ HDFS core config
                   (NameNode: localhost:9000)

hdfs-site.xml ───→ HDFS storage config
                   (Replication: 1)

mapred-site.xml ──→ MapReduce framework config
                    (Uses YARN)

yarn-site.xml ────→ YARN resource manager config
                    (Scheduler, allocation)
```

### 🚀 Execution Files (Run the Lab)
```
init-hadoop.sh ───→ Initializes Hadoop
                    (Formats NameNode, starts services)

terun.sh ────────→ Runs all 5 questions
                   (Compiles, builds JAR, executes)

NCDC-Weather.txt → Weather data input
                   (57,000+ weather observations)
```

### 📚 Documentation Files (Learn & Reference)
```
README.md ───────────→ Main overview (start here!)
SETUP_GUIDE.md ──────→ Quick 3-step setup
EXECUTION_GUIDE.md ──→ Detailed walkthrough
DOCKER_SETUP.md ─────→ Docker configuration
NCDC_FORMAT.md ──────→ Data format reference
TROUBLESHOOTING.md ──→ Problem solving
INDEX.md ────────────→ File navigation
COMPLETION_SUMMARY.md → This setup summary
```

---

## The 3-Minute Start

### Minute 1: Launch
```powershell
cd d:\MIU\BDT\Lab3
.\quick-start.bat
# (You're now in container bash)
```

### Minute 2: Initialize
```bash
cd /workspace
chmod +x init-hadoop.sh
./init-hadoop.sh
# (Wait for "Ready for MapReduce Lab 3!")
```

### Minute 3: Execute
```bash
chmod +x terun.sh
./terun.sh
# (Runs all 5 questions automatically)
```

**Result**: All MapReduce jobs completed, results in HDFS ✅

---

## File Location Map

### On Your Windows Computer
```
d:\MIU\BDT\Lab3\
├── Setup files (Dockerfile, docker-compose.yml)
├── Config files (*.xml)
├── Scripts (init-hadoop.sh, terun.sh)
├── Data (NCDC-Weather.txt)
└── Documentation (*.md files)
```

### In the Docker Container
```
/workspace/           ← Same as Windows d:\MIU\BDT\Lab3\
├── All Windows files synced here
└── New files created here visible on Windows

/opt/hadoop/          ← Hadoop installation
├── bin/              ← Hadoop executables
├── etc/hadoop/       ← Configuration files (copied from /workspace/*.xml)
├── logs/             ← Hadoop logs
└── share/            ← Libraries and documentation

/tmp/hadoop-*         ← HDFS data storage
```

---

## Important Web URLs

Once Hadoop starts (after `./init-hadoop.sh`):

```
📊 HDFS Storage
   http://localhost:15070
   └─ Check file system, browse /weather/, /output_q1, etc.

📈 Job Monitoring
   http://localhost:18088
   └─ Monitor running/completed MapReduce jobs

📋 Job History
   http://localhost:19888
   └─ View job logs and performance metrics
```

---

## Success Indicators

### ✅ Container is Running
```powershell
docker ps
# Should show: mapreduce-lab3 (or similar name) in CONTAINER ID list
```

### ✅ Hadoop is Initialized
```bash
jps
# Should show these 5 Java processes:
# NameNode
# DataNode
# ResourceManager
# NodeManager
# SecondaryNameNode
```

### ✅ Data is Uploaded
```bash
hdfs dfs -ls /weather/
# Should show: NCDC-Weather.txt
```

### ✅ Jobs are Complete
```bash
hdfs dfs -ls /output_q*
# Should show: /output_q1, /output_q2, /output_q3, /output_q4, /output_q5
```

### ✅ Results are Ready
```bash
hdfs dfs -cat /output_q1/part-r-00000
# Should show year and average temperature pairs
```

---

## Troubleshooting in 10 Seconds

### "Container won't start"
```powershell
docker compose logs
# Check error message, search in TROUBLESHOOTING.md
```

### "Hadoop won't start (jps shows nothing)"
```bash
./init-hadoop.sh
# Reinitialize Hadoop
```

### "Port already in use"
```powershell
# Kill the process or change port in docker-compose.yml
# Then restart: docker compose restart
```

### "Something else is broken"
→ Check [TROUBLESHOOTING.md](TROUBLESHOOTING.md) for your issue

---

## Documentation Reading Guide

### 🟢 If you have 5 minutes
→ Read [README.md](README.md)

### 🟡 If you have 10 minutes
→ Read [README.md](README.md) + [SETUP_GUIDE.md](SETUP_GUIDE.md)

### 🔴 If something went wrong
→ Check [TROUBLESHOOTING.md](TROUBLESHOOTING.md)

### 📚 If you want everything
→ Read all *.md files in order: README.md → SETUP_GUIDE.md → EXECUTION_GUIDE.md → others

---

## Lab Questions Visual

```
Question 1: Basic MapReduce
┌──────────────────────────────────────┐
│ Input: NCDC-Weather.txt              │
│ Processing: Average temp per year    │
│ Output: Year TAB AvgTemp             │
│ Example: 1950    8.6                 │
└──────────────────────────────────────┘

Question 2: With Combiner (Optimized)
┌──────────────────────────────────────┐
│ Same output as Q1                    │
│ But faster (combiner reduces data)   │
└──────────────────────────────────────┘

Question 3: In-Mapper Combining (Even faster)
┌──────────────────────────────────────┐
│ Same output as Q1                    │
│ But best performance (local combine) │
└──────────────────────────────────────┘

Question 4: Sorted Output (Descending)
┌──────────────────────────────────────┐
│ Output: Latest year first            │
│ Example: 2015    12.3                │
│          2014    12.1                │
│          ...                         │
│          1950    8.6                 │
└──────────────────────────────────────┘

Question 5: Custom Partitioner (2 Reducers)
┌──────────────────────────────────────┐
│ Output split across 2 files          │
│ Reducer 1: Years < 1930              │
│ Reducer 2: Years >= 1930             │
└──────────────────────────────────────┘
```

---

## Command Cheat Sheet

### Windows PowerShell
```powershell
docker compose up -d              # Start
docker compose exec hadoop bash   # Enter
docker compose down               # Stop
docker compose logs -f            # Logs
```

### Inside Container
```bash
jps                               # Check processes
./init-hadoop.sh                  # Initialize
./terun.sh                        # Run lab
hdfs dfs -ls /weather/            # Check data
hdfs dfs -cat /output_q1/*        # View results
```

---

## File Relationships

```
Dockerfile ──→ docker-compose.yml ──→ Builds container
   ↓
   Contains: Java 11, Hadoop 3.3.4, SSH
   
Core-site.xml ──→ init-hadoop.sh ──→ Configures Hadoop
Hdfs-site.xml ──┘  (copies files)     (starts services)
Mapred-site.xml
Yarn-site.xml

NCDC-Weather.txt ──→ terun.sh ──→ AvgTempBasic.java
                    (uploads)    (compiles)
                                    ↓
                            AvgTempLab3.jar
                                    ↓
                            Runs MapReduce jobs
                                    ↓
                            Results in /output_q*
```

---

## One-Page Reference

| What | Where | When |
|------|-------|------|
| Overview | README.md | Before starting |
| Quick setup | SETUP_GUIDE.md | Ready to begin |
| Detailed steps | EXECUTION_GUIDE.md | During execution |
| Problems? | TROUBLESHOOTING.md | If something breaks |
| Data format? | NCDC_FORMAT.md | Need to understand data |
| Docker? | DOCKER_SETUP.md | Container questions |
| Navigation | INDEX.md | Lost and need direction |

---

## Quick Start Comparison

### Easiest (Windows)
```powershell
.\quick-start.bat
# Automates everything!
```

### Most Control (Docker Compose)
```powershell
docker compose up -d
docker compose exec hadoop bash
# See what's happening
```

### Most Flexibility (Docker CLI)
```powershell
docker build -t mapreduce-lab3 .
docker run -it -v ... <options>
# Full control
```

---

## Expected Timeline

```
0:00  Start (\quick-start.bat or docker compose up -d)
0:30  Container ready, entering bash
0:35  Initialize Hadoop (./init-hadoop.sh)
2:00  Hadoop fully started (5 processes running)
2:05  Run lab (./terun.sh)
10:00 All jobs complete, results showing
10:30 Results copied to Windows, ready for submission
```

---

## Post-Execution Checklist

After running the lab:

- [ ] All 5 MapReduce jobs completed
- [ ] Results in `/output_q1` through `/output_q5`
- [ ] Java source files in `lab3_avg_temp/`
- [ ] JAR file created (`AvgTempLab3.jar`)
- [ ] All class files compiled (*.class)
- [ ] Ready to collect for submission

---

## Files Ready for Submission

After running `./terun.sh`, collect:

```
From d:\MIU\BDT\Lab3\lab3_avg_temp\:
├── AvgTempBasic.java
├── AvgTempCombiner.java
├── AvgTempInMapper.java
├── YearWritable.java
├── YearPartitioner.java
├── SumCountWritable.java
├── part-r-00000 (Q1-Q4 outputs)
├── part-r-00001 (Q5 reducer 2)
└── COMMANDS.txt (all execution commands)
```

---

**🚀 Ready? Start with: `cd d:\MIU\BDT\Lab3 && .\quick-start.bat`**

---

*Setup complete on 2026-03-08*
