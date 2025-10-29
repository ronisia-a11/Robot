public class Robot {
    private String nom ;
    private int x ;
    private int y ;
    private String direction ;

    public Robot (String nom){
        this.nom = nom;
        this.x = 0;
        this.y = 0;
        this.direction = "est";
    }

    public Robot (String nom , int x , int y ,String direction ){
        this.nom = nom;
        this.x = x;
        this.y = y;
        this.direction = direction.toLowerCase();
    }

    //getter et setter de direction


    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getDirection() {
        return direction;
    }

    public void avance(){
        if(direction.equalsIgnoreCase("nord")){
            this.y++;
        } else if(direction.equalsIgnoreCase("sud")){
            this.y--;
        } else if (direction.equalsIgnoreCase("est")) {
            this.x++;
        } else if (direction.equalsIgnoreCase("ouest")) {
            this.x--;
        }
    }

    public void droite (){
        if (direction.equalsIgnoreCase("nord")){
            this.direction = "est";
        } else if (direction.equalsIgnoreCase("est")) {
            this.direction = "sud";
        } else if (direction.equalsIgnoreCase("sud")) {
            this.direction = "ouest";
        } else if (direction.equalsIgnoreCase("ouest")) {
            this.direction = "nord";
        }
    }

    public void affiche() {
        System.out.println("Le nom du robot est " + nom + " de position " + "("+x+ ","+y+")" + " et de direction "+ direction );
    }
}
