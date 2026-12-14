import java.util.*;

class ArrayX
{
    public void Dispaly(int Brr[])
    {
        int i = 0;

        System.out.println("Elements are : ");

        for(i = 0; i<Brr.length; i++)
        {
            System.out.println(Brr[i]);
        }

    }

    public int CountEven(int Brr[])
    {
        int i = 0;
        int iCount = 0;

        for(i = 0; i<Brr.length; i++)
        {
            if((Brr[i]%2)==0)
            {
                iCount++;
            }
        }
        return iCount;
    }

    public int CountOdd(int Brr[])
    {
        int i = 0;
        int iCount = 0;
       
        for(i = 0; i<Brr.length; i++)
        {
           if((Brr[i]%2)!=0)
           {
            iCount++;
           }
        }
        return iCount;
    }

    public int Summation(int Brr[])
    {
        int i = 0;
        int iSum = 0;

        for(i = 0; i<Brr.length; i++)
        {
            iSum = iSum + Brr[i];
        }

        return iSum;
    }
}

class program102
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iSize = 0;
        int iCnt = 0;
        int iEven = 0;
        int iOdd = 0;
        int iRet = 0;

        System.out.println("Enter the size of Array : ");
        iSize = sobj.nextInt();

        int Arr[] = new int[iSize];

        System.out.println("Enter the elements : ");

        for(iCnt = 0; iCnt<Arr.length; iCnt++)
        {
            Arr[iCnt] = sobj.nextInt();
        }

        ArrayX aobj = new ArrayX();

        aobj.Dispaly(Arr);

        iEven = aobj.CountEven(Arr);
        System.out.println(" Even Elements are : "+iEven);

        iOdd = aobj.CountOdd(Arr);
        System.out.println(" Odd Elements are : "+iOdd);

        iRet = aobj.Summation(Arr);
        System.out.println(" Sumation : "+iRet);
        

        aobj = null;
        sobj = null;
        Arr = null;

        System.gc();

    }
    

}