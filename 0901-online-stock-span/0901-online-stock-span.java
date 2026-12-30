class StockSpanner {
    private Stack<Integer> s;
    private ArrayList<Integer> stocks;
    private int i;
    public StockSpanner() {
        s = new Stack<>();
        stocks = new ArrayList<>();
        i=0;
    }
    
    public int next(int price) {
        stocks.add(price);
        while(!s.isEmpty() && price >= stocks.get(s.peek())){
            s.pop();
        }
        int span;
        if(s.isEmpty()){
            span = i+1;
        }else{
            int prevHigh = s.peek();
            span = i-prevHigh;
        }
        s.push(i);
        i++;
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */