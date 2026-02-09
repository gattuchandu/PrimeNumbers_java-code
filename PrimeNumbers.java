public class PrimeNumbers{
    public static boolean Number(int a){
        if(a<=1){return false;}
        for(int i=2;i<=a/2;i++){
            if(a%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int a=100;
        for(int i=1;i<a;i++){
          
           if(Number(i)){System.out.println(i);}
        }
        System.out.println("This Extra Msg will placed now");
        
    }
}
