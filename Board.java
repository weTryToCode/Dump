import java.util.*;
public class Board 
{
    private Cell[][] cells;
    private int size;
    private final boolean TEST=false;
    private final double bombP=(21/100.0);
    private int bombCount;
    public Board(int size)
    {
        this.size=size;
        bombCount=(int)(((size*size)*bombP)+1.5);
        cells=new Cell[size][size];
        for(int j=0;j<size;j++)
        {
            for(int i=0;i<size;i++)
            {
                cells[j][i]= new Cell(TEST);
            }
        }
        
    }
    
    public void flag(int col,int row)
    {
        cells[col][row].flag();
    }
    
    public int getBomb()
    {
        return bombCount;
    }
    
    public int spacesRevealed()
    {
        int amount=0;
        for(int j=0;j<size;j++)
        {
            for(int i=0;i<size;i++)
            {
                if(cells[j][i].getReveal())
                    amount++;
            }
        }
        return amount;
    }
    
    public int getSize()
    {
        return size;
    }
    
    private void sReveal(int col,int row)
    {
        if(row>0&&col>0&&row<size&&col<size)
        {
            this.reveal(col,row);
        }
    }
    
    public void bombPlace(int col,int row)
    {
        cells[col][row].reveal();
        if(row>0)
            cells[col][row-1].reveal();
        if(row<size-1)
            cells[col][row+1].reveal();
        if(col>0)
            cells[col-1][row].reveal();
        if(col<size-1)
            cells[col+1][row].reveal();
        if(col<size-1&&row<size-1)
            cells[col+1][row+1].reveal();
        if(col>0&&row>0)
            cells[col-1][row-1].reveal();
        if(col<size-1&&row>0)
            cells[col+1][row-1].reveal();
        if(col>0&&row<size-1)
            cells[col-1][row+1].reveal();
        for(int i=0;i<bombCount;i++)
        {
            int y=(int)(Math.random()*size-1);
            int x=(int)(Math.random()*size-1);
            if(!cells[y][x].getReveal()&&!cells[y][x].placeBomb())
                i--;
        }
        this.valSet();
        this.reveal(col,row);
        if(row>0)
            this.reveal(col,row-1);
        if(row<this.getSize()-1)
            this.reveal(col,row+1);
        if(col>0)
            this.reveal(col-1,row);
        if(col<this.getSize()-1)
            this.reveal(col+1,row);
        if(col<this.getSize()-1&&row<this.getSize()-1)
            this.reveal(col+1,row+1);
        if(col>0&&row>0)
            this.reveal(col-1,row-1);
        if(col<size-1&&row>0)
            this.reveal(col+1,row-1);
        if(col>0&&row<size-1)
            this.reveal(col-1,row+1);
        
    }
    
    public void valSet()
    {
        for(int j=0;j<size;j++)
        {
            for(int i=0;i<size;i++)
            {
                if(i>0)
                    cells[j][i].setVal(cells[j][i-1]);
                if(j>0)
                    cells[j][i].setVal(cells[j-1][i]);
                if(i>0&&j>0)
                    cells[j][i].setVal(cells[j-1][i-1]);
                if(i<size-1)
                    cells[j][i].setVal(cells[j][i+1]);
                if(j<size-1)
                    cells[j][i].setVal(cells[j+1][i]);
                if(i<size-1&&j<size-1)
                    cells[j][i].setVal(cells[j+1][i+1]);
                if(i>0&&j<size-1)
                    cells[j][i].setVal(cells[j+1][i-1]);
                if(j>0&&i<size-1)
                    cells[j][i].setVal(cells[j-1][i+1]);
            }
        }
    }
    
    public boolean reveal(int col,int row)
    {
        int val=cells[col][row].reveal();
        if(val==0)
        {
                if(row>0&&!cells[col][row-1].getReveal())
                    this.reveal(col,row-1);
                if(col>0&&!cells[col-1][row].getReveal())
                    this.reveal(col-1,row);
                if(row>0&&col>0&&!cells[col-1][row-1].getReveal())
                    this.reveal(col-1,row-1);
                if(row<size-1&&!cells[col][row+1].getReveal())
                    this.reveal(col,row+1);
                if(col<size-1&&!cells[col+1][row].getReveal())
                    this.reveal(col+1,row);
                if(row<size-1&&col<size-1&&!cells[col+1][row+1].getReveal())
                    this.reveal(col+1,row+1);
                if(row>0&&col<size-1&&!cells[col+1][row-1].getReveal())
                    this.reveal(col+1,row-1);
                if(col>0&&row<size-1&&!cells[col-1][row+1].getReveal())
                    this.reveal(col-1,row+1);
        }
        return val==-1;
    }
    
    public void bombReveal()
    {
        for(int j=0;j<size;j++)
        {
            for(int i=0;i<size;i++)
            {
                if(cells[j][i].getVal()==-1)
                    cells[j][i].reveal();
            }
        }
    }
    public void allReveal()
    {
        for(int j=0;j<size;j++)
        {
            for(int i=0;i<size;i++)
            {
                cells[j][i].reveal();
            }
        }
    }
    
    
    
    public String toString()
    {
        String f="";
        for(int j=0;j<size;j++)
        {
            for(int i=0;i<size;i++)
            {
                f+=" "+cells[j][i];
            }
            f+="\n";
        }
        return f;
    }
}
