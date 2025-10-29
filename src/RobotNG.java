public class RobotNG extends Robot {

    public RobotNG(String nom){
        super(nom);
    }

    public RobotNG(String nom, int x, int y, String direction){
        super(nom,x,y,direction);
    }


    public void avance(int nombrePas){
        for(int i=0;i<=nombrePas;i++){
            super.avance();
        }
    }

    public void gauche(){
        super.droite();
        super.droite();
        super.droite();
    }

    public void demiTour(){
        super.droite();
        super.droite();
    }

    public void tournerGauche(){
        switch (getDirection()){
            case "ouest":
                setDirection("nord");
                break;

            case "nord":
                setDirection("est");
                break;
            case "est":
                setDirection("sud");
                break;
            default:
                setDirection("ouest");
                break;
        }
    }

    @Override
    public void affiche() {
        super.affiche();
    }

}
