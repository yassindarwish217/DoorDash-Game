import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Draws the "Doorway Derby" title lettering (assets/factory/wordmark.png) from scratch with Java2D:
 * icy cyan "Doorway", golden "Derby", a midnight-navy contour, a violet extrusion, rivets, speed
 * streaks and a lit factory door in the counter of the second o.
 *
 * <pre>java packaging/tools/MakeWordmark.java assets/factory/wordmark.png</pre>
 *
 * Uses the first installed font from a short list of heavy rounded faces (macOS ships Arial Rounded
 * MT Bold). Uses only java.desktop, so it runs as a single-file source program on JDK 17+.
 */
public final class MakeWordmark {
    private static final Color NAVY = new Color(0x12123a);
    private static final Color VIOLET = new Color(0x5b22a8);
    private static final Color VIOLET_DARK = new Color(0x3a1478);

    public static void main(String[] args) throws IOException {
        File out = new File(args.length > 0 ? args[0] : "assets/factory/wordmark.png");
        ImageIO.write(draw(), "png", out);
        System.out.println("Wrote " + out);
    }

    static Font face() {
        String[] wanted = {"Arial Rounded MT Bold", "Arial Rounded MT", "Arial Black", "Verdana", Font.SANS_SERIF};
        java.util.Set<String> installed = java.util.Set.of(
                GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames());
        for (String name : wanted)
            if (installed.contains(name)) return new Font(name, Font.BOLD, 400);
        return new Font(Font.SANS_SERIF, Font.BOLD, 400);
    }

    static BufferedImage draw() {
        FontRenderContext frc = new FontRenderContext(null, true, true);
        Font font = face();
        GlyphVector first = font.createGlyphVector(frc, "Doorway");
        GlyphVector second = font.createGlyphVector(frc, "Derby");
        double gap = 110;
        double firstWidth = first.getVisualBounds().getWidth();
        AffineTransform slant = AffineTransform.getShearInstance(-0.13, 0);

        Shape a = slant.createTransformedShape(first.getOutline(0, 0));
        Shape b = slant.createTransformedShape(second.getOutline((float) (firstWidth + gap), 0));
        Shape door = slant.createTransformedShape(first.getGlyphOutline(2));
        Rectangle2D all = new Area(a).getBounds2D().createUnion(new Area(b).getBounds2D());

        double pad = 110, depth = 34, contour = 46;
        int width = (int) Math.ceil(all.getWidth() + 2 * pad);
        int height = (int) Math.ceil(all.getHeight() + 2 * pad + depth);
        AffineTransform place = AffineTransform.getTranslateInstance(pad - all.getX(), pad - all.getY());
        a = place.createTransformedShape(a);
        b = place.createTransformedShape(b);
        door = place.createTransformedShape(door);

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        Area letters = new Area(a);
        letters.add(new Area(b));

        // Speed streaks behind the lettering, cyan on the left and warm on the right.
        Rectangle2D ab = a.getBounds2D(), bb = b.getBounds2D();
        streak(g, ab.getX() - 120, ab.getCenterY() - 10, 190, 22, new Color(0x2fc8ff));
        streak(g, ab.getX() - 90, ab.getCenterY() + 60, 150, 16, new Color(0x2fc8ff));
        streak(g, ab.getX() + ab.getWidth() * 0.30, ab.getY() - 40, 260, 18, new Color(0x5fd6ff));
        streak(g, bb.getMaxX() - 40, bb.getCenterY() - 30, 200, 22, new Color(0xffa020));
        streak(g, bb.getMaxX() - 60, bb.getCenterY() + 40, 160, 16, new Color(0xffa020));
        streak(g, bb.getX() + bb.getWidth() * 0.35, bb.getMaxY() + 70, 260, 18, new Color(0xff8a1c));

        // Extrusion: the contour shape stepped downwards in violet.
        Area outline = outline(letters, contour);
        for (int step = (int) depth; step > 0; step -= 2) {
            Shape layer = AffineTransform.getTranslateInstance(step * 0.25, step).createTransformedShape(outline);
            g.setColor(step > depth * 0.6 ? VIOLET_DARK : VIOLET);
            g.fill(layer);
        }
        g.setColor(NAVY);
        g.fill(outline);

        // Letter faces with a vertical gradient and a glossy upper band.
        fillFace(g, a, new Color(0x9ff3ff), new Color(0x1cc4f0), new Color(0x0a86c8));
        fillFace(g, b, new Color(0xffef7a), new Color(0xffc21a), new Color(0xf08a0c));

        // The door in the second o of Doorway.
        drawDoor(g, door.getBounds2D());

        // Rivets near the corners of each word.
        rivets(g, ab);
        rivets(g, bb);
        g.dispose();
        return image;
    }

    static Area outline(Area shape, double width) {
        Area grown = new Area(new BasicStroke((float) width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)
                .createStrokedShape(shape));
        grown.add(shape);
        return grown;
    }

