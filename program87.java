import java.util.*;

class Number
{
    public int CalculateFactorial(int iNo)
    {
        int iCnt = 0, iFact = 1;

        if(iNo<0)
        {
            iNo = -iNo;
        }

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            iFact = iFact * iCnt;
        }

        return iFact;
    }
}

class program87
{
   public static void main(String A[])
   {
     int iValue = 0;
     int iRet = 0;

     Scanner sobj = new Scanner(System.in);

     System.out.println("Enter the number : ");
     iValue = sobj.nextInt();

     Number nobj = new Number();
     iRet = nobj.CalculateFactorial(iValue);

     System.out.println("Factorial is : " +iRet);

     sobj = null;
     nobj = null;

     System.gc();
   } 
}