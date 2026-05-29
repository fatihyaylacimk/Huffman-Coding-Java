import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class HuffmanTreeVisualizer extends JPanel {

    private HuffmanNode root;
    private Map<Character, String> codes;

    public HuffmanTreeVisualizer(HuffmanNode root, Map<Character, String> codes) {
        this.root = root;
        this.codes = codes;
        setBackground(Color.WHITE);
    }

    public static void showTree(HuffmanNode root, Map<Character, String> codes) {
        JFrame frame = new JFrame("Huffman Tree Visualization");

        HuffmanTreeVisualizer panel = new HuffmanTreeVisualizer(root, codes);

        JScrollPane scrollPane = new JScrollPane(panel);
        panel.setPreferredSize(new Dimension(1400, 800));

        frame.add(scrollPane);
        frame.setSize(1000, 700);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g = (Graphics2D) graphics;
        g.setStroke(new BasicStroke(2));
        g.setFont(new Font("Arial", Font.PLAIN, 13));

        if (root != null) {
            drawTree(g, root, getWidth() / 2, 50, getWidth() / 4);
        }
    }

    private void drawTree(Graphics2D g, HuffmanNode node, int x, int y, int horizontalGap) {
        if (node == null) {
            return;
        }

        int nodeWidth = 80;
        int nodeHeight = 45;

        if (node.left != null) {
            int childX = x - horizontalGap;
            int childY = y + 100;

            g.drawLine(x, y + nodeHeight / 2, childX, childY - nodeHeight / 2);
            g.drawString("0", (x + childX) / 2 - 10, (y + childY) / 2);

            drawTree(g, node.left, childX, childY, horizontalGap / 2);
        }

        if (node.right != null) {
            int childX = x + horizontalGap;
            int childY = y + 100;

            g.drawLine(x, y + nodeHeight / 2, childX, childY - nodeHeight / 2);
            g.drawString("1", (x + childX) / 2 + 10, (y + childY) / 2);

            drawTree(g, node.right, childX, childY, horizontalGap / 2);
        }

        g.setColor(new Color(230, 240, 255));
        g.fillOval(x - nodeWidth / 2, y - nodeHeight / 2, nodeWidth, nodeHeight);

        g.setColor(Color.BLACK);
        g.drawOval(x - nodeWidth / 2, y - nodeHeight / 2, nodeWidth, nodeHeight);

        if (node.isLeaf()) {
            String characterText;

            if (node.character == ' ') {
                characterText = "SPACE";
            } else {
                characterText = String.valueOf(node.character);
            }

            String code = codes.get(node.character);

            g.drawString(characterText + " : " + node.frequency, x - 30, y - 3);
            g.drawString(code, x - 25, y + 14);
        } else {
            g.drawString(String.valueOf(node.frequency), x - 10, y + 5);
        }
    }
}
