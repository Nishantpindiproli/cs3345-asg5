public class Employee implements Comparable<Employee> {

    private int id;
    private double hourlyRate;

    public Employee(int id, double hourlyRate) {
        this.id = id;
        this.hourlyRate = hourlyRate;
    }

    public int getId() {
        return id;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return id + " " + hourlyRate;
    }
}
