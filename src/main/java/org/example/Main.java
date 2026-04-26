package org.example;

public class Main {
    public static void main(String[] args){
    //დავალება 1
    {
        System.out.println("დავალება 1 \n");
        int i = 1;
        while (i <= 10) {
            System.out.println(i + "*" + 3 + "=" + i * 3);
            i++;
        }
    }
        //დავალება 2
        {
            System.out.println("\nდავალება 2");
            String Phrase = "Carpe Diem!";
            int Sentence = Phrase.length();

            if (Sentence % 2 == 0) {
                System.out.println("ლუწი");
            } else {
                System.out.println("კენტი");

            }
        }
        //დავალება 3
        {
            System.out.println("\nდავალება 3");
            int[] numbers = {2, 7, 9, 11, 13, 1, 51, 15};

            for (int i = 0; i < numbers.length; i++) {
                if (i == 4) continue;
                System.out.println(numbers[i]);
            }

        }
        //დავალება 4
        {
            System.out.println("\nდავალება 4 ");
            String text = "ქეთევანი";
            int count = 0;

            for (int i = 0; i < text.length(); i++){
                char xmovani = text.charAt(i);
                if (xmovani == 'ა' || xmovani == 'ე' || xmovani =='ი' || xmovani == 'ო' || xmovani=='უ') {
                    count++;
                }
            }
            System.out.println(count);

        }
        //დავალება 5
        {
            System.out.println("\nდავალება 5");
            String text = "საქართველო";
            int count = 0 ;
            int i = 0 ;

            while (i < text.length()) {
                char xmovani = text.charAt(i);

                if (xmovani != 'ა' && xmovani != 'ე' && xmovani != 'ი' && xmovani != 'ო' && xmovani != 'უ'){
                    count++;
                }
                i++;
            }
            System.out.println(count);

        }
    }
}



