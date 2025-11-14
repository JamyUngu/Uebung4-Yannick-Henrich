public class H1_main {
    public static void main(String[] args){
    int zone = 8;
    double preis = 0;

    switch(zone){
        case 0:
        preis = 0;
        break;
        case 5:
        preis = preis + 0.7;
        case 4:
        preis = preis + 0.25;
        case 3 :
        preis = preis + 0.25;
        case 2:
        preis = preis + 0.35;
        case 1:
        preis = preis + 2;
        break;
        case 6:
        preis = 4;
        break;
        default:
        preis = 4;
    }
    System.out.print(preis);
}
}
