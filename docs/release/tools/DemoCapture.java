package game.gui.controller;

import game.ai.Difficulty;
import game.engine.Content;
import game.engine.Game;
import game.engine.Role;
import game.engine.monsters.MonsterClass;
import game.gui.Main;
import game.gui.Settings;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.SnapshotParameters;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageOutputStream;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/**
 * Records the README gameplay GIF from the real application: Main's own stage and scenes, a Classic match
 * (seed 64, You as the Scarer Dasher against the Medium computer's Laugher MultiTasker), normal 1x animation.
 * The human seat presses R, then M when a move-or-brake choice appears, as a player would. Frames are
 * JavaFX snapshots of the scene at 1280x720, scaled down and written as a looping GIF with ImageIO.
 *
 * <pre>java ... -Ddoorwayderby.home=&lt;scratch&gt; game.gui.controller.DemoCapture out.gif [frames] [width] [interval ms]</pre>
 * See docs/release/README.md for the full command.
 */
public final class DemoCapture extends Application {
    private Stage stage;
    private final Main app = new Main();

    private void fx(Runnable action) throws Exception {
        var task = new FutureTask<>(action, null);
        Platform.runLater(task);
        task.get(30, TimeUnit.SECONDS);
    }

    private <T> T fxGet(java.util.concurrent.Callable<T> action) throws Exception {
        var task = new FutureTask<>(action);
        Platform.runLater(task);
        return task.get(30, TimeUnit.SECONDS);
    }

    private Parent root() { return stage.getScene().getRoot(); }

