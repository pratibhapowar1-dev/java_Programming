/*
    Input : 5
    Output : a  b   c   d   e
            97  98  99  100 101

*/

import java.util.*;

class pattern
{
    public void Display(int iNo)
    {
        int iCnt = 0;
        char ch = 'a';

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