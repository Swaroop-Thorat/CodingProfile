class Cashier {
    int N;
    int dis;
    int count;
    Map<Integer,Integer> price;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        N=n;
        dis=discount;
        count=0;
        price=new HashMap<>();
        for(int i=0;i<products.length;i++){
            price.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double amt=0;
        for(int i=0;i<product.length;i++){
            amt+=(double) (amount[i]*price.get(product[i]));
        }
        count++;
        if(count%N==0){
            amt=amt*((double)(100-dis)/(double)100);
        }
        return amt;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */