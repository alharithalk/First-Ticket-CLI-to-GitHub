import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int maxNoOfFeedbacks=5;
        String[] customerFeedbacks=new String[maxNoOfFeedbacks];

        Scanner input=new Scanner(System.in);

        for(int currentNoFeedBack =0; currentNoFeedBack<maxNoOfFeedbacks;currentNoFeedBack++)
        {
            System.out.printf("[%d] please enter your feed back: ",currentNoFeedBack);
            customerFeedbacks[currentNoFeedBack]=input.nextLine();

    }
        for(int currentNoFeedBack =0; currentNoFeedBack<maxNoOfFeedbacks;currentNoFeedBack++)
        {
            System.out.printf("feedback no: %d , the feed back %s\n ",currentNoFeedBack,customerFeedbacks[currentNoFeedBack]);

        }

    }
}

