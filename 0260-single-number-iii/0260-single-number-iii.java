class Solution {
    public int[] singleNumber(int[] nums) {
        int sum=0;
        for(int n:nums){
            sum^=n;
        }

        int on=0;
        int off=0;

        int pos=0;
        while(((sum>>pos)&1)!=1){
            pos++;
        }

        for(int num:nums){
            if(((num>>pos)&1)==1){
                on^=num;
            }
            else{
                off^=num;
            }
        }
        return new int[] {on,off};
    }
}