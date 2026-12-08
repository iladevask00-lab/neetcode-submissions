class Solution {

    public String encode(List<String> strs) {
        String s="";
        for(int i=0;i<strs.size();i++){
            s=s+strs.get(i).length()+"#"+strs.get(i);
        }
        return s;
    }
    public List<String> decode(String str) {
        List<String> result=new ArrayList<>();
        int n=str.length();
        int i=0;
        while(i<n){
            int j=str.indexOf('#',i);
            String num=str.substring(i,j);
            int len=Integer.parseInt(num);
            i=j+1;
            String word=str.substring(i,len+i);
            result.add(word);
            i=len+i;
        }
        return result;
    }
}
