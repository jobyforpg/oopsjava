class Rectangle
{
    double lenght,breadth;
    void getData(double l, double b)
    {
        lenght=l;
        breadth=b;
    }
    double area()
    {
        return lenght*breadth;
    }

    public static void main(String args[])
    {
        Rectangle R1=new Rectangle();
        R1.getData(12.48,13);
        System.out.println("Area="+R1.area());

    }
}