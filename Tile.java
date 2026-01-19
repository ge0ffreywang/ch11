public class Tile
{
    private char letter;
    private int  value;
    
    public Tile(char ch,int v)
    {
    this.letter = ch;
    this.value  = v;
    
    
    
    }
    public static void printTile(Tile t)
    {
        System.out.println(t);
    }
    public String toString()
    {
        return "Tile"+letter+"worth"+value+"pts";
    }
    public boolean equals (Tile t)
    {
        return this.letter==t.letter;
    }
    public char getLetter()
    {
        return this.letter;
    
    }
    public void setLetter(char ch)
    {
        this.letter=ch;
    }
    public static void main(String[]args)
    {
    Tile z=new Tile('z',10);
    Tile.printTile(z);
    }
}