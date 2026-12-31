package in.raj.comp;

public final class BlueDart implements Courier{
    public BlueDart() {
        System.out.println("BlueDart.BlueDart()");
    }

    @Override
    public String deliver(int oid) {
        return " order id "+oid+" order  is set for deliver using BlueDart Courier Service";
    }
}
