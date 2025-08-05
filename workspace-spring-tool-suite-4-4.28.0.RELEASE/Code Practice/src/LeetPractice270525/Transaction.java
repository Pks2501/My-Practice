package LeetPractice270525;

public class Transaction {
	private String traderName;
    private String city;
    private int year;
    private double value;

    public Transaction(String traderName, String city, int year, double value) {
        this.traderName = traderName;
        this.city = city;
        this.year = year;
        this.value = value;
    }

    // getters here
    public String getTraderName() { return traderName; }
    public String getCity() { return city; }
    public int getYear() { return year; }
    public double getValue() { return value; }

}
