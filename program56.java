import java.util.*;

class Digit
{
    public int ProductOfDigits(int iNo)
    {
        int iDigit = 0;
        int iProduct = 1;

        if(iNo<0)
        {
            iNo = -iNo;
        }

        while (iNo != 0)
        {
            iDigit = iNo % 10;
            iProduct = iProduct * iDigit;
            iNo = iNo / 10;    
        }

        return iProduct;
    }
}

class program56
{
    public static void main(String A[])
    {
        int iValue = 0;
        int iRet = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the number : ");
        iValue = sobj.nextInt();

        Digit dobj = new Digit();
        iRet = dobj.ProductOfDigits(iValue);

        System.out.println("Product of Digits : "+ iRet);

        sobj = null;
        dobj = null;

        System.gc();
    }
}