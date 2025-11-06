public class Room {
    private final String name, description;
    public final char symbol;
    public Position position;
    public Room(String name, String description, char symbol, Position position){
        this.name = name;
        this.description = description;
        this.symbol = symbol;
        this.position = position;
        
    }

    public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }
    public char getSymbol(){
        return symbol;
    }
    public Position getPosition(){
        return position;
    }
}
