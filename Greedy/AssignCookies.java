class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        // greedily pick child with lowest greed factor and cookie with smallest size
        int i = 0, j = 0, m = g.length, n = s.length;
        int ans = 0;
        while(i < m && j < n){
            if(s[j] >= g[i]){
                // ith child is satisfied with jth cookie
                ans++;
                i++;
                j++;
            }
            else{
                // cookie doesnt satify ith child, check next bigger cookie
                j++;
            }
        }
        return ans;
    }
}