/*
    Input : 5
    Output : 1   A   3   B   5    C   7    D     
           
*/

import java.util.*;

class pattern
{
    public void Display(int iNo)
    {
        int iCnt = 0;
        char ch = 'A';

        for(iCnt = 1; iCnt<iNo; iCnt++)
        {
          if(iCnt % 2 != 0)
          {
            System.out.print(iCnt+"\t");
          }
          else
          {
            System.out.print(ch+("\t"));
            ch++;
          }
          
        }
        System.out.println();


    }
}

class program177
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