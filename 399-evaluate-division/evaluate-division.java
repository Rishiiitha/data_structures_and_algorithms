class pair{
    String v;
    double w;
    public pair(String _v,double _w){
        v=_v;
        w=_w;
    }
}
class Solution {
    public double path(Map<String,List<pair>>adj,String a,String b,Set<String>vis){
        if(!adj.containsKey(a))return -1;
        double res=1;
        vis.add(a);
        for(pair nei:adj.get(a)){
            if(nei.v.equals(b)){return nei.w;}
            if(!vis.contains(nei.v)){res=path(adj,nei.v,b,vis);
            if(res!=-1)return res*nei.w;}
        }
        return -1;
    }
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String,List<pair>>adj=new HashMap<>();
        int i=0;
        double []res=new double[queries.size()];
        for(List<String> e:equations){
            if(!adj.containsKey(e.get(0)))adj.put(e.get(0),new ArrayList<>());
            adj.get(e.get(0)).add(new pair(e.get(1),values[i]));
            if(!adj.containsKey(e.get(1)))adj.put(e.get(1),new ArrayList<>());
            adj.get(e.get(1)).add(new pair(e.get(0),1/values[i]));
            i++;
        }
        int k=0;
        for(List<String>q:queries){
           Set<String>vis=new HashSet<>();
           res[k++]=path(adj,q.get(0),q.get(1),vis);
        }
        return res;
    }
}