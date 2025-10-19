package course;

public class operators {
    public static void main(String[] args) {
      /* *assignment operators*/
        int a=5;
        a+=5;
        int b = 4;
        b-=2;
       int c=4;
       c*=3;
       int d=12;
       d/=2;

       int  result = a+b+c+d;
System.out.println(result);

/*logical operators */

int x=4;
int y=5;
int v=7;
int r=9;
boolean t=(x<y&&v<r );
boolean e=(v<r||x>y);
boolean n=(!true);
System.out.println(t);
System.out.println(e);
System.out.println(n);

/*relational operators */

int s =12;
int f=8;
System.out.println((s>f));
System.out.println((s==f));
System.out.println(s!=f);
System.out.println((s<f));



    }
    
}
