import java.util.*;
import java.io.*;
public class PokemonArena{
 private static ArrayList<Pokemon>pokes = new ArrayList<Pokemon>();
 private static ArrayList<Pokemon>team = new ArrayList<Pokemon>();
 private static ArrayList<Pokemon>enemy = new ArrayList<Pokemon>();
// private static String[]allPokes=new String[28];

   public static void main(String[]args) throws IOException{
    load();
   select();
   Battle b=new Battle(team,enemy);
   b.selectStartPokemon();
   b.battle();

   }

 public static void load() throws IOException{
  Scanner inFile = new Scanner (new BufferedReader(new FileReader("pokemon.txt")));
  int n = Integer.parseInt(inFile.nextLine());
  //System.out.println(n);

  for(int i=0; i<n; i++){
   String newLine=inFile.nextLine();
   Pokemon p=new Pokemon(newLine);

   pokes.add(p);
   //String pokeName=pokes(i);
   //allPokes[i]=pokeName;




  }
 }

 public static void showAll(){
  for(int i=0; i<pokes.size(); i++){
   System.out.printf("%2d. %s\n", i+1, pokes.get(i));
  }

 }

 public static void select(){
  showAll();
  System.out.println("\nChoose your 4 Pokemon!");
  Scanner kb=new Scanner(System.in);
  int c=0;

  while(team.size()<4){

   System.out.printf("%1d."+" Pokemon Number: ",c+1);
   int teamPokes=kb.nextInt();
   Pokemon sel=pokes.get(teamPokes-1);
   if(team.contains(sel)){
    team.remove(sel);
   }
   else{
    team.add(sel);

   }

   c++;
  }
  for(int t=0;t<team.size();t++){
   pokes.remove(team.get(t));
  }
  for(int w=0;w<pokes.size();w++){
   enemy.add(pokes.get(w));

  }

///////////////////////////
  for(int x=0;x<team.size();x++){
   pokes.add(x,team.get(x));
  }


  System.out.println(team+"\n"+team.size()+"\n");
  

 }



}
class Pokemon{
 private String name,type,resistance,weakness;
 private int hp,numAttacks;
 private Attack[] attacks;


 //reserved for attacks stuff
 private String[] nameAttack;
 private int[]damageNum;
 private int[]costNum;
 private String[] specialTrait;


 public Pokemon(String line){
  String[]stats=line.split(",");
  name=stats[0];
  hp=Integer.parseInt(stats[1]);
  type=stats[2];
  resistance=stats[3];
  weakness=stats[4];
  numAttacks=Integer.parseInt(stats[5]);
  attacks = new Attack[numAttacks];
  //reserved
  nameAttack=new String[numAttacks];
  damageNum=new int[numAttacks];
  costNum=new int[numAttacks];
  specialTrait=new String[numAttacks];

  for(int i = 0; i<numAttacks; i++){
   String aname = stats[6 + i*4];
   int cost=Integer.parseInt(stats[7+i*4]);
   int dam=Integer.parseInt(stats[8+i*4]);
   String spec=stats[9+i*4];

   nameAttack[i]=aname;
   costNum[i]=cost;
   damageNum[i]=dam;
   specialTrait[i]=spec;

   attacks[i] = new Attack(aname,cost,dam,spec);
  }
  
 }

 public String getType(){
  return type;
 }
 public String getResist(){
  return resistance;

 }
 public String getWeak(){
  return weakness;
 }
 public String[] getAttackName(){
  return nameAttack;
 }
 public int[] getAttackCost(){
  return costNum;
 }
 public int[] getAttackDamage(){
  return damageNum;
 }
 public String[] getSpecialName(){
  return specialTrait;
 }
 public Attack[] getAttack(){
  return attacks;
 }
 public int getHP(){
  return hp;
 }
 public String getName(){
  return name;
 }


  //<name>,<hp>,<type>,<resistance>,<weakness>,<num attacks>,[<attack name>, <energy cost>,<damage>,<special>]



 /*6 types
  *1. Earth   Weakness: water,grass   Resist: electric,
  *2. Fire   weakness: water,earth   Resist: fire
  *3. Grass   weakness: fire     Resist:
  *4. Water   weakness: electric,grass  Resist:
  *5. Fighting  weakness: none     Resist:
  *6. Electric  weakness: earth     Resist:
  */

 public String toString(){
  return name+" HP:"+hp+", A "+type+" type "+"with "+numAttacks+" attacks, "+Arrays.toString(attacks);
 }
}
class Attack{
 private String name,special;
 private int cost,damage;



