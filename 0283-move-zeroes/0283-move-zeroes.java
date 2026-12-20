class Solution {
    public void moveZeroes(int[] a) {
        int index=0;
        for(int i=0;i<a.length;i++){
            if(a[i]!=0){
            int t=a[index];
            a[index]=a[i];
            a[i]=t;
            index++;
            }
        }
    }
}