import org.mapsforge.map.awt.graphics.TextStroke;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class WayLabelRepro {
    private static final String[][] LABELS = {
            {"Persian", "دادگستر"},
            {"Arabic with vowel marks", "شَارِعُ الْجَامِعَةِ"},
            {"Hebrew with a route number", "רחוב הרצל 12 (A4)"},
            {"Latin", "Park Avenue"}
    };

    private static void drawWayLabel(Graphics2D graphics, String text, Font font, Shape path) {
        FontRenderContext context = graphics.getFontRenderContext();
        Shape outline = new TextStroke(text, font, context, false, false).createStrokedShape(path);
        graphics.setStroke(new BasicStroke(2));
        graphics.setColor(new Color(0xd5ddd8));
        graphics.draw(path);
        graphics.setColor(Color.WHITE);
        graphics.draw(outline);
        graphics.setColor(new Color(0x183026));
        graphics.fill(outline);
    }

    public static void main(String[] args) throws Exception {
        Font font = new Font(Font.SANS_SERIF, Font.PLAIN, 34);
        for (String[] label : LABELS) {
            if (font.canDisplayUpTo(label[1]) != -1) {
                throw new IllegalStateException("SansSerif cannot display " + label[0]);
            }
        }

        BufferedImage image = new BufferedImage(960, 454, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        graphics.setColor(new Color(0xf7f9f7));
        graphics.fillRect(0, 0, image.getWidth(), image.getHeight());
        graphics.setColor(new Color(0x183026));
        graphics.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        graphics.drawString("Mapsforge desktop way labels", 26, 38);
        graphics.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        graphics.drawString("Java2D reference", 26, 68);
        graphics.drawString("Straight path", 337, 68);
        graphics.drawString("Bent path", 648, 68);

        for (int row = 0; row < LABELS.length; row++) {
            int y = 91 + row * 88;
            String[] label = LABELS[row];
            graphics.setColor(new Color(0xe0e6e1));
            graphics.drawLine(26, y - 10, 932, y - 10);
            graphics.setColor(new Color(0x526159));
            graphics.drawString(label[0], 26, y + 10);
            graphics.setColor(new Color(0x183026));
            TextLayout layout = new TextLayout(label[1], font, graphics.getFontRenderContext());
            layout.draw(graphics, 26, y + 54);

            Line2D line = new Line2D.Double(337, y + 50, 622, y + 50);
            drawWayLabel(graphics, label[1], font, line);

            Path2D bend = new Path2D.Double();
            bend.moveTo(648, y + 54);
            bend.lineTo(685, y + 54);
            bend.lineTo(805, y + 39);
            bend.lineTo(932, y + 47);
            drawWayLabel(graphics, label[1], font, bend);
        }
        graphics.dispose();
        ImageIO.write(image, "png", new File(args[0]));
    }
}
