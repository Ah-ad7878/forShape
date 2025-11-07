package pk.org.cas.ForLoop;

import java.util.Scanner;

public class HalfDiamondWithDifferentCounting {
    private int start,end;
    private int length;

    Scanner scanner = new Scanner(System.in);

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public HalfDiamondWithDifferentCounting(int length) {
        this.length = length;
    }

    public HalfDiamondWithDifferentCounting() {
    }

    public void halfDiamond(){
        System.out.print("Enter the length: ");
        setLength(scanner.nextInt());

        start = end = length;
        int mid = start;
        int number = start;

        for (int row = 1;row<=mid;row++){
            for (int colum = 1;colum<=length*2;colum++){
                if (colum >= start && colum <= end){
                    System.out.print(number);
                    if (colum >= mid){
                        number++;
                    }else {
                        number--;
                    }
                }else {
                    System.out.print(" ");
                    number--;
                }
            }
            System.out.println();
                start--;
                end++;
                number=length;

        }
    }

}
