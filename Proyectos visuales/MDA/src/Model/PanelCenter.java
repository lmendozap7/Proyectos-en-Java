package Model;

import java.awt.Point;
import java.util.LinkedList;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Container;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import mda.Main;
import org.jgraph.JGraph;
import org.jgraph.graph.DefaultEdge;
import org.jgraph.graph.DefaultGraphCell;
import org.jgraph.graph.DefaultGraphModel;
import org.jgraph.graph.GraphConstants;
import org.jgraph.graph.GraphModel;

public final class PanelCenter extends JPanel implements Serializable{

    Point p;
    public LinkedList<DefaultGraphCell> valores = new LinkedList<DefaultGraphCell>();
    GraphModel model;
    JGraph graph;
    DefaultEdge edge;
    // DefaultGraphCell[] cells = new DefaultGraphCell[4];

    public PanelCenter() {
        initComponents();
        model = new DefaultGraphModel();
        graph = new JGraph(model);
        edge = new DefaultEdge();
        graph.setCloneable(true);
        graph.setInvokesStopCellEditing(true);
        graph.setJumpToDefaultPort(true);
        DefaultGraphCell[] cells = new DefaultGraphCell[3];
        cells[0] = createVertex("Hello", 20, 20, 40, 20, Color.RED, true);
        cells[1] = createVertex("World", 140, 140, 40, 20, Color.ORANGE, true);
        // Fetch the ports from the new vertices, and connect them with the edge
        edge.setSource(cells[0].getChildAt(0));
        edge.setTarget(cells[1].getChildAt(0));
        cells[2] = edge;
        // Set Arrow Style for edge
        int arrow = GraphConstants.ARROW_TECHNICAL;
        GraphConstants.setLineEnd(edge.getAttributes(), arrow);
        GraphConstants.setEndFill(edge.getAttributes(), true);


        // Insert the cells via the cache, so they get selected
        graph.getGraphLayoutCache().insert(cells);
         this.getContentPane().add(new JScrollPane(graph));

    }

    public Container getContentPane() {
        return getRootPane().getContentPane();
    }

    public Point event(java.awt.event.MouseEvent evt) {
        p = evt.getPoint();
        new Main().lab1.setText(p.x + " evento " + p.y);
        return p;
    }

    public static DefaultGraphCell createVertex(String name, double x,
            double y, double w, double h, Color bg, boolean raised) {

        // Create vertex with the given name
        DefaultGraphCell cell = new DefaultGraphCell(name);

        // Set bounds
        GraphConstants.setBounds(cell.getAttributes(), new Rectangle2D.Double(
                x, y, w, h));

        // Set fill color
        if (bg != null) {
            GraphConstants.setGradientColor(cell.getAttributes(), bg);
            GraphConstants.setOpaque(cell.getAttributes(), true);
        }

        // Set raised border
        if (raised) {
            GraphConstants.setBorder(cell.getAttributes(), BorderFactory.createRaisedBevelBorder());

        } else // Set black border
        {
            GraphConstants.setBorderColor(cell.getAttributes(), Color.black);

            // Add a Floating Port

        }
        cell.addPort();

        return cell;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setLayout(new java.awt.BorderLayout());
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
