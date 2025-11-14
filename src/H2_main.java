public class H2_main {
    public static void main(String[] args){
    boolean x,y;
    boolean a,b,c;
    int input = 1;

    if (input == 10 || input == 11){
        x = true;
    }
    else{
        x = false;
    }

    if (input == 11 || input == 1){
        y = true;
    }
    else{
        y = false;
    }

    if(x == true && y == true){
        a = true;
        b = false;
        c = false;
    }
    else if(x == true && y == false){
        a = false;
        b = true;
        c = true;
    }
    else if(x == false && y == true){
        a = false;
        b = true;
        c = false;
    }
    else{
        a = false;
        b = false;
        c = true;
    }

    System.out.println(x);
    System.out.println(y);
    System.out.println(a);
    System.out.println(b);
    System.out.println(c);
    }
}
