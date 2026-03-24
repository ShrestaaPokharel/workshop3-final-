package workshop3;
class Address {
    private String street;
    private String city;
    private int zipCode;

    public void setStreet(String s) {
        street = s;
    }

    public String getStreet() {
        return street;
    }

    public void setCity(String c) {
        city = c;
    }

    public String getCity() {
        return city;
    }

    public void setZipCode(int z) {
        zipCode = z;
    }
    public int getZipCode() {
        return zipCode;
    }
}

public class qno11 {
	 public static void main(String[] args) {

	        Address addr = new Address();

	        addr.setStreet("Main Street");
	        addr.setCity("Kathmandu");
	        addr.setZipCode(44600);

	        System.out.println("City: " + addr.getCity());
	    }
}