class Player{
    private int hlth;
    private int dmg;
    String name;

    int geth(){
        return hlth;
    }

    Player(){
        hlth=100;
        dmg=10;
    }

    Player(String n){
        hlth=100;
        name=n;
        dmg=10;
    }

    void bonus(){
        dmg+=10;
    }

    int getdmg(){
        return dmg;
    }

    void hit(int a){
        if(a>hlth){
            hlth=0;
        } else{
            hlth-=a;
        }
    }

    boolean isal(){
        return (hlth>0);
    }
}
class game{
    static void hit(Player a, Player b){
        if(a.isal()&&b.isal()){
            b.hit(a.getdmg());
            System.out.println("Damage "+a.getdmg()+" on "+b.name);
            sts(a,b);
        }else if(!b.isal()){
            System.out.println(b.name+" is already dead");
        }
        else{
            System.out.println("Damage unsuccesfull");
        }
    }
    
    static void phl(Player a){
        System.out.println(a.name+" health: "+a.geth());
    }

    static void sts(Player a,Player b){
        phl(a);
        phl(b);
    }
    
    public static void main(String as[]){
        Player a=new Player("P1");
        Player b=new Player("P2");
        sts(a,b);
        hit(a,b);
        a.bonus();
        b.bonus();
        hit(b,a);
        hit(b,a);
        hit(b,a);
        hit(a,b);
        hit(b,a);
        hit(b,a);
        hit(b,a);
        hit(b,a);
    }
}