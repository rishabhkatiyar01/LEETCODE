class Solution {
    public int secondHighest(String s) {
        List<Integer>arr=new ArrayList<>();
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int n=ch-'0';
            if(n>=0 && n<=9){
                arr.add(n);
            }
        }

        //2nd largest
       int largest=-1;
       int sec=-1;
       for(int i=0;i<arr.size();i++){
        if(arr.get(i)>largest){
            sec=largest;
            largest=arr.get(i);
            
        }
        if(arr.get(i)>sec && arr.get(i)!=largest){
            sec=arr.get(i);
        }
       
        
      
    }
     return sec;

}
}