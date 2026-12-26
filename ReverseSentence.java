
class ReverseSentence{
    public static void main(String[]args)
    {
        String str="I Know Programming";
        String[]words=str.split(" ");

        for(String word:words)
        {
            String Reverse="";
            for(int i=word.length()-1;i>=0;i--)
            {
                Reverse=Reverse + word.charAt(i);
            }
            System.out.print(Reverse+" ");
        }
    }
}