 public Attack(String n, int c, int d, String s){
  this.name=n;
  this.cost=c;
  this.damage=d;
  this.special=s;
 }
 public String getNameAttack(){
  return name;
 }
 public String toString(){
  return name + " Cost:"+cost + " Damage:"+damage + " Special:"+special;
 }

}
class Battle{
 ArrayList<Pokemon>trainer;
    ArrayList<Pokemon>rival;
    int goodEnergy=50;
    int badEnergy=50;
    Pokemon badGuy;
    Pokemon start;

    int badHealth;
    int goodHealth;
    
    String goodType;
    String badType;
    
    

  public Battle(ArrayList<Pokemon> good, ArrayList<Pokemon> bad){
   this.trainer=good;
   this.rival=bad;
   



  }
  public  void showRemainingTeam(){
   System.out.println("Your Remaning Pokemon");

   for(int i=0; i<trainer.size(); i++){
   System.out.printf("%2d. %s\n", i+1, trainer.get(i));

  }
  }
  public  void showTeam(){
   System.out.println("Your Pokemon");

   for(int i=0; i<trainer.size(); i++){
   System.out.printf("%2d. %s\n", i+1, trainer.get(i));

  }

  }
  public  void selectStartPokemon(){
   showTeam();

   Scanner kb=new Scanner(System.in);
   System.out.println("Select your first Pokemon to battle!: ");
   int s=kb.nextInt();
   start=trainer.get(s-1);
   
   System.out.println("Trainer: "+start.getName()+", I choose you!");





   int r=randint(0,23);
   badGuy=rival.get(r);

   System.out.println("Rival: "+badGuy.getName()+", I choose you!");

   badHealth=badGuy.getHP();
   goodHealth=start.getHP();


   goodType=start.getType();
   badType=badGuy.getType();
   
   
   
   System.out.println(goodType);
   System.out.println(badType);
   
   
   
   
  }
 
  public int totalDamage(int dam,String type,Pokemon target){
    if(target.getResist()==type){
      dam/=2;
    }
    if(target.getWeak()==type){
      dam*=2;
    }
    return dam;
  
  }
  

//**********for the enemy pokemon to attack after good pokemon attacks*******\\
  public void badGuyAttacks(){
   String[]badAttackName=badGuy.getAttackName();
   int[]badCost=badGuy.getAttackCost();
   int[]badDamage=badGuy.getAttackDamage();
   String[]badSpecial=badGuy.getSpecialName();
   System.out.println(badAttackName.length);
   int num=badAttackName.length;

   String enemyUseAttack=badAttackName[num-1];
   String enemySpecialAbility=badSpecial[num-1];

   int enemyDamageDone=badDamage[num-1];
   int enemyCostOfAttack=badCost[num-1];
   
   
   if(enemyCostOfAttack<=badEnergy){

    badEnergy-=enemyCostOfAttack;
    System.out.println(badGuy.getName()+" Use "+enemyUseAttack);
   System.out.println("It did "+enemyDamageDone+" damage!");


   }
   else if(enemyCostOfAttack>=badEnergy){
    System.out.println("You don't have enough energy!");
    System.out.println("Use a different attack: ");
    num=badAttackName.length-1;
    if(num<badAttackName.length){
     num=badAttackName.length+1;
    }


    if(num>badAttackName.length){
     num=badAttackName.length;
    }
    enemyUseAttack=badAttackName[num-1];
    enemySpecialAbility=badSpecial[num-1];
    enemyDamageDone=badDamage[num-1];
    enemyCostOfAttack=badCost[num-1];
    
    System.out.println(badGuy.getName()+" Use "+enemyUseAttack);
   System.out.println("It did "+enemyDamageDone+" damage!");
   }
   else{
    System.out.println("PASS!");
   }


   int dam=totalDamage(enemyDamageDone,badType,start);
   goodGetDamaged(dam);

  }
  /////////////////////////////////////////////
  //**************for when the good pokemon gets damaged*********************\\
  public void goodGetDamaged(int damageLost){
   int[]badCost=badGuy.getAttackCost();
    int[]badDamage=badGuy.getAttackDamage();


    System.out.println(start.getName()+" Health was "+goodHealth);
    
    
    
    
    if(goodHealth<damageLost){
     goodHealth=damageLost;
    }
    
    goodHealth-=damageLost;
    System.out.println(goodHealth);
    if(badEnergy<50){
     badEnergy+=10;
    }
    else{
     badEnergy=badEnergy;
    }
    if(goodHealth==0){
      goodGuyChoose();

    }
    else if(goodHealth>0){
     battle();
    }
  }
  //////////////////////////////////////////////////////////
  //************once your pokemon faints, you will have to choose a new pokemon**********\\
  public void goodGuyChoose(){
   System.out.println("Trainer: "+start.getName()+", Return!");
   trainer.remove(start);
   showRemainingTeam();
   Scanner kb=new Scanner(System.in);
   System.out.println("Select your next Pokemon to battle!: ");
   int s=kb.nextInt();
   start=trainer.get(s-1);
   goodHealth=start.getHP();
   goodType=start.getType();
   
   System.out.println("Trainer: "+start.getName()+", I choose you!");
   if(trainer.size()==0){
     lose();
   }
   else{
    badGuyAttacks();
   }




  }
  ////////////////////////////////////////
  //************once the enemy pokemon faints, they will have to choose a new pokemon**********\\
  public void badGuyChoose(){
   System.out.println("Rival: "+badGuy.getName()+", Return!");
   rival.remove(badGuy);
   System.out.println(rival.size());
   int r=randint(0,rival.size());
    badGuy=rival.get(r);
    System.out.println("Rival: "+badGuy.getName()+", I choose you!");
    badHealth=badGuy.getHP();
    badType=badGuy.getType();
    
    if(rival.size()==0){
     win();
    }
    else{
     battle();
    }

  }
  ///////////////////////////////////////////////
  
