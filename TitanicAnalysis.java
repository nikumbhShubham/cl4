import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class TitanicAnalysis {

    public static class TitanicMapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {
        public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
            String line = value.toString();
            
            // Skip the header row
            if (line.contains("PassengerId") || line.isEmpty()) {
                return;
            }

            // This regex splits by comma but ignores commas inside quotes (CSV standard)
            String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

            if (parts.length >= 6) {
                try {
                    int survived = Integer.parseInt(parts[1].trim());
                    String pclass = parts[2].trim();
                    String sex = parts[4].trim();
                    String ageStr = parts[5].trim();

                    // Process only those who DIED (survived == 0)
                    if (survived == 0) {
                        if (sex.equalsIgnoreCase("male") && !ageStr.isEmpty()) {
                            double age = Double.parseDouble(ageStr);
                            // Key for Average Age of Males
                            context.write(new Text("AVG_AGE_MALE_DIED"), new DoubleWritable(age));
                        } else if (sex.equalsIgnoreCase("female")) {
                            // Key for Count of Females per Class
                            context.write(new Text("FEMALE_DIED_CLASS_" + pclass), new DoubleWritable(1.0));
                        }
                    }
                } catch (Exception e) {
                    // Skip any rows with malformed data (like missing age)
                }
            }
        }
    }

    public static class TitanicReducer extends Reducer<Text, DoubleWritable, Text, DoubleWritable> {
        public void reduce(Text key, Iterable<DoubleWritable> values, Context context) throws IOException, InterruptedException {
            double sum = 0;
            int count = 0;

            for (DoubleWritable val : values) {
                sum += val.get();
                count++;
            }

            if (key.toString().equals("AVG_AGE_MALE_DIED")) {
                // For average age, divide sum by count
                context.write(key, new DoubleWritable(sum / count));
            } else {
                // For per-class count, just write the count (sum)
                context.write(key, new DoubleWritable(sum));
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "Titanic Analysis");
        job.setJarByClass(TitanicAnalysis.class);
        job.setMapperClass(TitanicMapper.class);
        job.setReducerClass(TitanicReducer.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(DoubleWritable.class);
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
