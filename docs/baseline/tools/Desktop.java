import javafx.application.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.stage.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import javax.imageio.ImageIO;
import game.engine.Board;
import game.gui.Main;
import game.gui.view.StartView;

public class Desktop {
    static Stage stage;
    static File dir;
    static long start;
    static Scene scene(){return stage.getScene();}
    static Button button(String text){
        return scene().getRoot().lookupAll(".button").stream().filter(n->n instanceof Button b && b.getText()!=null &&
                b.getText().contains(text)).map(Button.class::cast).findFirst().orElse(null);
    }
    static boolean label(String s){
        return scene().getRoot().lookupAll(".label").stream().anyMatch(n->n instanceof Label l && s.equals(l.getText()));
    }
    static void shot(String name) throws Exception {
        var img=scene().snapshot(null);
        int w=(int)img.getWidth(),h=(int)img.getHeight();
        var bi=new BufferedImage(w,h,BufferedImage.TYPE_INT_ARGB);
        for(int y=0;y<h;y++) for(int x=0;x<w;x++) bi.setRGB(x,y,img.getPixelReader().getArgb(x,y));
        ImageIO.write(bi,"png",new File(dir,name+".png"));
        System.err.println(name+" "+w+"x"+h);
    }
    static <T> T fx(Callable<T> f) throws Exception {
        FutureTask<T> task=new FutureTask<>(f);
        Platform.runLater(task);
        return task.get(12,TimeUnit.SECONDS);
    }
    static void key(KeyCode k){scene().getAccelerators().get(new KeyCodeCombination(k)).run();}
    static boolean card,power;
    static void play(boolean cpu) throws Exception {
        String name=cpu?"computer":"local";
        for(int i=1;;i++){
            if(i>50) throw new AssertionError();
            int attempt=i;
            boolean ok=fx(()->{
                if(attempt>1) new StartView(stage);
                scene().getRoot().applyCss();
                if(!cpu) for(Node n:scene().getRoot().lookupAll(".radio-button"))
                    if(((RadioButton)n).getText().startsWith("Local")) ((RadioButton)n).fire();
                long t=System.nanoTime();
                button("START").fire();
                scene().getRoot().applyCss();
                scene().getRoot().layout();
                System.err.println(name+" setup_ns "+(System.nanoTime()-t));
                return label("Type: MultiTasker");
            });
            if(ok) break;
        }
        Thread.sleep(250);
        fx(()->{shot(name+"-fresh");return null;});
        for(int i=1;i<=800;){
            Thread.sleep(cpu?45:22);
            int action=i;
            int state=fx(()->{
                Button roll=button("Roll dice");
                if(roll==null) {
                    shot(name+"-over");
                    button(cpu?"Change side":"Play Again").fire();
                    scene().getRoot().applyCss();
                    shot(cpu?"returned":"rematch");
                    return -1;
                }
                if(roll.isDisabled()) return 0;
                if(!power && !button("Powerup").isDisabled()){
                    key(KeyCode.P);
                    key(KeyCode.P);
                    shot("power");
                    power=true;
                }
                long t=System.nanoTime();
                if(action%2==0) roll.fire(); else key(KeyCode.R);
                long elapsed=System.nanoTime()-t;
                System.err.println(name+" action "+action+" "+elapsed);
                if(button("Roll dice")!=null){
                    if(cpu && action==1) {key(KeyCode.R); shot("waiting");}
                    if(!card && Board.getLastDrawnCard()!=null){shot("card");card=true;}
                    if(action==25) shot(name+"-mid");
                    if(action==50) shot(name+"-late");
                }
                return 1;
            });
            if(state<0) return;
            i+=state;
        }
        throw new AssertionError("UI attempt cap");
    }
    public static void main(String[] args) {
        dir=new File(args[0]);
        start=System.nanoTime();
        Thread driver=new Thread(()->{
            try {
                while(true) {
                    Thread.sleep(10);
                    try {if(fx(()->{
                        for(Window w:Window.getWindows()) if(w instanceof Stage s && s.isShowing()){
                            stage=s;return true;
                        }
                        return false;
                    })) break;} catch(IllegalStateException pending){}
                }
                System.err.println("main_to_visible_ns "+(System.nanoTime()-start));
                var alerts=Executors.newSingleThreadScheduledExecutor();
                alerts.scheduleAtFixedRate(()->Platform.runLater(()->{
                    for(Window w:List.copyOf(Window.getWindows())) if(w instanceof Stage s && "Action Not Allowed".equals(s.getTitle())){
                        System.err.println("alert dismissed");s.close();
                    }
                }),0,40,TimeUnit.MILLISECONDS);
                fx(()->{shot("menu");((TitledPane)scene().lookup(".titled-pane")).setExpanded(true);return null;});
                Thread.sleep(500);
                fx(()->{shot("instructions");return null;});
                play(true);
                play(false);
                fx(()->{stage.setWidth(1280);stage.setHeight(720);return null;});
                Thread.sleep(400);
                fx(()->{shot("forced-720");return null;});
                alerts.shutdownNow();
                System.err.println("done");
                Platform.exit();
            }catch(Throwable e){e.printStackTrace();System.exit(1);}
        });
        driver.setDaemon(true);driver.start();
        Application.launch(Main.class);
    }
}
