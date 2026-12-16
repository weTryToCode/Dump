import java.util.*;

public class MineSweeper
{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        Board b=new Board(9);
        
        System.out.println("Where is your first move(type as a single number no spaces collums then rows)");
        int startPlace=in.nextInt();
        start(b,startPlace);
        
        boolean win=true;
        while((Math.pow(b.getSize(),2)-b.spacesRevealed())>b.getBomb()&&win)
        {
            System.out.println(b);
            System.out.println("Where is your next move(type as a single number no spaces collums then rows)");
            int move=in.nextInt();
            move-=11;
            int col=move/10;
            int row=move%10;
            in.nextLine();
            System.out.println("What is your next move(Reveal(r)(/flag(f))");
            String type=in.nextLine();
            if(type.length()>0&&Character.toLowerCase(type.charAt(0))=='f')
            {
                b.flag(col,row);
            }
            else
            {
                if(b.reveal(col,row))
                {
                    win=false;
                }
            }
        }
        b.bombReveal();
        System.out.println(b);
        if(win)
            System.out.println("You won");
        else
            System.out.println("You lost try again");
        
        
        
        
    }
    
    public static void start(Board play,int startPlace)
    {
        startPlace-=11;
        int col=startPlace/10;
        int row=startPlace%10;
        play.bombPlace(col,row);
        
    }
}