    static void fillFace(Graphics2D g, Shape face, Color top, Color middle, Color bottom) {
        Rectangle2D r = face.getBounds2D();
        g.setPaint(new LinearGradientPaint((float) r.getX(), (float) r.getY(), (float) r.getX(), (float) r.getMaxY(),
                new float[]{0f, .5f, 1f}, new Color[]{top, middle, bottom}));
        g.fill(face);
        // Gloss: the upper part of each face, lightened.
        Area gloss = new Area(face);
        gloss.intersect(new Area(new Rectangle2D.Double(r.getX() - 50, r.getY(), r.getWidth() + 100, r.getHeight() * 0.38)));
        g.setPaint(new GradientPaint(0, (float) r.getY(), new Color(255, 255, 255, 120),
                0, (float) (r.getY() + r.getHeight() * 0.38), new Color(255, 255, 255, 10)));
        g.fill(gloss);
        g.setColor(new Color(255, 255, 255, 90));
        g.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(AffineTransform.getTranslateInstance(-3, -3).createTransformedShape(face));
    }

    static void drawDoor(Graphics2D g, Rectangle2D o) {
        double w = o.getWidth() * 0.36, h = o.getHeight() * 0.52;
        double x = o.getCenterX() - w / 2, y = o.getCenterY() - h / 2 + o.getHeight() * 0.04;
        Path2D arch = new Path2D.Double();
        arch.moveTo(x, y + h);
        arch.lineTo(x, y + w / 2);
        arch.quadTo(x, y, x + w / 2, y);
        arch.quadTo(x + w, y, x + w, y + w / 2);
        arch.lineTo(x + w, y + h);
        arch.closePath();
        Area frame = outline(new Area(arch), 18);
        g.setColor(new Color(0x6d6f80));
        g.fill(frame);
        g.setPaint(new GradientPaint(0, (float) y, new Color(0x8a5a2b), 0, (float) (y + h), new Color(0x5a3618)));
        g.fill(arch);
        // Planks.
        g.setColor(new Color(0x3e2410));
        g.setStroke(new BasicStroke(3f));
        for (int i = 1; i < 4; i++) {
            double px = x + w * i / 4;
            g.draw(new java.awt.geom.Line2D.Double(px, y + h * 0.45, px, y + h));
        }
        // Lit window.
        double ww = w * 0.62, wh = h * 0.36, wx = x + (w - ww) / 2, wy = y + h * 0.08;
        RoundRectangle2D window = new RoundRectangle2D.Double(wx, wy, ww, wh, ww * 0.9, ww * 0.9);
        g.setPaint(new RadialGradientPaint(new Point.Double(wx + ww / 2, wy + wh / 2), (float) ww,
                new float[]{0f, 1f}, new Color[]{new Color(0xfff6b0), new Color(0xffb020)}));
        g.fill(window);
        g.setColor(new Color(0x5a3618));
        g.setStroke(new BasicStroke(5f));
        g.draw(new java.awt.geom.Line2D.Double(wx + ww / 2, wy, wx + ww / 2, wy + wh));
        g.draw(new java.awt.geom.Line2D.Double(wx, wy + wh * 0.55, wx + ww, wy + wh * 0.55));
        // Knob.
        double k = w * 0.16;
        g.setPaint(new RadialGradientPaint(new Point.Double(x + w * 0.78, y + h * 0.66), (float) k,
                new float[]{0f, 1f}, new Color[]{new Color(0xfff0a0), new Color(0xd08a10)}));
        g.fill(new Ellipse2D.Double(x + w * 0.78 - k / 2, y + h * 0.66 - k / 2, k, k));
    }

    static void rivets(Graphics2D g, Rectangle2D r) {
        double s = 22;
        double[][] spots = {{r.getX() + 70, r.getY() + 70}, {r.getX() + 40, r.getMaxY() - 60},
                {r.getMaxX() - 60, r.getY() + 80}, {r.getMaxX() - 90, r.getMaxY() - 60}};
        for (double[] p : spots) {
            g.setPaint(new RadialGradientPaint(new Point.Double(p[0] - 4, p[1] - 4), (float) s,
                    new float[]{0f, 1f}, new Color[]{new Color(0xf2f4f8), new Color(0x6b7080)}));
            g.fill(new Ellipse2D.Double(p[0] - s / 2, p[1] - s / 2, s, s));
        }
    }

    static void streak(Graphics2D g, double x, double y, double length, double thickness, Color color) {
        Path2D shape = new Path2D.Double();
        shape.moveTo(x, y);
        shape.quadTo(x + length * 0.5, y - thickness, x + length, y - thickness * 0.2);
        shape.quadTo(x + length * 0.5, y + thickness * 0.5, x, y);
        g.setColor(color);
        g.fill(shape);
    }
}
