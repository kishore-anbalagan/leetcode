class Solution {
    public int nthUglyNumber(int n) {
        TreeSet<Long> s=new TreeSet<>();
        s.add(1L);
        long num=1;
        for(int i=0;i<n;i++){
            num=s.pollFirst();
            s.add(num*2);
            s.add(num*3);
            s.add(num*5);
        }
        return (int)num;
    }
}