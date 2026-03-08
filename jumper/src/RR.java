import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.font.LineMetrics;
import java.awt.geom.Line2D;
import java.awt.image.BufferedImage;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class RR extends JFrame implements Runnable, KeyListener {

    public BufferedImage pic;
    public Graphics gr;
    public ArrayList<Box> B;
    public static Rectangle c;
    public static int cv;
    public static double lvl = 7;
    public static int cxv;
    public int ji;
    public double rr = 0;
    public double gg = 0;
    public double bb = 0;
    public boolean rup = true;
    public boolean gup = true;
    public boolean bup = true;
    public boolean j = false;
    public boolean r = true;
    public boolean cj = true;
    public boolean s = false;
    public boolean red = false;

    public RR(){
        B = new ArrayList<>();
        setSize(1920,1080);

            pic = new BufferedImage(1920,1080,BufferedImage.TYPE_INT_ARGB);
        gr = pic.getGraphics();
        setVisible(true);
        new Thread(this).start();
        addKeyListener(this);
        c = new Rectangle(450,500,50,80);
        lvlc();
        red = true;
    }
    public void run(){
        while (true) {
            repaint();

            try{
                Thread.sleep(10);
            }
            catch(Exception e){
            }
        }
    }
    public void paint(Graphics g){

        if (red){
                if (c.y <= 0) {
                    c.y = c.y + 1080;
                    lvl = lvl + 1;
                    lvlc();
                }
                if (c.y >= 1080) {
                    c.y = c.y - 1080;
                    lvl = lvl - 1;
                    lvlc();
                }
            if (rr > 255){
                rr = 255;
                rup = false;
            }
            if (gg > 255){
                gg = 255;
                gup = false;
            }
            if (bb > 255){
                bb = 255;
                bup = false;
            }
            if (rr < 0){
                rr = 0;
                rup = true;
            }
            if (gg < 0){
                gg = 0;
                gup = true;
            }
            if (bb < 0){
                bb = 0;
                bup = true;
            }
            System.out.println((rr/(9-lvl)));
            System.out.println((gg/(9-lvl)));
            System.out.println((bb/(9-lvl)));

            gr.setColor(new Color(255-(int)(rr*(lvl/7)), 255-(int)(gg*(lvl/7)), 255-(int)(bb*(lvl/7))));
            System.err.println(rr);
            System.err.println(gg);
            System.err.println(bb);
            if (rup){
                rr = rr + 1;
            }
            if (gup){
                gg = gg + 2;
            }
            if (bup){
                bb = bb + 3;
            }
            if (!rup){
                rr = rr - 2;
            }
            if (!gup){
                gg = gg - 3;
            }
            if (!bup){
                bb = bb - 1;
            }
            gr.fillRect(0,0,1920,1080);
            boolean a = false;
            boolean did = false;
            boolean aa = true;
            int toggle = 0;
            int toggle2 = 0;
            for(int i = 0; i < B.size(); i++){
                B.get(i).boxd();
            }
            for(int i = 0; i < B.size(); i++){
                if(B.get(i).Collidewl() && B.get(i).Collide() == 1){//if hit wall and ground
                    did = true;
                        if (Math.abs((c.x+50) - B.get(i).x) < Math.abs((c.y+80)-B.get(i).y)){
                            toggle = 1;
                        }
                        else{
                            toggle = 2;
                        }
                    aa = false;
                }
                if(B.get(i).Collidewr() && B.get(i).Collide() == 1){//if hit wall and ground
                    did = true;
                        if (Math.abs((c.x) - (B.get(i).x + B.get(i).w)) < Math.abs((c.y+80)-B.get(i).y)){
                            toggle = 1;
                        }
                        else{
                            toggle = 2;
                        }
                    aa = false;
                }
                if(B.get(i).Collidewr() && B.get(i).Collidec()){//if hit wall and celing
                    did = true;
                        if (Math.abs((c.x) - (B.get(i).x + B.get(i).w)) < Math.abs((c.y)-(B.get(i).y+B.get(i).h))){
                            toggle2 = 1;
                        }
                        else{
                            toggle2 = 2;
                        }
                    aa = false;
                }
                if(B.get(i).Collidewl() && B.get(i).Collidec()){//if hit wall and celing
                    did = true;
                        if (Math.abs((c.x+50) - B.get(i).x) < Math.abs((c.y)-(B.get(i).y+B.get(i).h))){
                            toggle2 = 1;
                        }
                        else{
                            toggle2 = 2;
                        }
                    aa = false;
                }
                if(B.get(i).Collidec() && ((toggle2 == 0) || (toggle2 == 2))){
                    did = true;
                    c.y = B.get(i).y + B.get(i).h + 1;
                    cv = -cv;
                }
                if(B.get(i).Collidewl() && ((toggle == 0) || (toggle == 1)) && ((toggle2 == 0) || (toggle2 == 1))){//if hit wall
                    did = true;
                        c.x = B.get(i).x-51;
                    cxv = -cxv;
                    aa = false;
                }
                if(B.get(i).Collidewr() && ((toggle == 0) || (toggle == 1)) && ((toggle2 == 0) || (toggle2 == 1))){//if hit wall
                    did = true;
                        c.x = B.get(i).x+B.get(i).w+1;
                    cxv = -cxv;
                    aa = false;
                }
                if(B.get(i).Collide() == 1 && ((toggle == 0) || (toggle == 2))){//if hit ground
                    did = true;
                    ji = 0;
                    cj = true;
                    c.y = B.get(i).y-80;
                    cxv = 0;
                    cv = 0;
                    a = true;
                }
                else if (B.get(i).Collide() == 2){//if on ground
                    did = true;
                    c.y = B.get(i).y-80;
                    a = true;
                }
                if (did){
                    break;
                }
            }
            if(!a && aa){
                cj = false;
                c.y = c.y + cv;
                c.x = c.x + cxv;
                if(cv < 50){
                    cv = cv + 1;
                }
            }


            int v = 0;
            if (r) v = 50;
            gr.setColor(new Color (255-(int)(rr*(lvl/7)), 255-(int)(gg*(lvl/7)), 255-(int)(bb*(lvl/7))));
            if (j){
                gr.fillRect(c.x,c.y+50,c.width,c.height - 50);
                gr.setColor(Color.black);
                float tt = ((c.height - 50) * ((1200 - ji*10) / 120))/10;
                gr.setColor(new Color((int)(rr*(lvl/7)), (int)(gg*(lvl/7)), (int)(bb*(lvl/7))));
                gr.fillRect(c.x,c.y+50,c.width,(int)tt);
                gr.setColor(Color.black);
                gr.drawRect(c.x,c.y+50,c.width,c.height - 50);
                gr.setColor(new Color((int)(rr*(lvl/7)*.9), (int)(gg*(lvl/7)*.9), (int)(bb*(lvl/7)*.9)));
                gr.drawLine(c.x+v,c.y+50,c.x + v,c.y +c.height);
                ji = ji + 1;
            }
            else{
                double tempt =  93 + Math.abs((cv * 3.25));
                gr.setColor(new Color((int)(rr*(lvl/7)), (int)(gg*(lvl/7)), (int)(bb*(lvl/7))));
                gr.fillRect(c.x,c.y,c.width,c.height);
                gr.setColor(new Color((int)(rr*(lvl/7)*.9), (int)(gg*(lvl/7)*.9), (int)(bb*(lvl/7)*.9)));
                gr.drawRect(c.x,c.y,c.width,c.height);
                gr.drawLine(c.x+v,c.y,c.x + v,c.y + c.height);
                if(ji > 0){
                    if(ji > 120){
                        ji = 120;
                    }
                    cv = (int)-Math.sqrt(ji) * 3;
                    if(r){
                        cxv = (int)(Math.sqrt(ji/3) * 2);
                    }
                    else{
                        cxv = -(int)(Math.sqrt(ji/3) * 2);
                    }
                }
                ji = 0;
            }
            g.drawImage(pic,0,0,this);
        }
    }
    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode();
        switch(code){
            case KeyEvent.VK_SPACE : {
                if(cj){
                    j = true;
                }
                break;
            }
            case KeyEvent.VK_LEFT : {
                r = false;
                break;
            }
            case KeyEvent.VK_RIGHT : {
                r = true;
                break;
            }
        }
    }
    public void keyReleased(KeyEvent e){
        int code = e.getKeyCode();
        switch(code){
            case KeyEvent.VK_SPACE : {
                j = false;
                break;
            }
            case KeyEvent.VK_R : {
                lvl = 7;
                c.y = 500;
                c.x = 450;
                cxv = 0;
                lvlc();
                break;
            }
        }
    }
    public void lvlc(){
        switch((int)lvl) {
            case 0 : {
                B.clear();
                B.add(new Box(0,980,1920,100,gr));
                B.add(new Box(1820,0,100,1080,gr));
                B.add(new Box(750,780,100,400,gr));
                B.add(new Box(0,0,100,1080,gr));
                B.add(new Box(950,580,100,600,gr));
                B.add(new Box(400,350,150,50,gr));
                B.add(new Box(200,100,100,50,gr));
                break;
            }
            case 1 : {
                B.clear();
                B.add(new Box(0,0,100,1080,gr));
                B.add(new Box(1820,0,100,1080,gr));
                B.add(new Box(700,950,100,50,gr));
                B.add(new Box(250,750,100,100,gr));
                B.add(new Box(350,350,100,100,gr));
                B.add(new Box(850,450,200,70,gr));
                B.add(new Box(1300,250,100,70,gr));
                break;
            }
            case 2 : {
                B.clear();
                B.add(new Box(0,0,100,1080,gr));
                B.add(new Box(1820,0,100,1080,gr));
                B.add(new Box(1700,900,120,70,gr));
                B.add(new Box(1600,400,220,70,gr));
                B.add(new Box(1600,0,70,200,gr));
                B.add(new Box(1670,150,40,30,gr));
                B.add(new Box(600,600,600,70,gr));
                break;
            }
            case 3 : {
                B.clear();
                B.add(new Box(0,0,100,1080,gr));
                B.add(new Box(1820,0,100,1080,gr));
                B.add(new Box(1600,550,70,600,gr));
                B.add(new Box(1670,550,40,30,gr));
                B.add(new Box(1670,0,150,400,gr));
                B.add(new Box(1670,850,40,30,gr));
                B.add(new Box(780,650,40,95,gr));
                B.add(new Box(500,400,100,250,gr));
                B.add(new Box(100,150,150,35,gr));
                break;
            }
            case 4 : {
                B.clear();
                B.add(new Box(0,0,100,1080,gr));
                B.add(new Box(1820,0,100,1080,gr));
                B.add(new Box(400,800,150,40,gr));
                B.add(new Box(520,680,30,100,gr));
                B.add(new Box(160,550,50,40,gr));
                B.add(new Box(350,300,50,40,gr));
                B.add(new Box(1100,0,50,350,gr));
                B.add(new Box(1100,480,50,1000,gr));
                break;
            }
            case 5 : {
                B.clear();
                B.add(new Box(0,0,100,1080,gr));
                B.add(new Box(1820,0,100,1080,gr));
                break;
            }
            case 6 : {
                B.clear();
                B.add(new Box(0,0,100,1080,gr));
                B.add(new Box(1820,0,100,1080,gr));
                break;
            }
            case 7 : {
                B.clear();
                B.add(new Box(0,0,100,1080,gr));
                B.add(new Box(1820,0,100,1080,gr));
                B.add(new Box(200,750,600,30,gr));
                break;
            }
        }
    }
    public void keyTyped(KeyEvent e){

    }
    public static void main (String[] args){
        RR g = new RR();
    }
}
