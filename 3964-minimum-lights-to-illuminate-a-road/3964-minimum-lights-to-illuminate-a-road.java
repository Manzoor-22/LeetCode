class Solution {
    public int minLights(int[] lights) {
        int[] check = new int[lights.length+1];
        
        for(int i = 0; i < lights.length; i++){
            if(lights[i] > 0){
                int v = lights[i];
                int low = Math.max(0, i-v);
                int high = Math.min(lights.length, i+v+1);
                
                check[low]++;
                check[high]--;
            }
        }
        
        int ans = 0, active = 0, covered = 0;

        for(int i = 0; i < lights.length; i++){
            active += check[i];

            if(active <= 0){
                if(active > 0 || i < covered)
                    continue;
                ans++;
                covered = i + 3;
            }
        }

        return ans;
    }
}