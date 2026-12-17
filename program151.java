// Input : 5
// output : * *  *  * *

import java.util.*;

class pattern
{
    public void Display(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt<iNo; iCnt++)
        {
            System.out.print("*\t");
        }
        System.out.println();
    }
}

class program151
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner sobj = new Scanner(System.in);
        
        System.out.println("Enter the frequency : ");
        iValue = sobj.nextInt();

        pattern pobj = new pattern();
        pobj.Display(iValue);

        sobj = null;
        pobj = null;

        System.gc();
    }
}
