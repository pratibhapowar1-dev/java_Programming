// Input : 6
// Output : 1 * 2 * 3 *
//          1 2 3 4 5 *
import java.util.*;

class pattern
{
   public void Display(int iNo)
   {
        int iCnt = 0; 
        int iCount = 1;

        for(iCnt = 1; iCnt<=iNo; iCnt++)
        {
            if((iCnt % 2 )== 0)
            {
                System.out.print("*\t");
            }
            else
            {
                System.out.print(iCount+"\t");
                iCount++;
            }
        }

        System.out.println();
   }


}

class program162
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the frequancy : ");
        iValue = sobj.nextInt();

        pattern  pobj = new pattern();
        pobj.Display(iValue);

        pobj = null;
        sobj = null;

        System.gc();
    }
}