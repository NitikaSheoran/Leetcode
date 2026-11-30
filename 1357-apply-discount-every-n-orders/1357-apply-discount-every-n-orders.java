class Cashier {
    int cust;
    int n;
    int discount;
    int[] products;
    int[] prices;
    Map<Integer, Integer> map;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        cust = 0;
        map = new HashMap<>();
        for(int i=0; i<products.length; i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cust++;
        double price = 0;
        int i = 0;
        for(int prod: product){
            price = price + (map.get(prod))*amount[i];
            i++;
        }
        if(cust % n == 0){
            price = price*((100-discount))/100;
        }
        return price;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */