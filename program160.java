// input : 6
// output : -6 -5 -4 -3 -2 -1 0 1 2 3 4 5 6

import java.util.*;

class pattern
{
    public void Display(int iNo)
    {
    int iCnt = 0;

    for(iCnt = -iNo; iCnt<=iNo; iCnt++)
    {
        System.out.print(iCnt+"\t");
    }
    System.out.println();
    }
}

class program160
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the frequancy : ");
        iValue = sobj.nextInt();

        pattern pobj = new pattern();
        pobj.Display(iValue);

        sobj = null;
        pobj = null;

        System.gc();
    }
}
