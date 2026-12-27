class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str="";
        boolean temp=false;
        for(int i=0;i<words.length;i++){
            str+=words[i];
            if(s.equals(str)){
                temp=true;
                return temp;
            }
        }

        return temp;
        
    }
}