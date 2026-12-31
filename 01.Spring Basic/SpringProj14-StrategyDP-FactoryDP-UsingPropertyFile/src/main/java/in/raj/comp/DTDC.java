package in.raj.comp;

public final class DTDC implements Courier{
    @Override
    public String deliver(int oid) {
        return " order id "+oid+" order  is set for deliver using DTDC Courier Service";
    }

    public DTDC() {
        System.out.println("DTDC.DTDC()");

    }
}
