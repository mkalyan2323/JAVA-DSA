// LeetCode 120 - Triangle
//bottom top approach
import java.util.*;
class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        for(int i=triangle.size()-2;i>=0;i--){
            for(int j=0;j<=triangle.get(i).size()-1;j++){
                int n = triangle.get(i).get(j)+Math.min(triangle.get(i+1).get(j),triangle.get(i+1).get(j+1));
                triangle.get(i).set(j,n);
            }
        }
        return triangle.get(0).get(0);
    }
}
