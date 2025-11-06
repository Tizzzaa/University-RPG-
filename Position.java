public class Position{
    public int x = 0;
    public int y = 0;
  
 
  
    public final String[] areas = {"Campus", "The Vale", "Pritchatts Park", "Bullring", "Selly Oak"};

    public Position(int nx, int ny){
        x=nx;
        y=ny;
        
    }

    public Position(int nx, int ny, int area){
        x=nx;
        y=ny;
   
    }

    public void setPosition(int nx, int ny){
        x=nx;
        y=ny;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

  

   
    
}