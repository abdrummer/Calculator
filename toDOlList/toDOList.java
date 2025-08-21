package toDOlList;
import java.util.Scanner;
import java.util.ArrayList;


public class toDOList {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<String>();
        int choice;

        do{
            System.out.println("1 ongeza kazi");
            System.out.println("2 angalia kazi zoote");
            System.out.println("3 futa kazi ");
            System.out.println( "4  toka");
            System.out.println(" chagua chaguo lako 1-4");
            choice = input.nextInt();
            input.nextLine(); //clear newline

            switch (choice) {
            case 1:
                System.out.println("ingiza kaz mpya");
                String task = input.nextLine();
                tasks.add(task);
                System.out.println("kazi imeongezwa");
                    break;
             case 2:
             System.out.println("orodha za kaz");
             if (tasks.isEmpty()) {
                System.out.println("hakuna kaz");
             }
             else{
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i+1)+"."+ tasks.get(i));
                }
             }
             break;
             case 3:
                System.out.println("kazi ipi unatak kufuta ingiza namba");
                int index = input.nextInt();
                if (index>=1&&index<=tasks.size()) {
                    tasks.remove(index-1);
                    System.out.println("kazi imefutwa");
                }
                else{
                    System.out.println("chaguo batili");
                }
                break;
                case 4:
                System.out.println("asante kwa ktumia to do list app");
                break;
                default:
                    System.out.println("chagua namba oaja mpka namaba nne");
            }
        }while (choice!=4) ;
      input.close();
        }
    }

