/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package examples;

import Model.GraphLine;
import Model.VisualClass;
import java.awt.Color;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;

import org.jgraph.JGraph;
import org.jgraph.graph.DefaultEdge;
import org.jgraph.graph.DefaultGraphCell;
import org.jgraph.graph.DefaultGraphModel;
import org.jgraph.graph.GraphConstants;
import org.jgraph.graph.GraphModel;

public class HelloWorld {

	public static void main(String[] args) {

		// Construct Model and Graph
		GraphModel model = new DefaultGraphModel();
		JGraph graph = new JGraph(model);

		// Control-drag should clone selection
		graph.setCloneable(true);

		// Enable edit without final RETURN keystroke
		graph.setInvokesStopCellEditing(true);

		// When over a cell, jump to its default port (we only have one, anyway)
		graph.setJumpToDefaultPort(true);

		// Insert all three cells in one call, so we need an array to store them
		DefaultGraphCell[] cells = new DefaultGraphCell[4];

                 //test
                ArrayList<String> val1=new ArrayList<String>();
                ArrayList<String> val2=new ArrayList<String>();
                val1.add("a");
                val1.add("b");
                val1.add("c");
                val2.add("a");
                val2.add("b");
                val2.add("x");

		// Create Hello Vertex
		cells[0] = createVertex("Hello", 20, 20, Color.RED, true,val1);

		// Create World Vertex
		cells[1] = createVertex("World", 140, 140, Color.ORANGE, true,val2);
                cells[2] = createVertex("World", 100, 100, Color.CYAN, true,val2);

		// Create Edge
		DefaultEdge edge = new DefaultEdge();

		// Fetch the ports from the new vertices, and connect them with the edge
                edge.setSource(cells[0].getChildAt(0));
                //edge.setTarget(cells[1].getChildAt(0));
                edge.setTarget(cells[2].getChildAt(0));
		cells[3] = edge;
              

		// Set Arrow Style for edge
		int arrow = GraphLine.ARROW_TECHNICAL;

		//GraphLine.setLineEnd(edge.getAttributes(), arrow);
		GraphLine.setEndFill(edge.getAttributes(), true);
		GraphLine.setEndFill(edge.getAttributes(), true);

		// Insert the cells via the cache, so they get selected
		graph.getGraphLayoutCache().insert(cells);

		// Show in Frame
		JFrame frame = new JFrame();
		frame.getContentPane().add(new JScrollPane(graph));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setVisible(true);
	}

        public static String toStringAtri(String name, ArrayList<String> k){
          VisualClass vis=new VisualClass(0, 0);
            StringBuilder str=new StringBuilder();
            str.append(name.concat(" \n"));
            for (int i = 0; i < k.size(); i++) {
                 // str.append(k.get(i).concat(" \n") );
                  vis.addValues(k.get(i).concat(" \n"));
                   str.append(vis.atr.get(i).concat(" \n") );
               }
         return str.toString();
        }

	public static DefaultGraphCell createVertex(String name, double x,
			double y,  Color bg, boolean raised,ArrayList<String> k) {

                       String mode= toStringAtri(name, k);
		// Create vertex with the given name

		DefaultGraphCell cell = new DefaultGraphCell(mode);

		// Set bounds
		GraphConstants.setBounds(cell.getAttributes(), new VisualClass((int)x,(int) y));

		// Set fill color
		if (bg != null) {
			GraphConstants.setGradientColor(cell.getAttributes(), bg);
			GraphConstants.setOpaque(cell.getAttributes(), true);
		}
		// Set raised border
		if (raised)
			GraphConstants.setBorder(cell.getAttributes(), BorderFactory.createEtchedBorder(1));
		else
			// Set black border
			GraphConstants.setBorderColor(cell.getAttributes(), Color.black);

		// Add a Floating Port
		cell.addPort();

		return cell;
	}

}