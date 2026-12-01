import java.util.*;
class Frequencyofcharacters
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        str = str + " ";
        String word = "";
        // to find the frequency of characters in the given word
        for(int i =0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if(ch!=' ')
            {
                word = word + ch;
            }
            else
            {
                if(word.charAt(0)==word.charAt(word.length()-1))
                {
                   System.out.print(word); 
                }
                word = " ";
            }
            System.out.println(word + " "); 
            // to print the result
            // to find frequency.of the given data.
        }
    }// to close the curly brasses.
}