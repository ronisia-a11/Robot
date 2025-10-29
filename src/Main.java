
public class Main {
    public static void main(String[] args) {

        Robot [] robot = {
                new Robot("Max"),
                new Robot("Edith",2,3,"nord"),
                new RobotNG("maxwell"),
                new RobotNG("zoro",1,4,"ouest"),

        };

       for (Robot rob : robot) {
           rob.affiche();
       }

    }

}