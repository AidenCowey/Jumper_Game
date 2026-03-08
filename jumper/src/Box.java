import java.awt.*;
import java.awt.geom.Line2D;

public class Box {

    public Line2D f;
    public Line2D w1;
    public Line2D w2;
    public Line2D c;

    public int x;
    public int y;
    public int w;
    public int h;

    public Color c1 = new Color((int)((Math.random()*255)*(RR.lvl/7)), (int)((Math.random()*255)*(RR.lvl/7)), (int)((Math.random()*255)*(RR.lvl/7)));
    public Color c2 = new Color((int)((Math.random()*255)*(RR.lvl/7)), (int)((Math.random()*255)*(RR.lvl/7)), (int)((Math.random()*255)*(RR.lvl/7)));
    public Color c3 = new Color((int)((Math.random()*255)*(RR.lvl/7)), (int)((Math.random()*255)*(RR.lvl/7)), (int)((Math.random()*255)*(RR.lvl/7)));

    public Graphics g;

    public Box(int xt, int yt, int wt, int ht, Graphics gr){
        g = gr;
        x = xt;
        y = yt;
        w = wt;
        h = ht;
        f = new Line2D.Float(x,y,x+w,y);
        w1 = new Line2D.Float(x,y+1,x,y+h-1);
        w2 = new Line2D.Float(x+w,y+1,x+w,y+h-1);
        c = new Line2D.Float(x,y+h,x+w,y+h);
        g.setColor(Color.green);
        g.drawLine(x,y,x+w,y);
        g.setColor(Color.yellow);
        g.drawLine(x,y,x,y+h);
        g.drawLine(x+w,y,x+w,y+h);
        g.setColor(Color.black);
        g.drawLine(x,y+h,x+w,y+h);
    }
    public void paintb(){
        g.setColor(Color.green);
        g.drawLine(x,y,x+w,y);
        g.setColor(Color.yellow);
        g.drawLine(x,y,x,y+h);
        g.drawLine(x+w,y,x+w,y+h);
        g.setColor(Color.black);
        g.drawLine(x,y+h,x+w,y+h);
    }
    public int Collide(){
        int bool = 0;
        //0 = fall
        //1 = stand
        //2 = landing
        //3 = wall hit
        //4 = celing hit

        if(f.intersects(RR.c) && RR.cv > 0){
            bool = 1;
        }
        else if(f.intersects((RR.c)) && RR.cv == 0){
            bool = 2;
        }
        else{
            bool = 0;
        }
        return bool;
    }
    public boolean Collidewl(){
        boolean t = false;
        if(w1.intersects(RR.c)){
            t = true;
        }
        return t;
    }
    public boolean Collidewr(){
        boolean t = false;
        if(w2.intersects(RR.c)){
            t = true;
        }
        return t;
    }
    public boolean Collidec(){
        boolean t = false;
        if(c.intersects(RR.c)){
            t = true;
        }
        return t;
    }
    public void boxd(){

        g.setColor(c1);
        g.fillRect(x,y,w,h);
        g.setColor(c2);
        g.fillRect(x,y,w+1,20);
        g.setColor(c3);
        g.drawLine(x,y,x+w,y);
        g.drawLine(x,y,x,y+h);
        g.drawLine(x+w,y,x+w,y+h);
        g.drawLine(x,y+h,x+w,y+h);

    }
}
