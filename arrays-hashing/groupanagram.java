import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class groupanagram{
    public static void main(String[] args){
        groupanagram sol=new groupanagram();
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = sol.groupAnagrams(strs);
        System.out.println(result);
    }
     public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>x=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String s=strs[i];
            char[] c=s.toCharArray();
            HashMap<Character,Integer>xs=new HashMap<>();
            for(int j=0;j<c.length;j++){
                xs.merge(c[j],1,Integer::sum);
            }
            StringBuilder pattern= new StringBuilder();
            for(char k='a';k<='z';k++){
                pattern.append('#').append(xs.getOrDefault(k,0));
            }
            String ans=pattern.toString();
            x.putIfAbsent(ans,new ArrayList<>());
            x.get(ans).add(s);
        }
        return  new ArrayList<>(x.values());
}
}