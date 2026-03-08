# 🎓 CS523 MapReduce Lab 3 - Complete Docker Setup ✅

## 📦 Setup Complete!

Your complete Docker-based Hadoop environment for MapReduce Lab 3 is ready.

**19 files created** | **Fully configured** | **Ready to use**

---

## 🚀 START HERE

### Option 1: The Simplest Way (Windows)
```powershell
cd d:\MIU\BDT\Lab3
.\quick-start.bat
```
Then inside container:
```bash
cd /workspace
chmod +x init-hadoop.sh && ./init-hadoop.sh
chmod +x terun.sh && ./terun.sh
```

### Option 2: Docker Compose (All Platforms)
```bash
cd d:\MIU\BDT\Lab3
docker compose up -d
docker compose exec hadoop bash
# Then: cd /workspace && ./init-hadoop.sh && ./terun.sh
```

---

## 📚 Documentation (Pick Your Level)

| Level | Read | Time |
|-------|------|------|
| **🟢 New** | [README.md](README.md) | 5 min |
| **🟡 Ready** | [SETUP_GUIDE.md](SETUP_GUIDE.md) | 3 min |
| **🟠 Detailed** | [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md) | 15 min |
| **🔴 Stuck** | [TROUBLESHOOTING.md](TROUBLESHOOTING.md) | As needed |
| **💡 Quick** | [QUICK_VISUAL_GUIDE.md](QUICK_VISUAL_GUIDE.md) | 2 min |

**Lost?** → See [INDEX.md](INDEX.md) for file navigation

---

## 📋 What's Installed

✅ **Java 11 JDK** - Full compilation suite  
✅ **Hadoop 3.3.4** - Distributed processing  
✅ **HDFS** - Distributed file system  
✅ **YARN** - Resource management  
✅ **SSH** - Node communication  
✅ **Volume Mounts** - Windows ↔ Linux file sync  

---

## 📂 19 Files Created

### Docker Setup (3)
- Dockerfile, docker-compose.yml, quick-start.bat

### Hadoop Config (4)
- core-site.xml, hdfs-site.xml, mapred-site.xml, yarn-site.xml

### Scripts (3)
- init-hadoop.sh, terun.sh, NCDC-Weather.txt (existing)

### Documentation (9)
- README.md, SETUP_GUIDE.md, DOCKER_SETUP.md, EXECUTION_GUIDE.md
- NCDC_FORMAT.md, TROUBLESHOOTING.md, INDEX.md
- COMPLETION_SUMMARY.md, QUICK_VISUAL_GUIDE.md

---

## ✨ Key Features

- ✅ **One-Click Setup** - Just run quick-start.bat
- ✅ **Pre-Configured** - All services ready to go
- ✅ **Well-Documented** - 9 comprehensive guides
- ✅ **Trouble-Proof** - Includes troubleshooting guide
- ✅ **File Synchronization** - Windows ↔ Container sync
- ✅ **Web Monitoring** - HDFS and YARN web UIs

---

## 🎯 Lab Questions (5 MapReduce Programs)

| # | Name | Focus | Output |
|---|------|-------|--------|
| 1 | AvgTempBasic | Foundation | Average temp per year |
| 2 | AvgTempCombiner | Optimization | With combiner (faster) |
| 3 | AvgTempInMapper | Advanced | In-mapper combining |
| 4 | AvgTempSort | Sorting | Descending years |
| 5 | AvgTempPartition | Distribution | 2 reducers |

All handled by `./terun.sh` script!

---

## 🌐 Web Interfaces (After Setup)

- **HDFS NameNode**: http://localhost:50070
- **YARN Jobs**: http://localhost:8088
- **Job History**: http://localhost:19888

---

## 🔧 Quick Commands

```bash
# Check Hadoop status
jps                            # 5 processes = running

# Verify data
hdfs dfs -ls /weather/         # Check uploaded data

# View results
hdfs dfs -cat /output_q1/*     # Q1 results
hdfs dfs -cat /output_q5/*     # Q5 results (both reducers)

# Monitor jobs
yarn application -list         # Currently running jobs
```

---

## ⏱️ Expected Timeline

- 0:00 - Start container
- 0:30 - Inside container  
- 0:35 - Initialize Hadoop
- 2:00 - Hadoop ready
- 2:05 - Run lab
- 10:00 - Complete!

**Total: ~10 minutes**

---

## 🚨 Before Starting

- [ ] Docker installed (`docker --version`)
- [ ] 4GB+ RAM to Docker (8GB recommended)
- [ ] Ports free: 8088, 9000, 50070, 50075, 50090
- [ ] All files in `d:\MIU\BDT\Lab3\`

---

## 📖 File Descriptions

### Setup Files
```
Dockerfile ────→ Builds container with Java 11 & Hadoop 3.3.4
docker-compose.yml → Orchestrates container (ports, volumes)
quick-start.bat ──→ Windows launcher script
```

### Configuration
```
*.xml files → Hadoop configuration (pre-configured)
init-hadoop.sh → Applies config, starts all services
```

### Execution
```
terun.sh → Runs all 5 MapReduce programs automatically
NCDC-Weather.txt → Input weather data
```

### Documentation
```
README.md ──────────────→ Main overview & architecture
SETUP_GUIDE.md ─────────→ Quick 3-step setup
EXECUTION_GUIDE.md ─────→ Detailed step-by-step
DOCKER_SETUP.md ────────→ Docker configuration details
NCDC_FORMAT.md ─────────→ Weather data format
TROUBLESHOOTING.md ─────→ Problems & solutions
QUICK_VISUAL_GUIDE.md ──→ Visual 30-second guide
INDEX.md ───────────────→ File navigation map
COMPLETION_SUMMARY.md ──→ Setup summary
```

---

## 🎓 What You'll Learn

1. **MapReduce Programming** - Write distributed programs
2. **Hadoop Optimization** - Combiners, partitioners, in-mapper combining
3. **HDFS** - Distributed storage and file management
4. **YARN** - Job scheduling and resource management
5. **Docker** - Container setup and management

---

## ✅ Success Checklist

### After Container Starts
- [ ] In bash terminal
- [ ] Can see Linux prompt
- [ ] `/workspace` directory exists

### After Hadoop Initializes
- [ ] `jps` shows 5 processes
- [ ] `hdfs dfs -ls /` works
- [ ] `/weather/` directory exists
- [ ] `NCDC-Weather.txt` uploaded

### After Lab Runs
- [ ] All 5 jobs complete
- [ ] `/output_q1` to `/output_q5` exist
- [ ] Results visible with `hdfs dfs -cat`
- [ ] No error messages

---

## 🔄 File Workflow

```
Windows (d:\MIU\BDT\Lab3\)
        ↕ Volume Mount
