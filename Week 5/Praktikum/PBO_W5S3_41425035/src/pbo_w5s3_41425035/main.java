
package pbo_w5s3_41425035;

class Hewan {
    String suara() {
        return "...";
    }

    String info(Hewan o) {
        return "p-p";
    }
}

class Kucing extends Hewan {

    @Override
    String suara() {
        return "meow";
    }

    String info(Kucing o) {
        return "c-c";
    }
}

public class main {
    public static void main(String[] args) {

        Hewan h = new Kucing();
        Kucing k = new Kucing();

        System.out.println(h.suara());
        System.out.println(h.info(k));
        System.out.println(k.info(k));
        System.out.println(k.info(h));
    }
}
