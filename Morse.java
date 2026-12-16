import java.util.ArrayList;
import java.util.HashMap;
public class Morse extends ConsoleProgram
{
    public void run()
    {
        String finalS = "";
        HashMap<Character,String> code = new HashMap<Character,String>();
        code.put('a',".-");
        code.put('b',"-...");
        code.put('c',"-.-.");
        code.put('d',"-..");
        code.put('e',".");
        code.put('f',"..-.");
        code.put('g',"--.");
        code.put('h',"....");
        code.put('i',"..");
        code.put('j',".---");
        code.put('k',"-.-");
        code.put('l',".-..");
        code.put('m',"--");
        code.put('n',"-.");
        code.put('o',"---");
        code.put('p',".--.");
        code.put('q',"--.-");
        code.put('r',".-.");
        code.put('s',"...");
        code.put('t',"-");
        code.put('u',"..-");
        code.put('v',"...-");
        code.put('w',".--");
        code.put('x',"-..-");
        code.put('y',"-.--");
        code.put('z',"--..");
        code.put('1',".----");
        code.put('2',"..--");
        code.put('3',"...--");
        code.put('4',"....-");
        code.put('5',".....");
        code.put('6',"-....");
        code.put('7',"--...");
        code.put('8',"---..");
        code.put('9',"----.");
        code.put('0',"-----");
        code.put('?',"..--..");
        code.put('!',"-.-.--");
        code.put('.',".-.-.-");
        code.put(',',"--..--");
        code.put(';',"-.-.-.");
        code.put(':',"---...");
        code.put('+',".-.-.");
        code.put('-',"-....-");
        code.put('/',"-..-.");
        code.put('=',"-...-");
        code.put(' ',"/");

        HashMap<String,Character> codeTranslate = new HashMap<String,Character>();
        codeTranslate.put(".-",'a');
        codeTranslate.put("-...",'b');
        codeTranslate.put("-.-.",'c');
        codeTranslate.put("-..",'d');
        codeTranslate.put(".",'e');
        codeTranslate.put("..-.",'f');
        codeTranslate.put("--.",'g');
        codeTranslate.put("....",'h');
        codeTranslate.put("..",'i');
        codeTranslate.put(".---",'j');
        codeTranslate.put("-.-",'k');
        codeTranslate.put(".-..",'l');
        codeTranslate.put("--",'m');
        codeTranslate.put("-.",'n');
        codeTranslate.put("---",'o');
        codeTranslate.put(".--.",'p');
        codeTranslate.put("--.-",'q');
        codeTranslate.put(".-.",'r');
        codeTranslate.put("...",'s');
        codeTranslate.put("-",'t');
        codeTranslate.put("..-",'u');
        codeTranslate.put("...-",'v');
        codeTranslate.put(".--",'w');
        codeTranslate.put("-..-",'x');
        codeTranslate.put("-.--",'y');
        codeTranslate.put("--..",'z');
        codeTranslate.put(".----",'1');
        codeTranslate.put("..---",'2');
        codeTranslate.put("...--",'3');
        codeTranslate.put("....-",'4');
        codeTranslate.put(".....",'5');
        codeTranslate.put("-....",'6');
        codeTranslate.put("--...",'7');
        codeTranslate.put("---..",'8');
        codeTranslate.put("----.",'9');
        codeTranslate.put("-----",'0');
        codeTranslate.put("..--..",'?');
        codeTranslate.put("-.-.--",'!');
        codeTranslate.put(".-.-.-",'.');
        codeTranslate.put("--..--",',');
        codeTranslate.put("-.-.-.",';');
        codeTranslate.put("---...",':');
        codeTranslate.put(".-.-.",'+');
        codeTranslate.put("-....-",'-');
        codeTranslate.put("-..-.",'/');
        codeTranslate.put("-...-",'=');
        codeTranslate.put("/",' ');
        while(true)
        {
            finalS = "";
            String strL = readLine("What is your message: ");
            String str = strL.toLowerCase();
            for(int i = 0; i<str.length();i++)
            {
                char current = str.charAt(i);
                String morse = code.get(current);
                finalS += (morse + " ");
            }
            System.out.println(finalS);
            String contiue = readLine("Do you have another message: ");
            if(!contiue.equals("yes"))
            {
                break;
            }
        }
        System.out.println("");
        String use = readLine("Would you like to use reverse translater: ");
        if(use.equals("no"))
        {
            System.exit(-1);
        }
        System.out.println("");
        while(true)
        {
            ArrayList<Integer> spaceIndex = new ArrayList<Integer>();
            finalS = "";
            String cde = readLine("What is your code to translate: ");
            if(cde.equals(""))
            {
                break;
            }
            for(int i = 0; i<cde.length();i++)
            {
                char currentChar = cde.charAt(i);
                if(currentChar == ' ')
                {
                    spaceIndex.add(i);
                }
            }
            if((spaceIndex.size()) == 0)
            {
               spaceIndex.add(cde.length());
               cde += " ";
            }
            System.out.println(spaceIndex);
            
            String first = cde.substring(0,(spaceIndex.get(0)));
            finalS+= codeTranslate.get(first);
            
            String last = cde.substring(spaceIndex.get(spaceIndex.size()-1)+1);
            int h = 1;
            String currentSub1 = cde.substring(spaceIndex.get(h-1),spaceIndex.get(h));
            String current = currentSub1.substring(1);
            for(int z = first.length();z<((cde.length()-last.length())-first.length()-spaceIndex.size());z+=current.length())
            {
                System.out.println(spaceIndex.get(h));
                currentSub1 = cde.substring(spaceIndex.get(h-1),spaceIndex.get(h));
                System.out.println(currentSub1);
                current = currentSub1.substring(1);
                System.out.println(current);
                finalS+=codeTranslate.get(current);
                h++;
            }
            finalS+=codeTranslate.get(last);
            finalS = finalS.toUpperCase();
            System.out.println(finalS);
        }
    }
}
