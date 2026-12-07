class Solution {
    public int minimumBuckets(String hamsters) {
        char[]arr = hamsters.toCharArray();
        int n=arr.length;
        int cnt=0;
        for(int i=0;i<n;i++){
            if(arr[i] == 'H'){
                if(i>0 && arr[i-1] == 'B')continue;

                if(i<n-1 && arr[i+1] == '.'){
                    arr[i+1] = 'B';
                    cnt++;
                }else if(i>0 && arr[i-1] == '.'){
                    arr[i-1]='B';
                    cnt++;
                }else return -1;
            }
        }
        return cnt;
    }
}