package bank;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Operation {
    public static final String DEPOSIT  = "DEPOSIT";
    public static final String WITHDRAW = "WITHDRAW";
    public static final String TRANSFER = "TRANSFER";

    private String type;
    private double amount;
    private LocalDate date;

    public Operation(String type, double amount, LocalDate date) {
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public void setType(String type) { this.type = type; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setDate(LocalDate date) { this.date = date; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return date.format(fmt) + " " + type + " " + amount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Operation)) return false;
        Operation op = (Operation) o;
        return Double.compare(op.amount, amount) == 0
            && type.equals(op.type)
            && date.equals(op.date);
    }

    // FIX: added missing hashCode() to match equals()
    @Override
    public int hashCode() {
        return Objects.hash(type, amount, date);
    }
}