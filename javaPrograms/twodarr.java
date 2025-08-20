package javaPrograms;

import java.util.Scanner;

public class twodarr {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int r=s.nextInt();
        int c=s.nextInt();
        
        int[][] arrays=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arrays[i][j]=s.nextInt();
            }
        }
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arrays[i][j]+" ");
            }
            System.out.println();
        }
        int startcol=0;
        int startrow=0;
        int endcol=arrays[0].length-1;
        int endrow=arrays.length-1;
        for(int top=startrow;top<=endcol;top++){
            System.out.print(arrays[startrow][top]+" ");
        }
        for(int right=startrow+1;right<=endrow;right++){
            System.out.print(arrays[right][endcol]+" ");
        }
    }   
}
    

