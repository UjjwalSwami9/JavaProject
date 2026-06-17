package practice_codes;

public class primenumbers {
     static void main(String[] args) {
        for(int num=1;num<=100;num++)//1,2,3
        {
            int primenum=0;//1,2,
            for(int i=1;i<=100;i++)//1,2
            {
                if(num%i==0){
                    primenum++;
                }

            }
            if (primenum==2){
                System.out.println(num);
}
         }
    }
}
