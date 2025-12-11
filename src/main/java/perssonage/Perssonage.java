package perssonage;

public class Perssonage {
    public Perssonage(){

    }

        String orientation = "NORD";
 final String[] directions={"NORD","EST","SUD","OUEST"};

        public String tourner(int fois) {
            int index=fois%4;
            orientation  =directions[index];
            return orientation;
        }
    }

