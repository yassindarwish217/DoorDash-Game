package game.gui.factory;

import game.engine.monsters.MonsterClass;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.transform.Scale;

/** Original vector miniatures on a 32-unit grid, scaled by JavaFX at display resolution. */
public enum Symbol {
    SCARER, LAUGHER, SPENT, CARD, BELT, SPILL, FLAG, FINISH, SHIELD, FROST, SCRAMBLE,
    RUSH, FOCUS, STEAL, ENERGY;

    public static Symbol ability(MonsterClass type) {
        return switch (type) {
            case DASHER -> RUSH;
            case DYNAMO -> FROST;
            case MULTITASKER -> FOCUS;
            case SCHEMER -> STEAL;
        };
    }

    private static SVGPath path(String color, String data) {
        SVGPath shape = new SVGPath();
        shape.setContent(data);
        shape.setFill(Color.web(color));
        return shape;
    }

    private static Circle dot(double x, double y, double radius, String color) {
        return new Circle(x, y, radius, Color.web(color));
    }

    private static Node scaled(Group art, double size) {
        art.getChildren().add(0, new Rectangle(32, 32, Color.TRANSPARENT));
        art.getTransforms().add(new Scale(size / 32, size / 32));
        return new Group(art);
    }

    public Node draw(double size) {
        Group art = new Group();
        var shapes = art.getChildren();
        switch (this) {
            case SCARER, LAUGHER, SPENT, FINISH -> {
                String frame = switch (this) {
                    case SCARER -> "#dfafff";
                    case LAUGHER -> "#ffcb58";
                    case SPENT -> "#9bacc5";
                    default -> "#7ffffa";
                };
                shapes.addAll(path(frame, "M3 30V14 A13 13 0 0 1 29 14V30Z"),
                        path("#171635", "M7 28V14 A9 9 0 0 1 25 14V28Z"),
                        path(frame, "M1 28H31V31H1Z"), dot(22, 21, 1.8, "#fff4b8"));
                switch (this) {
                    case SCARER -> shapes.add(path(frame, "M8 10L15 13L13 18Z M24 10L17 13L19 18Z"));
                    case LAUGHER -> shapes.add(path(frame, "M9 12Q16 16 23 12Q16 25 9 12"));
                    case SPENT -> shapes.add(path(frame, "M9 11L12 8L16 12L20 8L23 11L19 15L23 19L20 22L16 18L12 22L9 19L13 15Z"));
                    default -> shapes.add(path(frame, "M16 5L19 13L24 16L19 18L16 26L13 18L8 16L13 13Z"));
                }
            }
            case CARD -> shapes.addAll(path("#e17a30", "M2 7L21 3L26 27L7 31Z"),
                    path("#ffe897", "M10 1L30 5L25 30L5 26Z"),
                    path("#843b65", "M18 6L24 16L15 24L10 14Z"), dot(17, 15, 3, "#fff7c2"));
            case BELT -> shapes.addAll(path("#64f5df", "M2 4H9L17 13L9 22H2L10 13Z M15 4H22L30 13L22 22H15L23 13Z"),
                    path("#b6fffa", "M3 25H29V29H3Z"));
            case SPILL -> shapes.addAll(path("#ff807c", "M16 1L32 29H0Z"),
                    path("#541631", "M13 10H19L18 20H14Z"), dot(16, 24, 2, "#541631"));
            case FLAG -> shapes.add(path("#72facc", "M5 2H9V4Q15 1 20 4T30 4V20Q25 22 19 19T9 19V30H5Z"));
            case SHIELD -> shapes.addAll(path("#61dafa", "M16 1L29 6Q30 25 16 31Q2 25 3 6Z"),
                    path("#23548d", "M16 6L24 9Q24 22 16 26Z"));
            case FROST -> {
                for (int i = 0; i < 6; i++) {
                    SVGPath branch = path("#88eeff", "M14 17V10L9 6L11 3L14 6V0H18V6L21 3L23 6L18 10V17Z");
                    branch.getTransforms().add(new javafx.scene.transform.Rotate(i * 60, 16, 16));
                    shapes.add(branch);
                }
            }
            case SCRAMBLE -> shapes.add(path("#f4a1ff", "M2 8H21V3L31 10L21 17V12H2Z M30 24H11V29L1 22L11 15V20H30Z"));
            case RUSH -> shapes.add(path("#ffd463", "M1 7H9L17 16L9 25H1L9 16Z M14 3H21L32 16L21 29H14L25 16Z"));
            case FOCUS -> shapes.addAll(dot(16,16,15,"#89ffcd"), dot(16,16,11,"#173148"),
                    dot(16,16,7,"#89ffcd"), dot(16,16,3,"#173148"));
            case STEAL -> shapes.addAll(dot(11,12,10,"#be77fb"), dot(21,20,11,"#ffbf4c"),
                    dot(21,20,7,"#fc8534"), path("#ffeb9a","M21 14L25 20L21 26L17 20Z"));
            case ENERGY -> shapes.add(path("#66fafb", "M16 1H28L19 13H27L6 32L13 18H5Z"));
        }
        return scaled(art, size);
    }

    public static Node die(int value, double size) {
        Rectangle face = new Rectangle(1, 1, 30, 30);
        face.setFill(Color.web("#ffecb3"));
        face.setArcWidth(10);
        face.setArcHeight(10);
        Group art = new Group(face);
        for (int i = 0; i < value; i++) {
            int x = i % 2 == 0 ? 8 : 24;
            int y = switch (i / 2) {
                case 0 -> x;
                case 1 -> 32 - x;
                default -> 16;
            };
            if (i == value - 1 && value % 2 == 1) x = y = 16;
            art.getChildren().add(dot(x, y, 3.1, "#21183b"));
        }
        return scaled(art, size);
    }
}
