import java.util.*;

class Digit
{
    public boolean CheckPalindromeNumber(int iNo)
    {
        int iDigit = 0;
        int iRevers = 0;
        int iOriginal = iNo;

        if(iNo<0)
        {
            iNo = -iNo;
        }

        while(iNo != 0)
        {
            iDigit = iNo%10;
            iRevers = (iRevers*10) + iDigit;
            iNo = iNo/10;
        }

        if(iRevers == iOriginal)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

class program58
{
    public static void main(String A[])
    {
        int iValue = 0;
        boolean bRet = false;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the number : ");
        iValue = sobj.nextInt();

        Digit dobj = new Digit();
        bRet = dobj.CheckPalindromeNumber(iValue);

        if(bRet == true)
        {
            System.out.println(iValue +" is a palindrome number ");
        }
        else
        {
            System.out.println(iValue + " is not a palindrome number ");
        }

        sobj = null;
        dobj = null;

        System.gc();
    }
}