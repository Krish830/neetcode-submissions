class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map= new HashMap<String, List<String>>();
        List<List<String>> result= new ArrayList();
       // List k=new ArrayList();
        for(int i=0;i<strs.length; i++)
        {
            String temp= strs[i];
            char a[]=temp.toCharArray();
            Arrays.sort(a);
            String s=new String(a);
            map.computeIfAbsent(s,k -> new ArrayList<>()).add(temp);
            
        }

        for(Map.Entry<String, List<String>> entry : map.entrySet())
        {
            result.add(entry.getValue());
        }
        return result;

    }
}
