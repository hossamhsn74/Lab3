#!/bin/bash

echo "==============================="
echo "HADOOP SETUP AND INITIALIZATION"
echo "==============================="

# Set environment variables
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64
export HADOOP_HOME=/opt/hadoop
export PATH=$HADOOP_HOME/bin:$HADOOP_HOME/sbin:$JAVA_HOME/bin:$PATH
export HADOOP_COMMON_HOME=$HADOOP_HOME
export HADOOP_HDFS_HOME=$HADOOP_HOME
export HADOOP_MAPRED_HOME=$HADOOP_HOME
export HADOOP_YARN_HOME=$HADOOP_HOME
export HADOOP_CONF_DIR=$HADOOP_HOME/etc/hadoop
export HDFS_NAMENODE_USER=root
export HDFS_DATANODE_USER=root
export HDFS_SECONDARYNAMENODE_USER=root
export YARN_RESOURCEMANAGER_USER=root
export YARN_NODEMANAGER_USER=root

# Copy configuration files
echo "Copying Hadoop configuration files..."
cp /workspace/core-site.xml $HADOOP_HOME/etc/hadoop/
cp /workspace/hdfs-site.xml $HADOOP_HOME/etc/hadoop/
cp /workspace/mapred-site.xml $HADOOP_HOME/etc/hadoop/
cp /workspace/yarn-site.xml $HADOOP_HOME/etc/hadoop/

# Format NameNode
echo "Formatting NameNode..."
$HADOOP_HOME/bin/hdfs namenode -format -force

# Start SSH daemon
echo "Starting SSH daemon..."
service ssh start

# Start Hadoop daemons
echo "Starting HDFS..."
$HADOOP_HOME/sbin/start-dfs.sh

echo "Starting YARN..."
$HADOOP_HOME/sbin/start-yarn.sh

# Wait for services to start
sleep 5

echo "==============================="
echo "HADOOP INITIALIZATION COMPLETE"
echo "==============================="
echo ""
echo "Hadoop services are running:"
jps

echo ""
echo "HDFS and YARN web interfaces:"
echo "HDFS NameNode: http://localhost:15070"
echo "YARN ResourceManager: http://localhost:18088"
echo ""
echo "Ready for MapReduce Lab 3!"
echo 'HDFS and YARN web interfaces:'
echo 'HDFS NameNode: http://localhost:15070'
echo 'YARN ResourceManager: http://localhost:18088'
echo ''
echo 'Ready for MapReduce Lab 3!'