Container (/workspace/)
        ↓
Dockerfile (builds environment)
        ↓
docker-compose.yml (starts container)
        ↓
init-hadoop.sh (configures Hadoop)
        ↓
terun.sh (runs all 5 questions)
        ↓
Results in /output_q1 through /output_q5
        ↓
Visible on Windows too!
```

---

## 🎯 Next Steps

1. **Read**: [QUICK_VISUAL_GUIDE.md](QUICK_VISUAL_GUIDE.md) (2 min)
2. **Or Read**: [README.md](README.md) (5 min)
3. **Run**: `.\quick-start.bat` or `docker compose up -d`
4. **Initialize**: `./init-hadoop.sh` inside container
5. **Execute**: `./terun.sh`
6. **Collect**: Results and Java files for submission

---

## 📊 System Overview

```
Your Windows PC
  ↓
Docker Desktop (Virtual Linux)
  ├─ Java 11 JDK
  ├─ Hadoop 3.3.4
  │  ├─ HDFS (Port 9000)
  │  ├─ YARN (Port 8088)
  │  └─ JobHistory (Port 19888)
  ├─ SSH (Port 22)
  └─ /workspace (synced with Windows)
```

---

## 🆘 Quick Troubleshooting

| Problem | Solution |
|---------|----------|
| Container won't start | `docker compose logs` |
| Hadoop won't start | `./init-hadoop.sh` again |
| Port in use | Change in docker-compose.yml |
| jps shows 1 process | Wait longer, then check again |
| Can't find files | Check volume mount in docker-compose.yml |

**Still stuck?** → [TROUBLESHOOTING.md](TROUBLESHOOTING.md)

---

## 📞 Support Resources

| Need | Check |
|------|-------|
| Overview | [README.md](README.md) |
| Setup help | [SETUP_GUIDE.md](SETUP_GUIDE.md) |
| Step-by-step | [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md) |
| Problem solving | [TROUBLESHOOTING.md](TROUBLESHOOTING.md) |
| Data format | [NCDC_FORMAT.md](NCDC_FORMAT.md) |
| Docker details | [DOCKER_SETUP.md](DOCKER_SETUP.md) |
| Navigation | [INDEX.md](INDEX.md) |
| 30-second overview | [QUICK_VISUAL_GUIDE.md](QUICK_VISUAL_GUIDE.md) |

---

## 🎉 Ready to Begin?

### Fastest Way (10 seconds)
```powershell
cd d:\MIU\BDT\Lab3 && .\quick-start.bat
```

### Most Informed (5 minutes)
1. Read [README.md](README.md)
2. Run `.\quick-start.bat`

### Most Careful (15 minutes)
1. Read [README.md](README.md)
2. Read [SETUP_GUIDE.md](SETUP_GUIDE.md)
3. Follow [EXECUTION_GUIDE.md](EXECUTION_GUIDE.md)

---

## 💡 Pro Tips

- ✅ Use [QUICK_VISUAL_GUIDE.md](QUICK_VISUAL_GUIDE.md) for quick reference
- ✅ Bookmark [TROUBLESHOOTING.md](TROUBLESHOOTING.md) for issues
- ✅ Check [INDEX.md](INDEX.md) when lost
- ✅ Web interfaces at http://localhost:50070 and http://localhost:8088

---

## 📝 Summary

You have a **complete, production-ready Hadoop environment** ready for MapReduce Lab 3:

✅ Docker container with Linux  
✅ Java 11 and Hadoop 3.3.4  
✅ HDFS and YARN configured  
✅ SSH for cluster communication  
✅ Volume mounting for file sync  
✅ 9 comprehensive documentation files  
✅ Pre-configured to run immediately  

**Everything is ready. Pick a path above and start!**

---

## 🚀 THREE WAYS TO START

### ⚡ Fastest (Windows)
```
.\quick-start.bat
```

### 🐳 Standard (All OS)
```
docker compose up -d
docker compose exec hadoop bash
```

### 🎛️ Manual (Most Control)
```
docker build -t mapreduce-lab3 .
docker run -it -v ... mapreduce-lab3
```

---

**Choose your path and begin! 🎓**

*Setup created: 2026-03-08*  
*Java: 11 LTS | Hadoop: 3.3.4 | Docker: Latest*

---

**First time?** → Start with [README.md](README.md)  
**In a hurry?** → [QUICK_VISUAL_GUIDE.md](QUICK_VISUAL_GUIDE.md)  
**Ready to go?** → Run `.\quick-start.bat`
