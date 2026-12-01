import java.util.*;
class acceptthechracter
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine().toUpperCase();
        String res = "";
        for(int i = 0 ; i < str.length();i++)
        {
        char ch = str.charAt(i);
          if(Character.isLetter(ch))
          {  
          if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
          {
            res = res+(char)(ch+1);
          }
          else
          {
            res = res+(char)(ch-1);
          }
        }
          else
          {
              res = res+ch;
          }
          System.out.print(res);
        }
    }
}
