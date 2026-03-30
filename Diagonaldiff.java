import java.io.*;
import java.util.*;


class Solution {
    public int solve(ArrayList<ArrayList<Integer>> arr) {
        int p_sum=0;
        int s_sum=0;
        int n=arr.size();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int num=arr.get(i).get(j);
                if(i+j==n-1){
                    s_sum+=num;
                }
                if(i==j){
                    p_sum+=num;
                }
            }
        }
        return Math.abs(p_sum-s_sum);
    }
}