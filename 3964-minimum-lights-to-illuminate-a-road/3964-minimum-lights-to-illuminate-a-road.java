class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] blub = new int[n+1];
        
        for(int i =0;i<n;i++){
            if(lights[i] == 0) continue;

            int left =Math.max(0,i-lights[i]);
            int right = Math.min(n-1 , i+lights[i]);

            blub[left]++;
            blub[right+1]--;
        }
         boolean[] visible = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {

            active += blub[i];

            visible[i] = active > 0;
        }
        int answer = 0;
        for(int i =0;i<n;i++){
            if(!visible[i]){
                answer++;

                i+=2;
            }
        }
        return answer;
    }
}