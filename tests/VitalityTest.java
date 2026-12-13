package com.onesoldier.mygame;
class VitalityTest {
    static void check(boolean expected) { if(!expected)throw new AssertionError(); }
    public static void main(String[] args) {
        Vitality v=new Vitality();
        check(v.total==100);
        v.rescue(); v.rescue();
        check(v.total==140);
        check(!v.damage(10)&&v.total==130);
        check(!v.damage(25)&&v.total==105);
        check(!v.damage(10)&&v.total==95);
        v.rescue(); check(v.total==115);
        v.damage(40); v.rescue(); check(v.total==95);
        v.smoke(200,200,25);v.smoke(200,200,25);
        check(!v.tick(0,0));
        int hits=0;
        for(int tick=0;tick<180;tick++)if(v.tick(200,200)){v.damage(5);hits++;}
        check(hits==6&&v.total==65);
        check(!v.tick(200,200));
        check(v.damage(90)&&v.total==0);
        v.rescue();check(v.total==0);
        v=new Vitality();
        for(int i=0;i<4;i++)check(v.damage(25)==(i==3));
        v=new Vitality();
        for(int i=0;i<10;i++)check(v.damage(10)==(i==9));
        System.out.println("Health, reserve, rescue, smoke, death and reset checks passed");
    }
}
