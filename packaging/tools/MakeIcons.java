import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/**
 * Builds the application icons from the game's own crew atlas (assets/factory/crew.png).
 * The icon is the Dasher's face (top-left cell) on a rounded foundry-navy tile with an energy-cyan rim.
 *
 * <pre>java packaging/tools/MakeIcons.java assets/factory/crew.png packaging/icons</pre>
 *
 * Writes doorway-derby-1024.png (Linux, README), doorway-derby.ico (Windows, PNG-compressed entries),
 * doorway-derby.iconset/ (input for macOS iconutil) and assets/factory/icon.png for the window icon.
 * Uses only java.desktop, so it runs as a single-file source program on JDK 17+.
 */
public final class MakeIcons {
    public static void main(String[] args) throws IOException {
        BufferedImage atlas = ImageIO.read(new File(args[0]));
        File out = new File(args[1]);
        File iconset = new File(out, "doorway-derby.iconset");
        iconset.mkdirs();
        BufferedImage master = draw(atlas, 1024);
        ImageIO.write(master, "png", new File(out, "doorway-derby-1024.png"));
        for (int size : List.of(16, 32, 128, 256, 512)) {
            ImageIO.write(draw(atlas, size), "png", new File(iconset, "icon_" + size + "x" + size + ".png"));
            ImageIO.write(draw(atlas, size * 2), "png", new File(iconset, "icon_" + size + "x" + size + "@2x.png"));
        }
        writeIco(atlas, new File(out, "doorway-derby.ico"), List.of(16, 24, 32, 48, 64, 128, 256));
        File window = new File(args.length > 2 ? args[2] : "assets/factory/icon.png");
        ImageIO.write(draw(atlas, 256), "png", window);
    }

    /** One icon at the given pixel size, drawn from scratch so small sizes stay crisp. */
    static BufferedImage draw(BufferedImage atlas, int size) {
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        double inset = size * 0.08;                 // macOS-style margin around the tile
        double tile = size - 2 * inset;
        double arc = tile * 0.45;
        RoundRectangle2D shape = new RoundRectangle2D.Double(inset, inset, tile, tile, arc, arc);
        // Rim in the game's energy cyan, then the navy foundry gradient used on the menus.
        g.setColor(new Color(0x17dcfe));
        g.fill(shape);
        double rim = Math.max(1, tile * 0.035);
        RoundRectangle2D body = new RoundRectangle2D.Double(inset + rim, inset + rim, tile - 2 * rim, tile - 2 * rim, arc - rim, arc - rim);
        g.setPaint(new GradientPaint(0, (float) inset, new Color(0x3e4071), 0, (float) (inset + tile), new Color(0x10132d)));
        g.fill(body);
        // A warm door glow behind the face, echoing the logo's factory door.
        double glow = tile * 0.78;
        g.setPaint(new RadialGradientPaint(new Point.Double(size / 2.0, size * 0.52), (float) (glow / 2),
                new float[]{0f, 1f}, new Color[]{new Color(255, 207, 105, 150), new Color(255, 207, 105, 0)}));
        g.fill(new Ellipse2D.Double((size - glow) / 2, size * 0.52 - glow / 2, glow, glow));
        // Dasher face: atlas cell (0, 0). The atlas is a 4 × 2 grid of square cells.
        int cell = atlas.getHeight() / 2;
        double face = tile * 0.84;
        int x = (int) Math.round((size - face) / 2), y = (int) Math.round((size - face) / 2 + tile * 0.02);
        g.setClip(body);
        g.drawImage(atlas, x, y, x + (int) face, y + (int) face, 0, 0, cell, cell, null);
        g.dispose();
        return image;
    }

    /** ICO container with PNG-compressed images (supported since Windows Vista). */
    static void writeIco(BufferedImage atlas, File file, List<Integer> sizes) throws IOException {
        byte[][] pngs = new byte[sizes.size()][];
        for (int i = 0; i < sizes.size(); i++) {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            ImageIO.write(draw(atlas, sizes.get(i)), "png", bytes);
            pngs[i] = bytes.toByteArray();
        }
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(file))) {
            writeShort(out, 0);
            writeShort(out, 1);
            writeShort(out, sizes.size());
            int offset = 6 + 16 * sizes.size();
            for (int i = 0; i < sizes.size(); i++) {
                int s = sizes.get(i);
                out.writeByte(s >= 256 ? 0 : s);
                out.writeByte(s >= 256 ? 0 : s);
                out.writeByte(0);
                out.writeByte(0);
                writeShort(out, 1);
                writeShort(out, 32);
                writeInt(out, pngs[i].length);
                writeInt(out, offset);
                offset += pngs[i].length;
            }
            for (byte[] png : pngs) out.write(png);
        }
    }

    private static void writeShort(DataOutputStream out, int value) throws IOException {
        out.writeByte(value & 0xff);
        out.writeByte((value >> 8) & 0xff);
    }

    private static void writeInt(DataOutputStream out, int value) throws IOException {
        writeShort(out, value & 0xffff);
        writeShort(out, (value >>> 16) & 0xffff);
    }
}