    private void key(KeyCode code) {
        Node target = stage.getScene().getFocusOwner();
        if (target == null || target.getScene() == null) target = root();
        target.fireEvent(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", code, false, false, false, false));
        root().fireEvent(new KeyEvent(KeyEvent.KEY_RELEASED, "", "", code, false, false, false, false));
    }

    private BufferedImage frame(int width) {
        Parent root = root();
        root.resize(1280, 720);
        root.applyCss();
        root.layout();
        var params = new SnapshotParameters();
        params.setViewport(new javafx.geometry.Rectangle2D(0, 0, 1280, 720));
        var image = root.snapshot(params, null);
        var full = new BufferedImage(1280, 720, BufferedImage.TYPE_INT_RGB);
        var reader = image.getPixelReader();
        for (int y = 0; y < 720; y++)
            for (int x = 0; x < 1280; x++) full.setRGB(x, y, reader.getArgb(x, y));
        int height = width * 720 / 1280;
        var small = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        var g = small.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.drawImage(full, 0, 0, width, height, null);
        g.dispose();
        return small;
    }

    private void run() throws Exception {
        List<String> args = getParameters().getRaw();
        File out = new File(args.get(0));
        int count = args.size() > 1 ? Integer.parseInt(args.get(1)) : 75;
        int width = args.size() > 2 ? Integer.parseInt(args.get(2)) : 640;
        int interval = args.size() > 3 ? Integer.parseInt(args.get(3)) : 200;   // milliseconds between frames
        Settings.CURRENT.muted = true;
        Settings.CURRENT.reduced = false;
        Settings.CURRENT.pace = Settings.Pace.NORMAL;
        Settings.CURRENT.tips = false;
        Settings.CURRENT.firstMatchDone = true;
        var options = new MatchOptions(Role.SCARER, MonsterClass.DASHER, MonsterClass.MULTITASKER, Difficulty.MEDIUM, false);
        Game[] game = new Game[1];
        GameController[] controller = new GameController[1];
        Content content = Content.load();
        fx(() -> {
            game[0] = new Game(content, options.setup(64));
            controller[0] = new GameController(stage, game[0], options, 7);
        });
        Thread.sleep(600);
        List<BufferedImage> frames = new ArrayList<>();
        long next = System.nanoTime();
        while (frames.size() < count) {
            frames.add(fxGet(() -> frame(width)));
            fx(() -> {
                Game g = game[0];
                if (g.getWinner() != null || controller[0].resolving()) return;
                if (g.getCurrent() != g.getPlayer()) return;          // the computer seat plays itself
                if (g.getChoice() != null) key(KeyCode.M);
                else key(KeyCode.R);
            });
            next += interval * 1_000_000L;
            long wait = next - System.nanoTime();
            if (wait > 0) Thread.sleep(wait / 1_000_000, (int) (wait % 1_000_000));
        }
        write(frames, out, interval / 10);
        for (int i : new int[]{0, frames.size() / 2, frames.size() - 1})
            ImageIO.write(frames.get(i), "png", new File(out.getParentFile(), "frame-" + i + ".png"));
        System.out.println("Wrote " + frames.size() + " frames to " + out + " (" + out.length() / 1024 + " KiB), turn "
                + fxGet(() -> game[0].getTurnNumber()));
        fx(() -> {
            stage.close();
            app.stop();
        });
    }

    /** Animated GIF with a fixed delay (hundredths of a second) that loops forever. */
    static void write(List<BufferedImage> frames, File file, int delay) throws Exception {
        file.delete();                               // the output stream does not truncate an existing file
        ImageWriter writer = ImageIO.getImageWritersByFormatName("gif").next();
        try (ImageOutputStream stream = ImageIO.createImageOutputStream(file)) {
            writer.setOutput(stream);
            writer.prepareWriteSequence(null);
            BufferedImage previous = null;
            for (BufferedImage whole : frames) {
                // Only the rectangle that changed since the previous frame is stored; the rest stays on screen.
                int[] box = previous == null ? new int[]{0, 0, whole.getWidth(), whole.getHeight()} : changed(previous, whole);
                previous = whole;
                BufferedImage frame = whole.getSubimage(box[0], box[1], box[2], box[3]);
                IIOMetadata metadata = writer.getDefaultImageMetadata(ImageTypeSpecifier.createFromRenderedImage(frame), null);
                String format = metadata.getNativeMetadataFormatName();
                IIOMetadataNode root = (IIOMetadataNode) metadata.getAsTree(format);
                IIOMetadataNode control = child(root, "GraphicControlExtension");
                control.setAttribute("disposalMethod", "none");
                control.setAttribute("userInputFlag", "FALSE");
                control.setAttribute("transparentColorFlag", "FALSE");
                control.setAttribute("delayTime", Integer.toString(delay));
                control.setAttribute("transparentColorIndex", "0");
                IIOMetadataNode descriptor = child(root, "ImageDescriptor");
                descriptor.setAttribute("imageLeftPosition", Integer.toString(box[0]));
                descriptor.setAttribute("imageTopPosition", Integer.toString(box[1]));
                IIOMetadataNode apps = child(root, "ApplicationExtensions");
                IIOMetadataNode loop = new IIOMetadataNode("ApplicationExtension");
                loop.setAttribute("applicationID", "NETSCAPE");
                loop.setAttribute("authenticationCode", "2.0");
                loop.setUserObject(new byte[]{1, 0, 0});
                apps.appendChild(loop);
                metadata.setFromTree(format, root);
                writer.writeToSequence(new IIOImage(frame, null, metadata), null);
            }
            writer.endWriteSequence();
        }
    }

    /** x, y, width and height of the pixels that differ; a 1x1 box when nothing changed. */
    static int[] changed(BufferedImage a, BufferedImage b) {
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE, maxX = -1, maxY = -1;
        for (int y = 0; y < a.getHeight(); y++)
            for (int x = 0; x < a.getWidth(); x++)
                if (a.getRGB(x, y) != b.getRGB(x, y)) {
                    minX = Math.min(minX, x);
                    minY = Math.min(minY, y);
                    maxX = Math.max(maxX, x);
                    maxY = Math.max(maxY, y);
                }
        return maxX < 0 ? new int[]{0, 0, 1, 1} : new int[]{minX, minY, maxX - minX + 1, maxY - minY + 1};
    }

    private static IIOMetadataNode child(IIOMetadataNode root, String name) {
        for (int i = 0; i < root.getLength(); i++)
            if (root.item(i).getNodeName().equalsIgnoreCase(name)) return (IIOMetadataNode) root.item(i);
        IIOMetadataNode node = new IIOMetadataNode(name);
        root.appendChild(node);
        return node;
    }

    @Override public void start(Stage stage) {
        this.stage = stage;
        Platform.setImplicitExit(false);
        app.start(stage);
        Thread worker = new Thread(() -> {
            try {
                run();
                Platform.exit();
            } catch (Throwable failure) {
                failure.printStackTrace();
                System.exit(1);
            }
        });
        worker.setDaemon(true);
        worker.start();
    }
}
