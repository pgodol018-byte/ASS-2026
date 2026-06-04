package ASS;

public class Customer {
	private String name;
    private String type;
    private String afm;
    private String doy;
    private String status;

    public Customer(String name, String type, String afm, String doy, String status) {
        this.name = name;
        this.type = type;
        this.afm = afm;
        this.doy = doy;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getAfm() {
        return afm;
    }

    public String getDoy() {
        return doy;
    }

    public String getStatus() {
        return status;
    }

    public void printData() {
        System.out.println("Customer name: " + name);
        System.out.println("Customer type: " + type);
        System.out.println("AFM: " + afm);
        System.out.println("DOY: " + doy);
        System.out.println("Status: " + status);
        System.out.println();
    }
}
