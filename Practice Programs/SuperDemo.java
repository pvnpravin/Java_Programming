class Hello
{
    public int i;

    public Hello(int no)
    {
        System.out.println("Inside Parent Hello Constructor");
        this.i = no+1;
    }

    public void Display()
    {
        System.out.println("Inside Parent Hello Display");
    }
}

class Demo extends Hello
{
    public int i;

    public Demo(int a)
    {
        super(a);                                             // 1st Use
        System.out.println("Inside Child Demo Constructor");
        this.i = a;
    }

    public void Display()
    {
        int i = 0;
        System.out.println("Inside Display local "+i);                // 0  
        System.out.println("Inside Display Class Variable "+this.i);  //51
        System.out.println("Inside Display Super "+super.i);          //52  // 2nd Use
        super.Display();                                      // 3rd Use
    }
}

class SuperDemo
{
    public static void main(String A[])
    {
        Demo dObj = new Demo(51);
        dObj.Display();
    }
}