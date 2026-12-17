/*
iRow = 4
iCol = 4

a   b  c   d
a   b  c   d
a   b  c   d
a   b  c   d

*/

import java.util.*;

class pattern 
{
    public void Display(int iRow , int iCol)
    {
        int i = 0;
        int j = 0;
       
        for(i = 1; i<=iRow; i++)
        {
             char ch = 'a';

            for(j = 1; j<=iCol; j++)
            {
                System.out.print("\t"+ch);
                ch++;
            }
            System.out.println();
        }

        System.out.println();
    }

}

class program179
{
    public static void main(String A[])
    {
        int iValue1 = 0;
        int iValue2 = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the number of Row : ");
        iValue1 = sobj.nextInt();

        System.out.println("Enter the number of coloum : ");
        iValue2 = sobj.nextInt();

        pattern pobj = new pattern();
        pobj.Display(iValue1, iValue2);

        sobj = null;
        pobj = null;

        System.gc();
    }
}
