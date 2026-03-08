import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import org.apache.hadoop.io.Writable;

public class YearWritable implements Writable {
    private int year;
    private double temperature;

    public YearWritable() {
        this.year = 0;
        this.temperature = 0.0;
    }

    public YearWritable(int year, double temperature) {
        this.year = year;
        this.temperature = temperature;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeInt(year);
        out.writeDouble(temperature);
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        year = in.readInt();
        temperature = in.readDouble();
    }

    @Override
    public String toString() {
        return year + "\t" + temperature;
    }
}