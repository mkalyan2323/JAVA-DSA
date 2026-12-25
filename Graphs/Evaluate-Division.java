//leetcode 399
//using DFS
class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        //1. creating map and storing given vals 
        Map<String,Map<String,Double>> map = new HashMap<>();
        for(int i=0; i<equations.size(); i++){
            String one = equations.get(i).get(0);
            String two = equations.get(i).get(1);
            double temp = values[i];
              map.putIfAbsent(one,new HashMap<>());
              map.get(one).put(two,temp);
              map.putIfAbsent(two,new HashMap<>());
              map.get(two).put(one,1.0/temp);
        }
        //3.processing queries
    double[] ans = new double[queries.size()];
    for(int i=0; i<queries.size();i++){
        String src = queries.get(i).get(0);
        String dest = queries.get(i).get(1);
        if(!map.containsKey(src) || !map.containsKey(dest)){
            ans[i]=-1.0;
        }
        else{
        Set<String> set = new HashSet<>();
        ans[i]=dfs(src,dest,set,1,map);
        }
    }
    return ans;
    }
     //2. dfs 
    public double dfs(String src, String dest, Set<String> set, double product,
     Map<String,Map<String,Double>> map){
        if(src.equals(dest)){
            return product;
        }
        set.add(src);
        for(String var:map.get(src).keySet()){
             if(!set.contains(var)){
            double weight = map.get(src).get(var);
            double result = dfs(var,dest,set,product*weight,map);
            if(result!=-1.0){
                return result;
            }
             }
        }
        return -1.0;   
        }
}
