import java.util.*;

class Digit 
{
   public int DisplyReverse(int iNo)
    {
        int iDigit = 0;
        int iRevers = 0;
       
        if(iNo < 0)
        {
            iNo = -iNo;
        }

       while (iNo != 0 )
       {
            iDigit = iNo%10;
            iRevers = (iRevers*10)+iDigit;
            iNo =  iNo/10;

       }

       return iRevers;
        
    }

}

class program57
{
    public static void main(String A[])
    {
        int iValue = 0;
        int iRet = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the number ");
        iValue = sobj.nextInt();

        Digit dobj = new Digit();
        iRet = dobj.DisplyReverse(iValue);

        System.out.println("Revers number : "+iRet);

        sobj = null;
        dobj = null;

        System.gc();
    }
}