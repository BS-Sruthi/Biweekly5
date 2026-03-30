import java.io.*;
import java.util.*;


class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int n1=s1.length();
        int n2=s2.length();
        int n3=s3.length();
        if(n1==0&&n2==n1&&n2==n3){
            return true;
        }
        return false;
    }
}
