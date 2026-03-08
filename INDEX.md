# 📑 Complete File Index & Navigation Guide

## 🎯 Start Here!

**If you're new:** Start with [README.md](README.md) for overview  
**If you want quick setup:** Use [SETUP_GUIDE.md](SETUP_GUIDE.md)  
**If you're ready to execute:** Follow [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md)  
**If something goes wrong:** Check [TROUBLESHOOTING.md](TROUBLESHOOTING.md)

---

## 📂 File Organization

### 🐳 Docker Files (Container Setup)
```
Dockerfile             - Container image definition with Java 11, Hadoop 3.3.4, SSH
docker-compose.yml     - Orchestration file with volume mounts and port mappings
quick-start.bat        - Windows batch script for one-click startup
```

### ⚙️ Hadoop Configuration Files
```
core-site.xml         - HDFS core configuration (NameNode address: localhost:9000)
hdfs-site.xml         - HDFS settings (replication=1, namenode/datanode directories)
mapred-site.xml       - MapReduce framework configuration (uses YARN)
yarn-site.xml         - YARN resource manager configuration
```

### 🚀 Execution & Data Files
```
init-hadoop.sh        - Initialization script (formats NameNode, starts all services)
terun.sh              - Test runner script (compiles all Java files, runs all 5 questions)
NCDC-Weather.txt      - Input dataset (National Climatic Data Center weather observations)
```

### 📚 Documentation Files

#### Quick Start Documents
| File | Purpose | Read Time |
|------|---------|-----------|
| [README.md](README.md) | **Main overview** - Architecture, quick start, expected output | 5 min |
| [SETUP_GUIDE.md](SETUP_GUIDE.md) | **Quick setup guide** - System requirements, 3 startup methods | 3 min |
| [quick-start.bat](quick-start.bat) | **One-click startup** - Windows batch file | instant |

#### Detailed Guides
| File | Purpose | Read Time |
|------|---------|-----------|
| [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md) | **Step-by-step execution** - Complete workflow with all commands | 15 min |
| [DOCKER_SETUP.md](DOCKER_SETUP.md) | **Docker details** - Configuration, troubleshooting, management | 10 min |
| [NCDC_FORMAT.md](NCDC_FORMAT.md) | **Data format reference** - Weather data parsing, examples | 5 min |

#### Emergency Reference
| File | Purpose | Use When |
|------|---------|----------|
| [TROUBLESHOOTING.md](TROUBLESHOOTING.md) | **Problem solver** - Common issues, solutions, quick commands | Something breaks |

### 📋 Directory Structure After Setup
```
d:\MIU\BDT\Lab3\
├── Core Files (you are here)
│   ├── Docker configuration (3 files)
│   ├── Hadoop configuration (4 XML files)
│   ├── Scripts (2 shell scripts + 1 batch)
│   ├── Dataset (1 file)
│   └── Documentation (8 markdown files)
│
└── lab3_avg_temp/ (created during execution)
    ├── Java source files (6 files)
    ├── Compiled classes (6+ .class files)
    ├── JAR file (1 file)
    └── Output directories (5 directories)
```

---

## 🚦 Navigation by Task

### "I'm starting from scratch"
1. Read: [README.md](README.md) - 5 minutes
2. Review: [SETUP_GUIDE.md](SETUP_GUIDE.md) - 3 minutes
3. Execute: [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md) - Follow steps
4. Quick reference: [TROUBLESHOOTING.md](TROUBLESHOOTING.md)

### "I just want to run it"
```powershell
cd d:\MIU\BDT\Lab3
.\quick-start.bat  # Inside container: ./init-hadoop.sh then ./terun.sh
```

### "I want to understand the lab questions"
1. Read: [NCDC_FORMAT.md](NCDC_FORMAT.md) - Understand data format
2. Review: [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md) - See all commands
3. Look at: [terun.sh](terun.sh) - See how each question is run

