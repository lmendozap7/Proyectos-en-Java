/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.awt.geom.Rectangle2D;
import java.util.LinkedList;

public class VisualClass extends Rectangle2D {

    public boolean moving = false;
    public LinkedList<String> atr = new LinkedList<String>();
    public LinkedList<String> met = new LinkedList<String>();
    public String nombre;
    public double x;
    public double y;
    public double width;
    public double height;
    public static final int OUT_LEFT = 1;
    public static final int OUT_TOP = 2;
    public static final int OUT_RIGHT = 4;
    public static final int OUT_BOTTOM = 8;

    public VisualClass(int x, int y) {
        this.x = x;
        this.y = y;
        width = 100;
        height = 25 + 15 * atr.size();
    }

    public void addValues(String val) {
        atr.add(val);
        height += 15;
        }

   

//    public void addAtributos(String a) {
//        atr.add(a);
//        bordes[3] += 15;
//    }
//
//    public boolean Dentro(int x, int y) {
//        if (x > bordes[0] && x < bordes[0] + bordes[2] && y > bordes[1] + 30 && y < bordes[1] + bordes[3]) {
//            //  System.out.println("true");
//            System.out.println(x + ":" + bordes[0]);
//            return true;
//        }
//        //  System.out.println("false");
//        System.out.println(x + ":" + bordes[0]);
//        return false;
//    }
//
//    public void mover(int x, int y) {
//        bordes[0] = x - 50;
//        bordes[1] = y - 100;
//    }
    @Override
    public void setRect(double x, double y, double w, double h) {
        this.x = (float) x;
        this.y = (float) y;
        this.width = (float) w;
        this.height = (float) h;
    }

    @Override
    public int outcode(double x, double y) {
        int out = 0;
        if (this.width <= 0) {
            out |= OUT_LEFT | OUT_RIGHT;
        } else if (x < this.x) {
            out |= OUT_LEFT;
        } else if (x > this.x + this.width) {
            out |= OUT_RIGHT;
        }
        if (this.height <= 0) {
            out |= OUT_TOP | OUT_BOTTOM;
        } else if (y < this.y) {
            out |= OUT_TOP;
        } else if (y > this.y + this.height) {
            out |= OUT_BOTTOM;
        }
        return out;
    }

    @Override
    public Rectangle2D createIntersection(Rectangle2D r) {
        Rectangle2D dest = new Rectangle2D.Double();
        Rectangle2D.intersect(this, r, dest);
        return dest;
    }

    @Override
    public Rectangle2D createUnion(Rectangle2D r) {
        Rectangle2D dest = new Rectangle2D.Double();
        VisualClass.union(this, r, dest);
        return dest;
    }
     public static void union(Rectangle2D src1,
			     Rectangle2D src2,
			     Rectangle2D dest) {
	double x1 = Math.min(src1.getMinX(), src2.getMinX());
	double y1 = Math.min(src1.getMinY(), src2.getMinY());
	double x2 = Math.max(src1.getMaxX(), src2.getMaxX());
	double y2 = Math.max(src1.getMaxY(), src2.getMaxY());
	dest.setFrameFromDiagonal(x1, y1, x2, y2);

    }


    


    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public boolean isEmpty() {
        return (width <= 0.0) || (height <= 0.0);
    }
}
