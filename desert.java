//Ansh Patel
//Computer programming 2
//Deadly desert lab
//3/5/26
import java.util.Scanner;

public class MyProgram
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        
        int[][]map = {
            {5,1,3,1,2,4,2,1},
            {2,4,0,3,1,4,3,2},
            {6,1,5,2,1,5,4,1},
            {2,3,4,1,2,2,1,0},
            {4,1,4,2,6,4,2,3},
            {1,3,3,3,4,1,5,2},
        };
        String[][]danger=new String[map.length][map[0].length];
        for(int i=0; i<danger.length; i++){
            for(int j=0;j<danger[0].length; j++){
                danger[i][j]="";
            }
        }
        for(int i=1; i<map.length-1;i++){
            for(int j=1;j<map[0].length-1; j++){
                int sum =map[i][j]
                       +map[i-1][j]
                       +map[i+1][j]
                       +map[i][j-1]
                       +map[i][j+1];
                if(sum>15){
                    danger[i][j]="D";
                }
                       
            }
        }
        System.out.println("Original map");
        for(int i=0; i < map.length; i++){
            for(int j = 0;j < map[0].length; j++){
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\n Deadly desert map");
        for(int i=0;i < danger.length; i++){
            for(int j=0;j < danger[0].length; j++){
                System.out.print(danger[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\n press enter or return(on mac) to exit");
        in.nextLine();
    }
}
