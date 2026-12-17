/*
    Input : 5
    Output :    z   y   w   v   X 
           
*/

import java.util.*;

class pattern
{
    public void Display(int iNo)
    {
        int iCnt = 0;
        char ch = 'z';

        for(iCnt = 1; iCnt<=iNo; iCnt++)
        {
           System.out.print(ch+"\t");
           ch--;
        }
        System.out.println();


    }
}

class program178
{
    public static void main(String A[])
    {
        
        int iValue1 = 0;

        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter the frequancy : ");
        iValue1 = sobj.nextInt();

        pattern pobj = new pattern();
        pobj.Display(iValue1);

        sobj = null;
        pobj = null;

        System.gc();

    }

}