public class Map {
    public final int width, height;
    final private char empty='.';
    Position mPos = new Position(0,0);
    Room[] allMap = new Room[36];
    Position pPostion;
    public Map(int width, int height){
        this.width=width;
        this.height=height;
    }

    public void placeRoom(Position pos, char symbol){
        
    }

    public String display(){
        String map="";
        for (int i=height-1;i>-1;i--) {
            for (int j=0;j<width;j++) {
                mPos.x=j;
                mPos.y=i;
                for (int k=0; k<36;k++) {
                    if (allMap[k].position.x==mPos.x&&allMap[k].position.y==mPos.y) {
                        if (pPostion.x==mPos.x&&pPostion.y==mPos.y) {
                            map = map+"@";
                        }
                        else if(allMap[k].symbol=='x'){
                            map = map+empty;
                        }
                        else{
                            map = map+allMap[k].symbol;
                        }
                        
                    }
                }
                
            }
            map = map+"\n";
        }
        return map;
    }
    public void createArray(Room room, int i){
        allMap[i] = room;
    }
    public void createPosition(Position pP){
        pPostion = pP;
    }
}