### "Something went wrong"
1. Check: [TROUBLESHOOTING.md](TROUBLESHOOTING.md)
2. Search for your issue (e.g., "port already in use")
3. Follow the solution
4. If not there, check: [DOCKER_SETUP.md](DOCKER_SETUP.md) - Docker specifics
5. Or: [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md) - Detailed steps

### "I want detailed Docker info"
Read: [DOCKER_SETUP.md](DOCKER_SETUP.md)

### "I need to modify configuration"
1. Reference: [DOCKER_SETUP.md](DOCKER_SETUP.md) - Configuration section
2. Modify: XML files in current directory
3. Restart: Inside container run `./init-hadoop.sh`

---

## 📊 Content Map

```
YOUR JOURNEY
    │
    ├─→ README.md ..................... Overview & Architecture
    │       │
    │       ├─→ Need quick start? → SETUP_GUIDE.md
    │       │
    │       ├─→ Need detailed steps? → EXECUTION_GUIDE.md
    │       │
    │       ├─→ Need commands? → TROUBLESHOOTING.md
    │       │
    │       └─→ Need to understand data? → NCDC_FORMAT.md
    │
    ├─→ Want to start NOW?
    │       │
    │       ├─→ Windows? → Run quick-start.bat
    │       │
    │       ├─→ Linux/Mac? → docker compose up -d
    │       │
    │       └─→ Then: ./init-hadoop.sh then ./terun.sh
    │
    ├─→ Need Docker details?
    │       │
    │       ├─→ How to configure? → DOCKER_SETUP.md
    │       │
    │       ├─→ How to manage? → DOCKER_SETUP.md
    │       │
    │       └─→ What went wrong? → TROUBLESHOOTING.md
    │
    └─→ Something broken?
            │
            └─→ TROUBLESHOOTING.md
                    ├─→ Can't find solution? → Check DOCKER_SETUP.md
                    ├─→ Need Docker help? → DOCKER_SETUP.md
                    └─→ Need data help? → NCDC_FORMAT.md
```

---

## 📝 Files by Purpose

### For Setup
- Dockerfile - Build environment
- docker-compose.yml - Orchestrate container
- quick-start.bat - One-click start

### For Configuration
- core-site.xml
- hdfs-site.xml
- mapred-site.xml
- yarn-site.xml
- init-hadoop.sh - Apply configs and start services

### For Execution
- terun.sh - Run all 5 questions
- NCDC-Weather.txt - Input data

### For Learning
- README.md - Overview
- SETUP_GUIDE.md - Quick start
- EXECUTION_GUIDE.md - Detailed steps
- DOCKER_SETUP.md - Docker details
- NCDC_FORMAT.md - Data format
- TROUBLESHOOTING.md - Problem solving

---

## 🎓 Lab Question Reference

| Q | Topic | Files to Create | Main Commands |
|---|-------|-----------------|----------------|
| 1 | Basic MapReduce | AvgTempBasic.java | `javac` → `jar` → `hadoop jar` |
| 2 | With Combiner | AvgTempCombiner.java + SumCountWritable.java | Same as Q1 |
| 3 | In-Mapper | AvgTempInMapper.java | Same pattern |
| 4 | Custom Sort | YearWritable.java (extends WritableComparable) | Same pattern |
| 5 | Partitioner | YearPartitioner.java + 2 reducers | Same pattern |

---

## 🔧 Configuration Quick Links

### HDFS (core-site.xml)
```
NameNode: hdfs://localhost:9000
```

### MapReduce (mapred-site.xml)
```
Framework: YARN
JobHistory: localhost:10020
```

### YARN (yarn-site.xml)
```
ResourceManager: localhost:8088 (web UI)
NodeManager: localhost:8042
```

### Data (init-hadoop.sh)
```
Replication: 1 (single node)
NameNode dir: /tmp/hadoop-namenode
DataNode dir: /tmp/hadoop-datanode
```

---

## 🌐 Web Services

