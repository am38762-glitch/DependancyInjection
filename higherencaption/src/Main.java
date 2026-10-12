import Physical.*;
import Cash.*;
import Remote.*;



//import Package.classONE;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
//new.classONE().ShowModule();
        Scanner sc = new Scanner(System.in);
        System.out.println("select option 1: Physical Order");
        System.out.println("select option 2: Remote Order");

        int ChosenOrder = sc.nextByte();

        if (ChosenOrder == 1) {

            new KansangaBranch().ShowKansangaOrder();
            new MuyengaBranch().ShowMuyengaOrder();
            //new
        } else if (ChosenOrder == 2) {

        } else {
            System.out.println("Invalid Order");
        }
    }
}