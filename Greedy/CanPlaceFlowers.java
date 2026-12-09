class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int planted = 0;
        int len = flowerbed.length;
        for(int i = 0; i < len; i++){
            if(flowerbed[i] == 0){
                // can be planted here if previous plot is 0
                if(i == 0){
                    if(i < len - 1 && flowerbed[i+1] == 1){
                        continue;
                    }
                    planted++;
                    flowerbed[i] = 1;
                }
                else{
                    if(flowerbed[i-1] == 0){
                        if(i < len - 1 && flowerbed[i+1] == 1){
                            continue;
                        }
                        planted++;
                        flowerbed[i] = 1;
                    }
                }
            }
        }
        return planted >= n ? true : false;
    }
}