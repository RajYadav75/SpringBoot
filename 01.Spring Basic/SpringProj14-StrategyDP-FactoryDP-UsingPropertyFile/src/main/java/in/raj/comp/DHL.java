package in.raj.comp;

public final class DHL implements Courier{
    public DHL() {
        System.out.println("DHL.DHL()");
    }

    @Override
    public String deliver(int oid) {
        return " order id "+oid+" order  is set for deliver using DHL Courier Service";
    }
}