  //**************for the enemy pokemon to take damage***************************\\
  public void takeDamage(int damaged){
   int[]cost=start.getAttackCost();
   int[]damage=start.getAttackDamage();

   
   if(badHealth<badGuy.getHP()){
    badHealth=badHealth;
   }
   System.out.println(badGuy.getName()+" Health was "+badHealth);
   
   
   
   
   
   if(badHealth<damaged){
    badHealth=damaged;
   }
   badHealth-=damaged;

  
   
   System.out.println(badHealth);
   if(goodEnergy<50){
    goodEnergy+=10;
   }
   else{
    goodEnergy=goodEnergy;
   }
   if(badHealth==0){
    badGuyChoose();
   }
   else if(badHealth>0){
    badGuyAttacks();
   }


  }
  //////////////////////////////////////////

  //**********for the good pokemon to battle******\\
  public void battle(){
   
   System.out.println(start.getName()+" Knows ");
   String[]attackName=start.getAttackName();
   for(int i=0;i<attackName.length;i++){
    System.out.printf("%2d. %s\n",i+1,attackName[i]);
   }
   int[]cost=start.getAttackCost();
   int[]damage=start.getAttackDamage();
   String[]special=start.getSpecialName();

   Scanner kb=new Scanner(System.in);

   System.out.println("Choose an attack: ");
   int a=kb.nextInt()-1;

   String useAttack=attackName[a];
   String specialAbility=special[a];
   int damageDone=damage[a];
   int costOfAttack=cost[a];
   

   if(costOfAttack<=goodEnergy){

    goodEnergy-=costOfAttack;
    System.out.println(start.getName()+" Use "+useAttack);
    System.out.println("It did "+damageDone+" damage!");

   }
   else if(costOfAttack>=goodEnergy){
    System.out.println("You don't have enough energy!");
    System.out.println("Choose a different attack: ");
    a=kb.nextInt()-1;
    useAttack=attackName[a];
    specialAbility=special[a];
    damageDone=damage[a];
    costOfAttack=cost[a];
    
    System.out.println(start.getName()+" Use "+useAttack);
    System.out.println("It did "+damageDone+" damage!");
   }
   else{
    System.out.println("PASS!");
   }
   int dam=totalDamage(damageDone,goodType,badGuy);
   takeDamage(dam);

  }
  /////////////////////////////////////////







//************when you win the game and be crowned "Trainer Supreme"
  public void win(){
   if(rival.size()==0 && trainer.size()>0){
    System.out.println("You are Trainer Supreme");

   }
  }
  //*******************When you lose the game and be crowned "Loser Supreme"
  public void lose(){
    if(rival.size()>0 && trainer.size()==0){
     System.out.println("You are Loser Supreme");
    }
  }
  //randint method
  public static int randint(int low, int high){
  return (int)(Math.random()*(high-low+1)+low);
 }



}
