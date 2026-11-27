class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int mn = Integer.MAX_VALUE;
        for(int[] it:items){
            mn=Math.min(mn,it[1]);
        }
        int[] f= new int[budget+1];
        for(int i=0;i<n;i++){
            int factor = items[i][0];
            int price = items[i][1];
            int cnt=0;
            for(int j=0;j<n;j++){
                if(items[j][0]%factor==0){
                    cnt++;
                }
            }
            for(int c=budget;c>=price;c--){
                f[c]=Math.max(f[c],f[c-price]+cnt);

            }
        }
        int ans=0;
        for(int c=0;c<=budget;c++){
            ans= Math.max(ans,f[c]+(budget-c)/mn);
        }
        return ans;
    }
}