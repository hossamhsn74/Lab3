import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.mapreduce.Partitioner;

public class YearPartitioner extends Partitioner<IntWritable, SumCountWritable> {

    @Override
    public int getPartition(IntWritable key, SumCountWritable value, int numPartitions) {
        // Partition based on year: years < 1930 go to partition 0, years >= 1930 go to partition 1
        int year = key.get();
        if (year < 1930) {
            return 0; // Reducer 1
        } else {
            return 1; // Reducer 2
        }
    }
}