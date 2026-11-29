class Solution {
    public int maxEnvelopes(int[][] envelopes) {
     Arrays.sort(envelopes,(a,b)->{
        if(a[0]==b[0])
        {
            return b[1]-a[1];
        }
        return a[0]-b[0];
     }); 
     int n=envelopes.length,size=0;
     int[] arr=new int[n];
     for(int[] num:envelopes)
     {
        int l=0,r=size;
        while(l<r)
        {
            int mid=l+(r-l)/2;
            if(arr[mid]<num[1])
            {
                l=mid+1;
            }
            else{
                r=mid;
            }
        }
        arr[l]=num[1];
        if(l==size)
        size++;
     }
     return size;
    }
}