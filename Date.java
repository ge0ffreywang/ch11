public class Date
{
    private int year;
    private int month;
    private int day;
    
    public Date()
    {
    year = 1978;
    month = 11;
    day = 6;   
    }
    
    public Date(int y,int m,int d)
    {
    year=y;
    month=m;
    day=d;
    }
    public String toString()
    {
        return(this.year+", "+this.month+", "+this.day);
    }
    public static void main(String[] args)
    {
    //implicit default constructor if instance variables are initialized and no defualt created
     Date birthday = new Date(2008, 4, 30);
    
    
    }
}