import java.util.*;

class Cashier {

    private int n;
    private int discount;
    private int count;
    private HashMap<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;

        priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double total = 0;

        for (int i = 0; i < product.length; i++) {
            int price = priceMap.get(product[i]);
            total += (double) price * amount[i];
        }

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}