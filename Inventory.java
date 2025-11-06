//package org.uob.a1;

public class Inventory {
    
    
    String[] items={"","","","","","","","","","s"};
    final int MAX_ITEMS = 10;
    
    

    public Inventory(){
        String[] items = new String[10];
        for(int i=0; i<MAX_ITEMS;i++){
            items[i] = "";
        }
    }

    public void addItem(String item){
        int x=0;
        for(int i=0;i<MAX_ITEMS;i++){
            if ("".equals(items[i])) {
                items[i]=item;
                i=11;
                x=1;
            }
            
        }
        if (x==0){
            System.out.println("Sorry your inventory is full");
        }
    }

    public int hasItem(String item){
        for(int i=0;i<MAX_ITEMS;i++){
            if(item.equals(items[i])){
                return i;
            }
        }
        return -1;
    }

    public void removeItem(String item){
        for(int i=0;i<MAX_ITEMS;i++){
            if(item.equals(items[i])){
                items[i]="";
            }
        }
    }
   
    public String displayInventory(){
        String output ="";
        for(int i=0; i<MAX_ITEMS;i++){
            output = output + items[i]+" ";
        }
        return output;
    }
}