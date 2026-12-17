/*
    Input : 5
    Output :    A   B   C   D 
           
*/

import java.util.*;

class pattern
{
    public void Display(int iNo)
    {
        int iCnt = 0;
        char ch = 'A';

        for(iCnt = 0; iCnt<iNo; iCnt++)
        {
           System.out.print(ch+"\t");
           ch++;
        }
        System.out.println();


    }
}

class program171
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