Once running:
- http://localhost:50070 - HDFS NameNode UI (check file system)
- http://localhost:8088 - YARN ResourceManager (check jobs)
- http://localhost:19888 - Job History (check past jobs)

---

## ⚡ Command Categories

### Container Management
**Where**: Windows PowerShell  
**Files**: docker-compose.yml, quick-start.bat  
**Commands**: `docker compose up -d`, `docker compose exec hadoop bash`

### Hadoop Operations
**Where**: Inside container bash  
**Files**: init-hadoop.sh, terun.sh  
**Commands**: `jps`, `hdfs dfs`, `hadoop jar`, `yarn`

### File Editing
**Where**: Windows editor (VS Code, etc.)  
**Files**: *.xml, *.java, *.sh  
**Note**: Changes to XML files require `./init-hadoop.sh` to apply

---

## 📌 Key Concepts

### Volume Mount
- **Host**: d:\MIU\BDT\Lab3
- **Container**: /workspace
- **Benefit**: Edit files on Windows, execute in Linux container

### Pseudo-Distributed Mode
- **NameNode + DataNode**: Same machine (localhost)
- **Replication factor**: 1 (single node)
- **HDFS port**: 9000
- **Use case**: Development and testing

### MapReduce Jobs
- **Input**: HDFS path /weather/
- **Output**: HDFS path /output_qN/
- **Format**: Year<TAB>AvgTemperature

---

## 🚀 Typical Workflow Timeline

```
0 min:  Double-click quick-start.bat (or docker compose up -d)
1 min:  Container starts, you're in bash
2 min:  Run ./init-hadoop.sh
5 min:  Hadoop fully initialized (5 processes running)
6 min:  Run ./terun.sh
10 min: All questions completed, results displayed
11 min: Copy results to Windows if needed
        Results already available in d:\MIU\BDT\Lab3\lab3_avg_temp\
```

---

## 📞 Need Help?

### For specific problems
→ Search in [TROUBLESHOOTING.md](TROUBLESHOOTING.md)

### For Docker issues
→ Check [DOCKER_SETUP.md](DOCKER_SETUP.md)

### For execution steps
→ Follow [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md)

### For data format questions
→ Read [NCDC_FORMAT.md](NCDC_FORMAT.md)

### For overview
→ Start with [README.md](README.md)

---

## ✅ Self-Check Checklist

### Before Starting
- [ ] Docker installed (`docker --version` works)
- [ ] 4GB+ RAM allocated to Docker
- [ ] Ports 8088, 9000, 50070 free
- [ ] All files present in d:\MIU\BDT\Lab3\

### After Setup
- [ ] Container running (`docker ps` shows container)
- [ ] Can enter container (`docker compose exec hadoop bash` works)
- [ ] Hadoop initialized (jps shows 5 processes)
- [ ] HDFS accessible (`hdfs dfs -ls /` works)

### After Running Lab
- [ ] All 5 jobs completed
- [ ] Results in /output_q1 through /output_q5
- [ ] Java files in lab3_avg_temp/ directory

---

## 📚 Information Hierarchy

```
README.md (BROADEST - Everything at glance)
    ↓
SETUP_GUIDE.md (Quick path to working system)
    ↓
EXECUTION_GUIDE.md (Detailed steps with all commands)
    ├→ NCDC_FORMAT.md (Data format details)
    ├→ DOCKER_SETUP.md (Docker-specific info)
    └→ TROUBLESHOOTING.md (Problem solutions)

NARROWEST - Specific issues and solutions
```

---

## 🎯 Success Metrics

✅ **Setup Success**: `docker compose exec hadoop bash` works  
✅ **Hadoop Success**: `jps` shows 5 processes  
✅ **Lab Success**: `./terun.sh` completes without errors  
✅ **Results Success**: Output files appear in /output_q1 through /output_q5  

---

**Happy Learning! 📚 Start with README.md or quick-start.bat** 🚀
