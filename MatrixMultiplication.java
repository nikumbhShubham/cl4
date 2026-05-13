import java.io.IOException;
import java.util.*;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class MatrixMultiplication {

    public static class MatrixMapper extends Mapper<LongWritable, Text, Text, Text> {
        private int m, p;

        @Override
        protected void setup(Context context) {
            Configuration conf = context.getConfiguration();
            m = conf.getInt("m", 2);
            p = conf.getInt("p", 2);
        }

        public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
            String line = value.toString();
            String[] parts = line.split(",");
            String matrixName = parts[0];
            int i = Integer.parseInt(parts[1]);
            int j = Integer.parseInt(parts[2]);
            String val = parts[3];

            if (matrixName.equals("A") || matrixName.equals("M")) {
                for (int k = 0; k < p; k++) {
                    context.write(new Text(i + "," + k), new Text("M," + j + "," + val));
                }
            } else {
                for (int k = 0; k < m; k++) {
                    context.write(new Text(k + "," + j), new Text("N," + i + "," + val));
                }
            }
        }
    }

    public static class MatrixReducer extends Reducer<Text, Text, Text, DoubleWritable> {
        private int n;

        @Override
        protected void setup(Context context) {
            Configuration conf = context.getConfiguration();
            n = conf.getInt("n", 3);
        }

        public void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
            Map<Integer, Double> mapA = new HashMap<>();
            Map<Integer, Double> mapB = new HashMap<>();

            for (Text val : values) {
                String[] parts = val.toString().split(",");
                if (parts[0].equals("M")) {
                    mapA.put(Integer.parseInt(parts[1]), Double.parseDouble(parts[2]));
                } else {
                    mapB.put(Integer.parseInt(parts[1]), Double.parseDouble(parts[2]));
                }
            }

            double result = 0;
            for (int k = 0; k < n; k++) {
                double a = mapA.getOrDefault(k, 0.0);
                double b = mapB.getOrDefault(k, 0.0);
                result += a * b;
            }
            context.write(key, new DoubleWritable(result));
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 5) {
            System.err.println("Usage: MatrixMultiplication <input> <output> <m> <n> <p>");
            System.exit(2);
        }

        Configuration conf = new Configuration();
        // Set dimensions dynamically from command line
        conf.setInt("m", Integer.parseInt(args[2]));
        conf.setInt("n", Integer.parseInt(args[3]));
        conf.setInt("p", Integer.parseInt(args[4]));

        Job job = Job.getInstance(conf, "Matrix Multiplication");
        job.setJarByClass(MatrixMultiplication.class);
        job.setMapperClass(MatrixMapper.class);
        job.setReducerClass(MatrixReducer.class);
        
        job.setMapOutputValueClass(Text.class); // Mapper sends Text
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(DoubleWritable.class); // Reducer sends Double
        
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
