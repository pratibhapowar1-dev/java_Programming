import java.io.*;
import java.util.Scanner;

class number
{
    public void DisplayFactors(int iNo)
    {
        int iCnt = 0;
        
        for(iCnt = 1; iCnt<=(iNo/2); iCnt++)
        {
            if((iNo%iCnt)==0)
            {
                System.out.println(iCnt);
            }
        }


    }
}

class program77
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the number : ");
        iValue = sobj.nextInt();

        number nobj = new number();
        nobj.DisplayFactors(iValue);
    }
}