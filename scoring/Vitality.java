package com.onesoldier.mygame;

// All timers are simulation ticks. No wall-clock damage while paused.
public final class Vitality {
    int total=100, flash, cloudDelay, cursor;
    final int[] life=new int[16];
    final float[] x=new float[16], y=new float[16], radius=new float[16];
    public void rescue(){
        if(total>0) {total+=20; flash=-12;}
    }
    public boolean damage(int points){
        total=Math.max(0,total-points);
        flash=8;
        return total==0;
    }
    public void smoke(float cx,float cy,int size){
        int i=cursor++ % life.length;
        x[i]=cx; y[i]=cy-size*.65f; radius[i]=size*1.65f; life[i]=150;
    }
    public boolean tick(float px,float py){
        flash-=Integer.signum(flash);
        if(cloudDelay>0)cloudDelay--;
        boolean inside=false;
        for(int i=0;i<life.length;i++)if(life[i]>0){
            float dx=px-x[i],dy=py-y[i];
            if(dx*dx+dy*dy<=radius[i]*radius[i])inside=true;
            life[i]--;
        }
        if(!inside||cloudDelay!=0||total<=0)return false;
        cloudDelay=25;
        return true;
    }
}
