import java.util.Scanner;

public class Test {
    public static void main(String[] args) throws Exception {
        Context context=new Context();
        Scanner scanner=new Scanner(System.in);
        while(true){
            System.out.println("Quelle stratégie?");
            String strategyName=scanner.nextLine();
            Class StrategyClass=Class.forName(strategyName);
            Strategy strategy=(Strategy)StrategyClass.newInstance();
            context.setStrategy(strategy);
            context.applystrategy();
        }

    }
}
