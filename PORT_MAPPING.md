# 🔗 Port Mapping Reference

## Port Remapping to Avoid Conflicts

Due to Windows firewall and port availability restrictions, all Hadoop ports have been remapped to higher port numbers.

### Port Mapping Table

| Service | Inside Container | Host Machine | Usage |
|---------|------------------|--------------|-------|
| **YARN ResourceManager** | 8088 | **18088** | Monitor MapReduce jobs |
| **HDFS NameNode** | 9000 | **19000** | HDFS data transfer |
| **HDFS NameNode Web UI** | 50070 | **15070** | Browse HDFS files |
| **HDFS DataNode Web UI** | 50075 | **15075** | DataNode status |
| **HDFS Secondary NameNode** | 50090 | **15090** | Checkpoint operations |
| **Job History Server** | 19888 | **19888** | View completed jobs |
| **SSH** | 22 | **2222** | Container shell access |

---

## 🌐 Web Interface Access

### From Your Windows Browser

```
HDFS NameNode
  → http://localhost:15070

YARN ResourceManager Dashboard
  → http://localhost:18088

Job History Server
  → http://localhost:19888
```

---

## 📝 Configuration Files Updated

- `docker-compose.yml` - All port mappings configured
- `quick-start.bat` - Displays port mappings on startup
- `README.md` - Updated with new ports
- `DOCKER_SETUP.md` - Updated with new ports
- `QUICK_VISUAL_GUIDE.md` - Updated with new ports

---

## ⚠️ Why Remapping Was Needed

Windows firewall and port restrictions prevent binding to many standard ports:
- Ports < 1024 often restricted to system use
- Ports 50000-50100 frequently in use
- Some ports restricted by antivirus/security software

**Solution**: Map to higher port numbers (15000-19999) that are typically available.

---

## 🧪 Testing Port Availability

If you still get port errors, check which ports are in use:

```powershell
# Check if port 18088 is available
netstat -ano | findstr :18088

# If a process is using it, note the PID and stop it
taskkill /PID <PID> /F
```

---

## 🔧 If Ports Still Conflict

If you get errors about ports still being in use:

1. **Stop Docker container:**
   ```powershell
   docker compose down
   ```

2. **Edit docker-compose.yml** and change ports to higher numbers:
   ```yaml
   ports:
     - "28088:8088"   # Try 28088 instead of 18088
     - "29000:9000"   # Try 29000 instead of 19000
     # etc.
   ```

3. **Restart:**
   ```powershell
   docker compose up -d
   docker compose exec hadoop bash
   ```

---

## 🔄 Container to Host Communication

### Example: Hadoop Commands Inside Container
```bash
# Inside container, Hadoop uses standard ports
hdfs dfs -ls /                # Uses port 9000 internally
```

### Example: Accessing from Windows
```powershell
# From Windows, you access remapped ports
# Browser: http://localhost:15070  (maps to container 50070)
```

---

## 📋 Reference for Developers

If you modify Hadoop configuration files, remember:
- **Internal ports** (container) stay the same
- **External ports** (Windows) are remapped via `docker-compose.yml`
- No changes needed to Hadoop XML files
- All MapReduce operations work unchanged

---

## ✅ Verification

After container starts, verify ports are working:

```powershell
# Check if ports are listening
netstat -ano | findstr "18088\|19000\|15070"

# Or use curl from PowerShell
curl http://localhost:15070

# Check Docker logs
docker compose logs
```

---

**All ports are now configured to avoid conflicts! 🎉**
