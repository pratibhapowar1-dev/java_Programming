import java.util.*;

class ArrayX
{
    public void Display(int Brr[])
    {
        int iCnt = 0;

        for(iCnt = 0; iCnt<Brr.length; iCnt++)
        {
            System.out.println(Brr[iCnt]);
        }
    }
}

class program100
{
    public static void main(String A[])
    {

    Scanner sobj = new Scanner(System.in);

    int iSize = 0;
    int i = 0;

    System.out.println("Enter the size of element : ");
    iSize = sobj.nextInt();

    int Arr[] = new int[iSize];
    int iCnt = 0;

    System.out.println("Enter the elements : ");

    for(i = 0; i<Arr.length; i++)
    {
        Arr[i] = sobj.nextInt();
    }

    System.out.println("Elements are :");
    ArrayX aobj = new ArrayX();

    aobj.Display(Arr);

    Arr = null;
    sobj = null;
    aobj = null;

    System.gc();


    }
}