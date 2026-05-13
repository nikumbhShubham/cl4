import java.io.IOException;
import java.util.*;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class MatrixMultiply {
    public static class Map extends Mapper<LongWritable, Text, Text, Text> {
        public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
            String[] val = value.toString().split(",");
            if (val[0].equals("M")) {
                for (int k = 0; k < 2; k++) {
                    context.write(new Text(val[1] + "," + k), new Text("M," + val[2] + "," + val[3]));
                }
            }
            if (val[0].equals("N")) {
                for (int i = 0; i < 2; i++) {
                    context.write(new Text(i + "," + val[2]), new Text("N," + val[1] + "," + val[3]));
                }
            }
        }
    }

    public static class Reduce extends Reducer<Text, Text, Text, IntWritable> {
        public void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
            int[] a = new int[2];
            int[] b = new int[2];
            for (Text val : values) {
                String[] data = val.toString().split(",");
                if (data[0].equals("M")) a[Integer.parseInt(data[1])] = Integer.parseInt(data[2]);
                else b[Integer.parseInt(data[1])] = Integer.parseInt(data[2]);
            }
            int sum = 0;
            for (int i = 0; i < 2; i++) sum += a[i] * b[i];
            context.write(key, new IntWritable(sum));
        }
    }

    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "Matrix Multiplication");
        job.setJarByClass(MatrixMultiply.class);
        job.setMapperClass(Map.class);
        job.setReducerClass(Reduce.class);
        job.setMapOutputValueClass(Text.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
