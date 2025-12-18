
class SevenWonders {
    String info() {
        return "Seven Wonders";
    }
}

class TajMahal extends SevenWonders {
    String info() {
        return "Taj Mahal - Agra, India";
    }
}

class GreatWall extends SevenWonders {
    String info() {
        return "Great Wall - China";
    }
}

class Petra extends SevenWonders {
    String info() {
        return "Petra - Jordan";
    }
}

class Colosseum extends SevenWonders {
    String info() {
        return "Colosseum - Italy";
    }
}

class ChichenItza extends SevenWonders {
    String info() {
        return "Chichen Itza - Mexico";
    }
}

class MachuPicchu extends SevenWonders {
    String info() {
        return "Machu Picchu - Peru";
    }
}

class ChristRedeemer extends SevenWonders {
    String info() {
        return "Christ the Redeemer - Brazil";
    }
}

public class sevenws {
    public static void main(String[] args) {
        SevenWonders w;

        w = new TajMahal(); System.out.println(w.info());
        w = new GreatWall(); System.out.println(w.info());
        w = new Petra(); System.out.println(w.info());
        w = new Colosseum(); System.out.println(w.info());
        w = new ChichenItza(); System.out.println(w.info());
        w = new MachuPicchu(); System.out.println(w.info());
        w = new ChristRedeemer(); System.out.println(w.info());
    }
}
