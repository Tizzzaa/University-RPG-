
import java.util.Scanner;

public class Game{

    
    public static void main(String[] args){
            String[] valeHouses = {"Aitken", "Chamberlain", "Mason", "Shackleton", "Tennis Courts"};
            String[] pritchattsHouses = {"Ashcroft", "Oakley Court", "Pritchatts Road Houses", "The Spinney"};
            int x=0, homeBuilding = 0, homeVillage = 0, homeFlat = 0;
            Score score = new Score(20);
            Scanner input = new Scanner(System.in);
            Position pPosition = new Position(4, 2);
            Inventory inventory = new Inventory();
            String houseName="";

            Room[] allRooms = new Room[36];
            Map map = new Map(6,6);
            
            //Creating all the instances of the different rooms and areas.
            Position positionT = new Position(3,3);
            allRooms[1] = new Room("Teaching and Learning Building", "You have to majority of your lectures in this building.\nThe building is closed at night therefore it has an air of mystery around it.", 'T', positionT);
            
            Position positionL = new Position(3,2);
            allRooms[0] = new Room("Library", "24/7 Building which has near to no one in the early hours of the morning.\nHowever security is high and you need a keycard to get into this building.", 'L', positionL);
            
            Position positionCS = new Position(3,0);
            allRooms[2] = new Room("Computer Science Building", "Computers Glore.\nYou have the ability to use the computers to do whatever.", 'C', positionCS);

            Position positionGH = new Position(4,0);
            allRooms[3] = new Room("Great Hall", "Largest Room in the university.\nWould be a great place for a duel.", 'H', positionGH);

            Position positionGY = new Position(5,1);
            allRooms[4] = new Room("Gym", "Open 24/7 and filled with equipment to hide behind at night.", 'G', positionGY);

            Position positionGS = new Position(5,3);
            allRooms[5] = new Room("Guild of Students", "Many halls and meeting places in this building.", 'U', positionGS);

            Position positionTC = new Position(5,4);
            allRooms[6] = new Room("Tennis Courts", "Student Accomadation on the west side of the vale village.", 'T', positionTC);
            Position positionMA = new Position(1,4);
            allRooms[7] = new Room("Mason", "Student Accomadation on the south side of the vale village.", 'M', positionMA);

            Position positionSH = new Position(2,5);
            allRooms[8] = new Room("Shackleton", "Student Accomadation on the north side of the vale village.", 'S', positionSH);

            Position positionCH = new Position(1,5);
            allRooms[9] = new Room("Chamberlain", "Student Accomadation on the north side of the vale village.", 'C', positionCH);

            Position positionAI = new Position(4,3);
            allRooms[10] = new Room("Aitken", "Student Accomadation on the east side of the vale village.", 'A', positionAI);

            Position positionAS = new Position(0,4);
            allRooms[11] = new Room("Ashcroft", "Student Accomadation on the west side of the Pritchatts Park village.", 'A', positionAS);

            Position positionSP = new Position(0,3);
            allRooms[12] = new Room("The Spinney", "Student Accomadation on the south side of the Pritchatts Park village.", 'S', positionSP);

            Position positionOA = new Position(0,5);
            allRooms[21] = new Room("Oakley Court", "Student Accomadation on the south side of the Pritchatts Park village.", 'O', positionOA);

            Position positionPR = new Position(2,3);
            allRooms[15] = new Room("Pritchatts Road Houses", "Student Accomadation on the east side of the Pritchatts Park village.", 'R', positionPR);

            Position positionBR = new Position(4,5);
            allRooms[16] = new Room("The Bullring", "The biggest shopping outlet in the whole of Birmingham.\nMany lawless people hang around here.", 'B', positionBR);

            Position positionGC = new Position(5,5);
            allRooms[18] = new Room("Grand Central", "The biggest train station in birmingham with trains going all over the country.\nA train leaves for London in 10 minutes.", 'T', positionGC);

            Position positionSS = new Position(2,1);
            allRooms[20] = new Room("Selly Soak", "Laundry room in Selly Oak.\nIf you need to clean clothes you come here.", 'L', positionSS);

            Position positionGO = new Position(0,1);
            allRooms[22] = new Room("The Goose", "The best student pub around\nAll students get drunk here atleast once.", 'G', positionGO);

            Position positionTE = new Position(5,0);
            allRooms[23] = new Room("Tescos Express Petrol Station", "Who doesn't love a bit of petrol to burn things in flames.", 'P', positionTE);
            
            Position positionUW = new Position(3,1);
            allRooms[24] = new Room("West University Campus", "The west side of the University campus. You are able to walk to Pritchatts park from here.\nThe walk will take you three turns.\nThe buildings that are here are:\nUniversity Train station\nComputer Science Building\nLibrary", 'x', positionUW);

            Position positionUS = new Position(4,1);
            allRooms[25] = new Room("South University Campus", "The south side of the University campus. You are able to walk to Selly Oak from here.\nThe walk will take you three turns.\nThe buildings that are here are:\nThe Great Hall\nThe Gym", 'x', positionUS);

            Position positionUN = new Position(4,2);
            allRooms[26] = new Room("North University Campus", "The north side of the University campus. You are able to walk to the Vale Village from here.\nThe walk will take you three turns.\nThe buildings that are here are:\nTeaching and Learning Building", 'x', positionUN);

            Position positionUE = new Position(5,2);
            allRooms[27] = new Room("East University Campus", "The east side of the University campus.\nThe buildings that are here are:\nThe Guild of Students", 'x', positionUE);

            Position positionVW = new Position(2,4);
            allRooms[28] = new Room("West Vale Village", "The west side of the Vale Village.\nThe buildings that are here are:\nTennis Courts", 'x', positionVW);

            Position positionVS = new Position(3,4);
            allRooms[29] = new Room("South Vale Village", "The south side of the Vale Village.\nYou are able to walk to the University campus from here. The walk will take 3 turns.\nThe buildings that are here are:\nMason", 'x', positionVS);

            Position positionVN = new Position(3,5);
            allRooms[30] = new Room("North Vale Village", "The north side of the Vale Village.\nThe buildings that are here are:\nShackleton\nChamberlain", 'x', positionVN);

            Position positionVE = new Position(4,4);
            allRooms[31] = new Room("East Vale Village", "The east side of the Vale Village.\nThe buildings that are here are:\nAitken", 'x', positionVE);

            Position positionPW = new Position(0, 2);
            allRooms[32] = new Room("West Pritchatts Park", "The west side of the Pritchatts park village.\nThe buildings that are here are:\nAshcroft", 'x', positionPW);

            Position positionPS = new Position(1,2);
            allRooms[33] = new Room("South Pritchatts Park", "The south side of the Pritchatts park village.\nThe buildings that are here are:\nThe Spinney", 'x', positionPS);

            Position positionPN = new Position(1,3);
            allRooms[34] = new Room("North Pritchatts Park", "The north side of the Pritchatts park village.\nThe buildings that are here are:\nPritchatts House\nOakley Court", 'x', positionPN);

            Position positionPE = new Position(2,2);
            allRooms[35] = new Room("East Pritchatts Park", "The east side of the Pritchatts park village.\nYou can walk to the West University Campus from here\nThe buildings that are here are:\nPritchatts Road Houses", 'x', positionPE);

            Position positionSW = new Position(0,0);
            allRooms[19] = new Room("West Selly Oak", "The west side of Selly Oak.\nThe buildings that are here are:\nSelly Oak Train Station", 'x', positionSW);

            Position positionSOS = new Position(1,0);
            allRooms[17] = new Room("South Selly Oak", "The south side of Selly Oak.\nThe buildings that are here are:\nSelly Soak", 'x', positionSOS);

            Position positionSN = new Position(1,1);
            allRooms[14] = new Room("North Selly Oak", "The north side of Selly Oak.\n You can walk from here to the south side of the University Campus. The walk will take 3 turns.\nThe buildings that are here are:\nAldi\nThe Goose", 'x', positionSN);

            Position positionSE = new Position(2,0);
            allRooms[13] = new Room("East Selly Oak", "The east side of Selly Oak.\nThe buildings that are here are:\nTesco's Express Petrol Station", 'x', positionSE);


            for(int i=0;i<36;i++){
                map.createArray(allRooms[i],i);
            }

            //Allowing the user to pick which home they want to live in
            System.out.println("Hello, Welcome to 'game'.....");
            System.out.println("Please select the village that you would like to live in.");
            System.out.println("1: The Vale. 2: Pritchatts Park");
            
            while(x==0){
                    
                homeVillage = input.nextInt();
                
                if(homeVillage==1||homeVillage==2){
                    x=1;
                }
                else{
                    System.out.println("Please enter a valid number");
                }
            }
            x=0;

            if (homeVillage == 1){
                System.out.println("You have chosen Vale Village");
                System.out.println("Please choose the building you would like to live in");
                System.out.println("1: Aitken. 2: Chamberlain. 3: Mason. 4: Shackleton. 5: Tennis Courts");

                while(x==0){
                    
                    homeBuilding = input.nextInt();
                    homeBuilding--;
                    if(homeBuilding>=0&&homeBuilding<=4){
                        x=1;
                    }
                    else{
                        System.out.println("Please enter a valid number");
                    }
                }  
                x=0;
                System.out.println("Please Select a flat to live in 1-30");

                while(x==0){
                    
                    homeFlat = input.nextInt();
                    if(1<=homeFlat&&homeFlat<31){
                        x=1;
                    }
                    else{
                        System.out.println("Please enter a valid number");
                    }
                }
                
                System.out.println("You have chosen to live in "+valeHouses[homeBuilding]+" flat "+homeFlat);
                houseName = valeHouses[homeBuilding];
                

                
            }

            else if (homeVillage == 2){
                System.out.println("You have chosen Pritchatts Park");
                System.out.println("Please choose the building you would like to live in");
                System.out.println("1: Ashcroft. 2: Oakley Court. 3: Pritchatts Road Houses. 4: The Spinney.");

                while(x==0){
                    
                    homeBuilding = input.nextInt();
                    homeBuilding--;
                    if(homeBuilding>=0&&homeBuilding<=3){
                        x=1;
                    }
                    else{
                        System.out.println("Please enter a valid number");
                    }
                }  
                x=0;
                System.out.println("Please Select a flat to live in 1-30");

                while(x==0){
                    
                    homeFlat = input.nextInt();
                    if(1<=homeFlat&&homeFlat<31){
                        x=1;
                    }
                    else{
                        System.out.println("Please enter a valid number");
                    }
                }
                
                System.out.println("You have chosen to live in "+pritchattsHouses[homeBuilding]+" flat "+homeFlat);
                houseName = pritchattsHouses[homeBuilding];
                

                
            }
            Position homePosition = new Position(0,0);
            switch (homeVillage) {
                case 1: switch (homeBuilding) {
                            case 0: homePosition = positionAI; break;
                            case 1: homePosition = positionCH; break;
                            case 2: homePosition = positionMA; break;
                            case 3: homePosition = positionSH; break;
                            case 4: homePosition = positionTC; break;                           
                        }break;
                    
                case 2: switch(homeBuilding){
                            case 0: homePosition = positionAS; break;
                            case 1: homePosition = positionOA; break;
                            case 2: homePosition = positionPR; break;
                            case 3: homePosition = positionSP; break;
                        }break;
            }


            //The loop that allows the player to move the character arround the map.
            int playing = 0;
            int story = 0;
            int quest = 0;
            String a = giveStory(0,houseName);
            System.out.println(a);
            while (playing==0) { 
                
                
                String command = input.nextLine();
                command = command.toLowerCase();
                switch(command){ //Switch case that decides what to do based on what the user inputs.
                    case "help "     : System.out.println("Help\n---------------\nCommands");
                    case "party"     : if (quest==13) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                        }break;           
                    case "inventory" : System.out.println(inventory.displayInventory());break;
                    case "rooms"     : System.out.println("Rooms Visited: "+ score.getRoomsVisited()); break;
                    case "score"     : System.out.println("Score:"+score.getScore());break;              
                    case "quest"     : System.out.println(giveQuest(quest)); break;
                    case "map"       : map.createPosition(pPosition); System.out.println(map.display()); break;
                    case "story"     : System.out.println(giveStory(story,houseName)); break;
                    case "move n"    :
                    case "n"         :
                    case "m n"       :
                    case "move north":travelNorth(pPosition, allRooms);
                                        score.visitRoom();
                                        if (checkQuest(quest, homePosition, pPosition, allRooms)==true) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                            if(quest==15){
                                                int fighting=0;
                                                int npcHealth=100,pHealth=100;
                                                while (fighting==0) {
                                                    System.out.println("Pick an attack"); 
                                                    String attack = input.nextLine();
                                                    attack = attack.toLowerCase();
                                                    switch(attack){
                                                        case "slap" : 
                                                                    npcHealth -= 10;     
                                                                    System.out.println("Your Slap does 10 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you but miss hit, you only lose 5 health. Health: "+pHealth);break;
                                                        case "kick" : 
                                                                    npcHealth -= 20;     
                                                                    System.out.println("Your kick does 20 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 20;
                                                                    System.out.println("They try to kick you too and hit, you also lose 20 health. Health: "+pHealth);break;
                                                        case "punch" : 
                                                                    npcHealth -= 25;     
                                                                    System.out.println("Your Punch does 25 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you and hit, you only lose 40 health. Health: "+pHealth);break;
                                                        default: System.out.println("Please select a valid attack");
                                                    }

                                                    if (pHealth<=0) {
                                                        System.out.println("Unlucky, you have been beaten, I am now reviving you to the start of the fight");
                                                        pHealth = 100;
                                                        npcHealth= 100;
                                                    }
                                                    if (npcHealth<=0) {
                                                        quest++;story++;
                                                        System.out.println(giveStory(story, houseName));
                                                        fighting =1;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                    case "move s"    :
                    case "s"         :
                    case "m s"       :
                    case "move south":travelSouth(pPosition, allRooms);
                                        score.visitRoom();
                                        if (checkQuest(quest, homePosition, pPosition, allRooms)==true) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                            if(quest==15){
                                                int fighting=0;
                                                int npcHealth=100,pHealth=100;
                                                while (fighting==0) {
                                                    System.out.println("Pick an attack"); 
                                                    String attack = input.nextLine();
                                                    attack = attack.toLowerCase();
                                                    switch(attack){
                                                        case "slap" : 
                                                                    npcHealth -= 10;     
                                                                    System.out.println("Your Slap does 10 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you but miss hit, you only lose 5 health. Health: "+pHealth);break;
                                                        case "kick" : 
                                                                    npcHealth -= 20;     
                                                                    System.out.println("Your kick does 20 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 20;
                                                                    System.out.println("They try to kick you too and hit, you also lose 20 health. Health: "+pHealth);break;
                                                        case "punch" : 
                                                                    npcHealth -= 25;     
                                                                    System.out.println("Your Punch does 25 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you and hit, you only lose 40 health. Health: "+pHealth);break;
                                                        default: System.out.println("Please select a valid attack");
                                                    }

                                                    if (pHealth<=0) {
                                                        System.out.println("Unlucky, you have been beaten, I am now reviving you to the start of the fight");
                                                        pHealth = 100;
                                                        npcHealth= 100;
                                                    }
                                                    if (npcHealth<=0) {
                                                        quest++;story++;
                                                        System.out.println(giveStory(story, houseName));
                                                        fighting =1;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                    case "move e"    :
                    case "e"         :
                    case "m e"       :
                    case "move east" :travelEast(pPosition, allRooms);
                                        score.visitRoom();
                                        if (checkQuest(quest, homePosition, pPosition, allRooms)==true) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                            if(quest==15){
                                                int fighting=0;
                                                int npcHealth=100,pHealth=100;
                                                while (fighting==0) {
                                                    System.out.println("Pick an attack"); 
                                                    String attack = input.nextLine();
                                                    attack = attack.toLowerCase();
                                                    switch(attack){
                                                        case "slap" : 
                                                                    npcHealth -= 10;     
                                                                    System.out.println("Your Slap does 10 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you but miss hit, you only lose 5 health. Health: "+pHealth);break;
                                                        case "kick" : 
                                                                    npcHealth -= 20;     
                                                                    System.out.println("Your kick does 20 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 20;
                                                                    System.out.println("They try to kick you too and hit, you also lose 20 health. Health: "+pHealth);break;
                                                        case "punch" : 
                                                                    npcHealth -= 25;     
                                                                    System.out.println("Your Punch does 25 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you and hit, you only lose 40 health. Health: "+pHealth);break;
                                                        default: System.out.println("Please select a valid attack");
                                                    }

                                                    if (pHealth<=0) {
                                                        System.out.println("Unlucky, you have been beaten, I am now reviving you to the start of the fight");
                                                        pHealth = 100;
                                                        npcHealth= 100;
                                                    }
                                                    if (npcHealth<=0) {
                                                        quest++;story++;
                                                        System.out.println(giveStory(story, houseName));
                                                        fighting =1;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                    case "move w"    :
                    case "w"         :
                    case "m w"       :
                    case "move west" :travelWest(pPosition, allRooms);
                                        score.visitRoom();
                                        if (checkQuest(quest, homePosition, pPosition, allRooms)==true) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                            if(quest==15){
                                                int fighting=0;
                                                int npcHealth=100,pHealth=100;
                                                while (fighting==0) {
                                                    System.out.println("Pick an attack"); 
                                                    String attack = input.nextLine();
                                                    attack = attack.toLowerCase();
                                                    switch(attack){
                                                        case "slap" : 
                                                                    npcHealth -= 10;     
                                                                    System.out.println("Your Slap does 10 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you but miss hit, you only lose 5 health. Health: "+pHealth);break;
                                                        case "kick" : 
                                                                    npcHealth -= 20;     
                                                                    System.out.println("Your kick does 20 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 20;
                                                                    System.out.println("They try to kick you too and hit, you also lose 20 health. Health: "+pHealth);break;
                                                        case "punch" : 
                                                                    npcHealth -= 25;     
                                                                    System.out.println("Your Punch does 25 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you and hit, you only lose 40 health. Health: "+pHealth);break;
                                                        default: System.out.println("Please select a valid attack");
                                                    }

                                                    if (pHealth<=0) {
                                                        System.out.println("Unlucky, you have been beaten, I am now reviving you to the start of the fight");
                                                        pHealth = 100;
                                                        npcHealth= 100;
                                                    }
                                                    if (npcHealth<=0) {
                                                        quest++;story++;
                                                        System.out.println(giveStory(story, houseName));
                                                        fighting =1;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                    case "m"         :
                    case "move"      : 
                                System.out.println("In which direction would you like to move?");
                                String direction = input.nextLine();
                                direction = direction.toUpperCase(); //Converts the direction to uppercase so that whatever the user inputs it should recognise
                                switch (direction) {//switch case that decides which direction to move.
                                    case "NORTH":
                                    case "N"    :
                                        travelNorth(pPosition, allRooms);
                                        score.visitRoom();
                                        if (checkQuest(quest, homePosition, pPosition, allRooms)==true) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                            if(quest==15){
                                                int fighting=0;
                                                int npcHealth=100,pHealth=100;
                                                while (fighting==0) {
                                                    System.out.println("Pick an attack"); 
                                                    String attack = input.nextLine();
                                                    attack = attack.toLowerCase();
                                                    switch(attack){
                                                        case "slap" : 
                                                                    npcHealth -= 10;     
                                                                    System.out.println("Your Slap does 10 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you but miss hit, you only lose 5 health. Health: "+pHealth);break;
                                                        case "kick" : 
                                                                    npcHealth -= 20;     
                                                                    System.out.println("Your kick does 20 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 20;
                                                                    System.out.println("They try to kick you too and hit, you also lose 20 health. Health: "+pHealth);break;
                                                        case "punch" : 
                                                                    npcHealth -= 25;     
                                                                    System.out.println("Your Punch does 25 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you and hit, you only lose 40 health. Health: "+pHealth);break;
                                                        default: System.out.println("Please select a valid attack");
                                                    }

                                                    if (pHealth<=0) {
                                                        System.out.println("Unlucky, you have been beaten, I am now reviving you to the start of the fight");
                                                        pHealth = 100;
                                                        npcHealth= 100;
                                                    }
                                                    if (npcHealth<=0) {
                                                        quest++;story++;
                                                        System.out.println(giveStory(story, houseName));
                                                        fighting =1;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case "SOUTH":
                                    case "S"    :
                                        travelSouth(pPosition, allRooms);
                                        score.visitRoom();
                                        if (checkQuest(quest, homePosition, pPosition, allRooms)==true) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                            if(quest==15){
                                                int fighting=0;
                                                int npcHealth=100,pHealth=100;
                                                while (fighting==0) {
                                                    System.out.println("Pick an attack"); 
                                                    String attack = input.nextLine();
                                                    attack = attack.toLowerCase();
                                                    switch(attack){
                                                        case "slap" : 
                                                                    npcHealth -= 10;     
                                                                    System.out.println("Your Slap does 10 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you but miss hit, you only lose 5 health. Health: "+pHealth);break;
                                                        case "kick" : 
                                                                    npcHealth -= 20;     
                                                                    System.out.println("Your kick does 20 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 20;
                                                                    System.out.println("They try to kick you too and hit, you also lose 20 health. Health: "+pHealth);break;
                                                        case "punch" : 
                                                                    npcHealth -= 25;     
                                                                    System.out.println("Your Punch does 25 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you and hit, you only lose 40 health. Health: "+pHealth);break;
                                                        default: System.out.println("Please select a valid attack");
                                                    }

                                                    if (pHealth<=0) {
                                                        System.out.println("Unlucky, you have been beaten, I am now reviving you to the start of the fight");
                                                        pHealth = 100;
                                                        npcHealth= 100;
                                                    }
                                                    if (npcHealth<=0) {
                                                        quest++;story++;
                                                        System.out.println(giveStory(story, houseName));
                                                        fighting =1;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case "EAST" :
                                    case "E"    :
                                        travelEast(pPosition, allRooms);
                                        score.visitRoom();
                                        if (checkQuest(quest, homePosition, pPosition, allRooms)==true) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                            if(quest==15){
                                                int fighting=0;
                                                int npcHealth=100,pHealth=100;
                                                while (fighting==0) {
                                                    System.out.println("Pick an attack"); 
                                                    String attack = input.nextLine();
                                                    attack = attack.toLowerCase();
                                                    switch(attack){
                                                        case "slap" : 
                                                                    npcHealth -= 10;     
                                                                    System.out.println("Your Slap does 10 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you but miss hit, you only lose 5 health. Health: "+pHealth);break;
                                                        case "kick" : 
                                                                    npcHealth -= 20;     
                                                                    System.out.println("Your kick does 20 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 20;
                                                                    System.out.println("They try to kick you too and hit, you also lose 20 health. Health: "+pHealth);break;
                                                        case "punch" : 
                                                                    npcHealth -= 25;     
                                                                    System.out.println("Your Punch does 25 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you and hit, you only lose 40 health. Health: "+pHealth);break;
                                                        default: System.out.println("Please select a valid attack");
                                                    }

                                                    if (pHealth<=0) {
                                                        System.out.println("Unlucky, you have been beaten, I am now reviving you to the start of the fight");
                                                        pHealth = 100;
                                                        npcHealth= 100;
                                                    }
                                                    if (npcHealth<=0) {
                                                        quest++;story++;
                                                        System.out.println(giveStory(story, houseName));
                                                        fighting =1;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case "WEST" :
                                    case "W"    :
                                        travelWest(pPosition, allRooms);
                                        score.visitRoom();
                                        if (checkQuest(quest, homePosition, pPosition, allRooms)==true) {
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                            if(quest==15){
                                                int fighting=0;
                                                int npcHealth=100,pHealth=100;
                                                while (fighting==0) {
                                                    System.out.println("Pick an attack"); 
                                                    String attack = input.nextLine();
                                                    attack = attack.toLowerCase();
                                                    switch(attack){
                                                        case "slap" : 
                                                                    npcHealth -= 10;     
                                                                    System.out.println("Your Slap does 10 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you but miss hit, you only lose 5 health. Health: "+pHealth);break;
                                                        case "kick" : 
                                                                    npcHealth -= 20;     
                                                                    System.out.println("Your kick does 20 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 20;
                                                                    System.out.println("They try to kick you too and hit, you also lose 20 health. Health: "+pHealth);break;
                                                        case "punch" : 
                                                                    npcHealth -= 25;     
                                                                    System.out.println("Your Punch does 25 damage. They now have "+npcHealth+" health");
                                                                    pHealth -= 5;
                                                                    System.out.println("They try to hit you and hit, you only lose 40 health. Health: "+pHealth);break;
                                                        default: System.out.println("Please select a valid attack");
                                                    }

                                                    if (pHealth<=0) {
                                                        System.out.println("Unlucky, you have been beaten, I am now reviving you to the start of the fight");
                                                        pHealth = 100;
                                                        npcHealth= 100;
                                                    }
                                                    if (npcHealth<=0) {
                                                        quest++;story++;
                                                        System.out.println(giveStory(story, houseName));
                                                        fighting =1;
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    default:
                                        System.out.println("Sorry that is not a recognised direction I'm afraid");break; // if a direction that is not recognised is entered then it will return this statement
                                }
                                    
                                    break;
                    case "wear"     : if(quest == 11){
                                        System.out.println("What would you like to wear");
                                        String clothes = input.nextLine();
                                        clothes = clothes.toLowerCase();
                                        if (clothes.equals("green hoodie")) {
                                            System.out.println("Great Choice!");
                                            quest++;story++;
                                            System.out.println(giveStory(story, houseName));
                                        }
                                      }
                                      else{
                                        System.out.println("you cannot do that right now");
                                      }break;
                    case "look"     : System.out.println(giveDescription(pPosition, allRooms));break; // displays the description of the currently located room
                                        
                    
                    case "search"   :
                                        System.out.println("Would you like to look at any specific item");
                                        String feature = input.nextLine();
                                        feature = feature.toLowerCase();
                                        switch (pPosition.x){
                                        case 0: if(pPosition.y==1){
                                                    switch (feature){
                                                        case "glass": System.out.println("On the bottom of the glass you see a code that says 0501."); break;
                                                        case "bar"  : System.out.println("While looking at the bar the bartender asks if you left your student ID here. \nHe shows you it however it is not yours.\nThe owner lives in "+houseName+ " and therefore you tell the bartender you will drop it off.");quest++;story++;System.out.println(giveStory(story, houseName)); inventory.addItem("Student ID Card"); break;
                                                        default     : System.out.println("You cannot look at that here");
                                                    }
                                                    
                                                }
                                                else{
                                                    System.out.println("You cannot look at that here");
                                                }
                                                break;   
                                        case 1: System.out.println("You cannot look at that here");
                                        case 2: if (pPosition.y==1&&quest==2){
                                                    switch(feature){
                                                        case "washing machine": System.out.println("There is no washing in the machine whaich he claimed to put it in. The staff must have moved it");break;
                                                        case "staff"          : System.out.println("The staff informs that they took the washing out of the machine and they give it to you.");quest++;story++;pPosition.y=homePosition.y;pPosition.x=homePosition.x;System.out.println(giveStory(story,houseName));System.out.println(giveQuest(quest));break;
                                                        default               : System.out.println("The washing is not there.");
                                                    }
                                                }break;
                                        case 3: if (pPosition.y==0&&quest==9){
                                                    switch(feature){
                                                        case "front row": story++;System.out.println(giveStory(story, houseName));quest++;inventory.addItem("Green Hoodie");break;
                                                        default: System.out.println("There are no clues there");
                                                    }
                                                }
                                        case 4:
                                        case 5:
                                        }

                                        if (quest == 16&&pPosition.x==homePosition.x&&pPosition.y==homePosition.y){
                                            if(feature.equals("ollie")){
                                                quest++;story++;
                                                System.out.println(giveStory(story, houseName));
                                            }
                                        }
                                    break;
                    
                    case "quit"     : System.exit(0); // stops the code and exits
                    default         : System.out.println("That is an unrecognised command sorry");

                }



                
            }


    }

    public static String giveDescription(Position wPosition, Room[] allRooms){// the method that takes in the position of the player and returns the description of that location
        for (int i=0;i<36;i++) {
            if (wPosition.x==allRooms[i].position.x&&wPosition.y==allRooms[i].position.y){
                    return allRooms[i].getDescription();
            }  
        }
        return "This description is unavaliable sorry";
    
    }

    public static String giveName(Position wPosition, Room[] allRooms){// the method that takes in the position of the player and returns the name of that location
        for (int i=0;i<36;i++) {
            if (wPosition.x==allRooms[i].position.x&&wPosition.y==allRooms[i].position.y){
                    return allRooms[i].getName();
            }  
        }
        return "This name is unavaliable sorry";
    
    }

    public static String giveStory(int part,String houseBuilding){ // returns the current story being played out
        String[] story = new String[18];
        story[0] = "You have just finished your long day of lectures at university and standing outside the Teaching and Learning buidling on the north of the campus. \nIt is time to go home and relax for the day.";
        story[1] = "You get back to your flat and your flatmate is there in stress.\nThey explain that they need to go to work but they left their washing in the laundry.\nThey ask if you can get it for them.";
        story[2] = "You need to find the washing in the washing maciene.";
        story[3] = "You drop their washing off and think about going to the pub for a drink.";
        story[4] = "You spend the majority of the evening in the crowded Goose with your friends.\nAfter a long night, you decide to head home to sleep";
        story[5] = "Once you get back you your flat you realise that you have lost your wallet.\n Luckily, you are with you flatmate who is able to let you in and you go to sleep for the night.\n Once you wake up in the morning you decide to investigate what happened";
        story[6] = "Even though it is the early morning there are dirty glasses on tables and people drinking.\nYou decide to look around the pub for your lost items";
        story[7] = "With your new ID card you decide to head back since the card is no longer there.\nYou think to yourself that someone must have take it.";
        story[8] = "The student in your Building is very grateful that you found their ID card.\nYou explain that you have lost your wallet and ask if its possible that they have yours.\n They do not however they do remember someone in a green hoodie holding it.\nIt turns out that you both have a computer science lecture now in the CS Building so you agree to head over together.";
        story[9] = "The lecture was enjoyable but afterwards you decide to stay and look around for any possible clues";
        story[10]= "After searching on the front row you see a homemade green hoddie.\nYou take a photo of it and send it to your new friend who confirms that it was the one that they saw on the night of the incident.\nIn the front pocket of the hoddie you find a leaflet for a club night at the student guild.\nIt maybe the best idea to go there and try to get the theif to interact with you.\nFor now you decide to head home.";
        story[11]= "The opening time is fast approaching and you still dont know what to wear?";
        story[12]= "It is time to head to the guild for the club night";
        story[13]= "You think that is the theif will come up to you he will do it at some point in the night. So for now you just decide to have some drinks and have fun.\nAbout 2 hours later, someone comes up to you looking puzzled. He starts by asking you where you got this hoddie.\n You get very excited since you believe this could be the theif.\nHowever the man explains that the hoddie belongs to his friend and he would appriecate it if you gave it back.\nYou agree with the stipluation that you are able to take it to them yourself.\nHe finds this confusing but he agrees. He tells you to meet him at"+houseBuilding;
        story[14]= "After finishing partying and drinking you decide its time to head back to "+houseBuilding;
        story[15]= "As you approach the building you see the man from the club outside the building.\nYou greet him and ask him what flat number his mate is in.\nHe surprises you when he says the same flat number of you friend since you'd then expect your friend to know who the hoodie belonged to.\nHowever this surprise is nothing compared to the surprise you get when you see that the hoodie belongs to the same person who had been helping you this whole time.\nYou are filled with rage and decide to fight him, due to this comotion the whole flat comes to watch.\nYou both have 100 health. What do you do?\nKick\nPunch\nSlap";
        story[16]= "As Ollie falls to the ground!\nThe whole flat is in shock by what they have just seen\nNow all you need to do is find your wallet and get out of there.";
        story[17]= "Well done you have found your wallet. You can now leave the flat.\nCongratulations, you have succesfully found the 1st of 3 endings to my Assignment 1 game. I hope you enjoyed playing"; 
        return story[part];
    }

    public static String giveQuest(int questNum){// returns the current quest needed to complete
        String[] quests = new String[18];
        quests[0] = "Head back to your home.";
        quests[1] = "Go get your flatmates laundry";
        quests[2] = "Find your friends washing and go back home";
        quests[3] = "Head to the goose with your friends";
        quests[4] = "Head back home";
        quests[5] = "Try to find out more information about what may have happened";
        quests[6] = "Search the pub for any possible clues";
        quests[7] = "Go speak to the owner of the ID card that you found";
        quests[8] = "Go to the lecture in the computer science building";
        quests[9] = "Search the computer science building for possible clues";
        quests[10]= "Go home and prepare for the club night";
        quests[11]= "Choose an outfit to wear to the club";
        quests[12]= "Go to the guild";
        quests[13]= "PARTY";
        quests[14]= "Head back to meet with the man from the club";
        quests[15]= "FIGHT";
        quests[16]= "Look for your wallet";
        quests[17]= "You are done";
        return quests[questNum];
    }


    public static void travelNorth(Position pPosition, Room[] allRooms) {// method that allows the user to travel north
        pPosition.y++;
        if (pPosition.y>=6){
            
            pPosition.y--;
            System.out.println("You cannot go that way");
            
        }
        else{//updates the values of the players position
            
            System.out.println(giveName(pPosition, allRooms));
            System.out.println(giveDescription(pPosition, allRooms));
        }
    }

    public static void travelSouth(Position pPosition, Room[] allRooms){// method that allows the user to travel south
        pPosition.y--;
        if (pPosition.y<=-1){
            
            pPosition.y++;
            System.out.println("You cannot go that way");
            
        }
        else{//updates the values of the players position
            
            System.out.println(giveName(pPosition, allRooms));
            System.out.println(giveDescription(pPosition, allRooms));
        }
    }

    public static void travelEast(Position pPosition, Room[] allRooms){// method that allows the user to travel east
        pPosition.x++;
        if (pPosition.x>=6){

            pPosition.x--;
            System.out.println("You cannot go that way");
     
        }
        else{//updates the values of the players position
            
            System.out.println(giveName(pPosition, allRooms));
            System.out.println(giveDescription(pPosition, allRooms));
        }
    }

    public static void travelWest(Position pPosition, Room[] allRooms) {// method that allows the user to travel west
        pPosition.x--;
        if (pPosition.x<=-1){           
            pPosition.x++;
            System.out.println("You cannot go that way");          
        }
        else{//updates the values of the players position
            
            System.out.println(giveName(pPosition, allRooms));
            System.out.println(giveDescription(pPosition, allRooms));
        }
    }

    public static boolean checkQuest(int questNum, Position housePosition, Position pPosition,Room[] allRooms){
        switch (questNum) {
            case 4:
            case 14:
            case 10:
            case 7:
            case 0: return housePosition.x==pPosition.x&&housePosition.y==pPosition.y;
            case 1: return pPosition.x==allRooms[20].position.x&&pPosition.y==allRooms[20].position.y; 
            case 5:
            case 3: return pPosition.x==allRooms[22].position.x&&pPosition.y==allRooms[22].position.y;
            
            case 8:return pPosition.x==allRooms[2].position.x&&pPosition.y==allRooms[2].position.y;
            case 12: return pPosition.x==allRooms[5].position.x&&pPosition.y==allRooms[5].position.y;
            default:return false;




            


            
        }
    }
}