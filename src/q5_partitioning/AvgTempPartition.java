import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class AvgTempPartition {

    public static class TemperatureMapper
            extends Mapper<Object, Text, IntWritable, SumCountWritable> {

        private IntWritable year = new IntWritable();
        private SumCountWritable sumCount = new SumCountWritable();

        public void map(Object key, Text value, Context context)
                throws IOException, InterruptedException {

            String line = value.toString();
            if (line.length() < 20) return; // Skip malformed lines

            try {
                // Extract year (positions 15-18 in NCDC format)
                int yearValue = Integer.parseInt(line.substring(15, 19));

                // Extract temperature (positions 87-92 in NCDC format)
                String tempStr = line.substring(87, 92);
                double temperature = Double.parseDouble(tempStr) / 10.0; // Convert to Celsius

                // Check quality flag (position 92)
                char quality = line.charAt(92);
                if (quality == '0' || quality == '1' || quality == '4' || quality == '5' || quality == '9') {
                    year.set(yearValue);
                    sumCount.setSum(temperature);
                    sumCount.setCount(1);
                    context.write(year, sumCount);
                }
            } catch (Exception e) {
                // Skip malformed records
            }
        }
    }

    public static class TemperatureCombiner
            extends Reducer<IntWritable, SumCountWritable, IntWritable, SumCountWritable> {

        private SumCountWritable result = new SumCountWritable();

        public void reduce(IntWritable key, Iterable<SumCountWritable> values, Context context)
                throws IOException, InterruptedException {

            double totalSum = 0.0;
            int totalCount = 0;

            for (SumCountWritable val : values) {
                totalSum += val.getSum();
                totalCount += val.getCount();
            }

            result.setSum(totalSum);
            result.setCount(totalCount);
            context.write(key, result);
        }
    }

    public static class TemperatureReducer
            extends Reducer<IntWritable, SumCountWritable, IntWritable, SumCountWritable> {

        private SumCountWritable result = new SumCountWritable();

        public void reduce(IntWritable key, Iterable<SumCountWritable> values, Context context)
                throws IOException, InterruptedException {

            double totalSum = 0.0;
            int totalCount = 0;

            for (SumCountWritable val : values) {
                totalSum += val.getSum();
                totalCount += val.getCount();
            }

            result.setSum(totalSum);
            result.setCount(totalCount);
            context.write(key, result);
        }
    }

    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "average temperature with custom partitioner");

        job.setJarByClass(AvgTempPartition.class);
        job.setMapperClass(TemperatureMapper.class);
        job.setCombinerClass(TemperatureCombiner.class);
        job.setReducerClass(TemperatureReducer.class);
        job.setPartitionerClass(YearPartitioner.class);

        job.setOutputKeyClass(IntWritable.class);
        job.setOutputValueClass(SumCountWritable.class);

        // Set number of reducers to 2
        job.setNumReduceTasks(2);

        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}