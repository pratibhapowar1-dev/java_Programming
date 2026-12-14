import java.util.*;

class Digit
{
    public int CountDigits(int iNo)
    {
        int iDigit = 0, iCount = 0;

        if(iNo<0)
        {
            iNo = - iNo;
        }

        while (iNo != 0)
        {
            iDigit = iNo % 10;
            iCount++;
            iNo = iNo /10;
            
        }
        return iCount;
    }
}

class program54
{
    public static void main(String A[])
    {
        int iValue = 0;
        int iRet = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the number : ");
        iValue = sobj.nextInt();

        Digit dobj = new Digit();
        iRet = dobj.CountDigits(iValue);

        System.out.println(" Counter is :  "+iRet);

        sobj = null;
        dobj = null;

        System.gc();

    }
}