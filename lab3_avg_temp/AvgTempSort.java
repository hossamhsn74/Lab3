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

public class AvgTempSort {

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
        Job job = Job.getInstance(conf, "average temperature with sorting");

        job.setJarByClass(AvgTempSort.class);
        job.setMapperClass(TemperatureMapper.class);
        job.setCombinerClass(TemperatureCombiner.class);
        job.setReducerClass(TemperatureReducer.class);

        job.setOutputKeyClass(IntWritable.class);
        job.setOutputValueClass(SumCountWritable.class);

        // Sort by year in descending order (newest first)
        job.setSortComparatorClass(DescendingIntComparator.class);

        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }

    // Custom comparator for descending sort
    public static class DescendingIntComparator extends org.apache.hadoop.io.IntWritable.Comparator {
        @Override
        public int compare(byte[] b1, int s1, int l1, byte[] b2, int s2, int l2) {
            return -super.compare(b1, s1, l1, b2, s2, l2);
        }
    }
}