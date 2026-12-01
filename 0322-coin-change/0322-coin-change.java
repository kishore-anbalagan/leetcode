class Solution {
    public int coinChange(int[] coins, int amount) {
        int a[]=new int[amount+1];
        a[0]=0;
        for(int i=1;i<amount+1;i++){
            a[i]=amount+1;
        }
        for(int i=0;i<coins.length;i++){
            for(int j=coins[i];j<amount+1;j++){
                int d=j-coins[i];
                if(a[d]+1<a[j]){
                    a[j]=a[d]+1;
                }
            }
        }
        if(a[amount]==amount+1) return -1;
        return a[amount];
    }

}