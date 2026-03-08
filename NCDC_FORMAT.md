# NCDC Weather Data Format Reference

## Dataset Information

The input file `NCDC-Weather.txt` contains weather data from the National Climatic Data Center (NCDC) in a fixed-width format. Each line is a complete record with no delimiters between fields.

## Field Descriptions

For the MapReduce lab, we focus on:

### Year (Date Field)
- **Position**: Characters 15-18 (substring indices)
- **Format**: YYYYMMDD (observation date)
- **Example**: 19500101 (January 1, 1950)
- **Extraction**: Use substring(0, 4) or similar to get the year (1950)

### Temperature (Air Temperature)
- **Position**: Characters 87-92
- **Format**: Signed integer with decimal point implied
- **Scale**: Degrees Celsius × 10 (divide by 10 to get actual temperature)
- **Example**: -0128 means -12.8°C (stored as integer -128)
- **Quality Code**: Character 93 (1, 4, 5, 9 = good quality; others = suspect)

## Sample Record Structure

```
0043011990999991950051518004+68750+023550FM12+038299999V0203201N00261220001CN9999999N9-00111+99999999999
```

### Breakdown:
- **0-4** (5 chars): Station ID prefix
- **5-10** (6 chars): USAF Station ID
- **10-15** (5 chars): WBAN Station ID
- **15-23** (8 chars): Date YYYYMMDD (HERE: 19500515)
- **23-27** (4 chars): Time HHMM
- **87-92** (5 chars): Temperature × 10 (HERE: -00111 = -1.1°C)
- **92-93** (1 char): Temperature quality code

## Java Parsing Example

```java
// Extract year
String line = "0043011990999991950051518004+68750+023550FM12+038299999V0203201N00261220001CN9999999N9-00111+99999999999";
int year = Integer.parseInt(line.substring(15, 19));  // Result: 1950

// Extract temperature
int tempRaw = Integer.parseInt(line.substring(87, 92));
double temp = tempRaw / 10.0;  // Convert from tenths of degree to actual degree

// Check quality code
char quality = line.charAt(92);
if (quality == '1' || quality == '4' || quality == '5' || quality == '9') {
    // Good quality data
}
```

## Data Statistics

The NCDC-Weather.txt file contains:
- Weather observations from multiple decades
- Multiple readings per day per weather station
- Mixed quality data (some readings marked as suspect)
- Temperature range: typically -50°C to +50°C (stored as -500 to 5000)

## MapReduce Task

Your MapReduce program should:

1. **Mapper**: 
   - Read each line
   - Extract year and temperature
   - Filter good quality readings (optional but recommended)
   - Emit: `<year, temperature>`

2. **Reducer**:
   - Receive all temperatures for each year
   - Calculate average: sum / count
   - Emit: `<year, average_temperature>`

3. **Combiner** (for optimization):
   - Combine partial results to reduce data shuffling
   - Must preserve sum and count information

## Python Script to Verify Data

```bash
# Inside container, create a verification script
cat > /workspace/verify_data.py << 'EOF'
#!/usr/bin/env python3
import sys

count = 0
year_temps = {}

with open('/workspace/NCDC-Weather.txt', 'r') as f:
    for line in f:
        try:
            if len(line) < 93:
                continue
            
            year = int(line[15:19])
            temp_raw = int(line[87:92])
            quality = line[92]
            temp = temp_raw / 10.0
            
            if quality in '14589':  # Good quality
                if year not in year_temps:
                    year_temps[year] = []
                year_temps[year].append(temp)
                count += 1
        except:
            pass

# Print statistics
print(f"Total good quality readings: {count}")
print(f"Years covered: {min(year_temps.keys())} to {max(year_temps.keys())}")
print("\nYear | Count | Avg Temp")
print("-" * 25)
for year in sorted(year_temps.keys()):
    temps = year_temps[year]
    avg = sum(temps) / len(temps)
    print(f"{year} | {len(temps):5d} | {avg:7.2f}°C")
EOF

python3 /workspace/verify_data.py
```

## Expected Sample Output

Your MapReduce output for basic questions should look similar to:
```
1950    8.6
1951    8.2
1952    8.4
...
2015    12.5
```

Where:
- First column: Year
- Second column: Average temperature in degrees Celsius

## Debugging Tips

1. **Test locally first**: Write a simple Java program to parse a few lines
2. **Print during development**:
   ```java
   System.err.println("Year: " + year + ", Temp: " + temp);  // Goes to logs
   ```
3. **Check intermediate data**:
   ```bash
   hdfs dfs -cat /output_q1/part-r-00000 | head -20
   ```
4. **Verify HDFS input**:
   ```bash
   hdfs dfs -tail /weather/NCDC-Weather.txt  # Last 1KB
   hdfs dfs -head /weather/NCDC-Weather.txt  # First 1KB
   ```

## References

- NCDC Format: [NCDC Documentation](https://www.ncdc.noaa.gov/wdc/wdcnew.html)
- Similar Lab Solution Structure: Check your course materials
- Hadoop API: Check Hadoop documentation in `/opt/hadoop/share/doc/`
