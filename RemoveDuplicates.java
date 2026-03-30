import java.util.*;

class Solution {
    int solve(ArrayList<Integer> nums) {
        int n=nums.size();
        int k=0;
        for(int i=0;i<n;i++){
            if(k<2||nums.get(i)!=nums.get(k-2)){
                nums.set(k,nums.get(i));
                k++;
            }
        }
        return k;
    }
}
