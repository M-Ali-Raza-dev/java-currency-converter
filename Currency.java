import java.util.*;

public class Currency {
    public static void main(String[] args) {
        // Reference rates against USD (illustrative; update as needed).
        Map<String, Double> rates = new LinkedHashMap<>();
        rates.put("USD", 1.00);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.79);
        rates.put("INR", 83.20);
        rates.put("JPY", 155.30);
        rates.put("PKR", 278.50);
        rates.put("CAD", 1.36);
        rates.put("AUD", 1.52);

        Scanner sc = new Scanner(System.in);
        System.out.println("Available: " + rates.keySet());
        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        System.out.print("From: ");
        String from = sc.next().toUpperCase();
        System.out.print("To: ");
        String to = sc.next().toUpperCase();
        if (!rates.containsKey(from) || !rates.containsKey(to)) {
            System.out.println("Unsupported currency."); return;
        }
        double usd = amt / rates.get(from);
        double r = usd * rates.get(to);
        System.out.printf("%.2f %s = %.2f %s%n", amt, from, r, to);
    }
}