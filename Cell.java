public class Cell 
{
    private boolean flagged;
    private int bombVal;
    private boolean revealed;
    public Cell()
    {
        flagged=false;
        revealed=false;
        bombVal=0;
    }
    public Cell(boolean r)
    {
        flagged=false;
        revealed=r;
        bombVal=0;
    }
    public boolean getFlag()
    {
        return flagged;
    }
    public boolean getReveal()
    {
        return revealed;
    }
    public int getVal()
    {
        return bombVal;
    }
    public void flag()
    {
        flagged=!flagged;
    }
    public int reveal()
    {
        revealed=true;
        return bombVal;
    }
    public void setVal(Cell other)
    {
        if(other.getVal()==-1&&bombVal!=-1)
            bombVal++;
    }
    public boolean placeBomb()
    {
        
        if(bombVal==0)
        {
            bombVal=-1;
            return true;
        }
        else
            return false;
    }
    public String toString()
    {
        if(flagged)
            return "[F]";
        else if(revealed)
            if(bombVal==-1)
                return "[A]";
            else
                return "["+bombVal+"]";
        else
            return "[ ]";
        
    }
    //□
}
