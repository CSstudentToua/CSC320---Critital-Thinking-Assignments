public class Home {
    // Global
    // private variables
    private int square_feet;
    private String address;
    private String city;
    private String state;
    private int zip_code;
    private String Model_name;
    private String sale_status;

    public static void main(String[] args) {
        // Test methods
        // Home mansion = new Home(1000, "400 street lane", "Pegasus", "WI", 54660,
        // "Large", "available");

        // Home mansion2 = new Home(1003, "405 street lane", "Pegasuss", "MN", 54650,
        // "Medium", "sold");

        // System.out.println("Test RemoveHome with unmatching information");
        // System.out.println(mansion.removeHome("Large", "401 Street Lane", 54660));
        // System.out.println("---------");

        // System.out.println("Test RemoveHome with matching information");
        // System.out.println(mansion.removeHome("Large", "400 street lane", 54660));
        // System.out.println("--------------");

        // //addHome
        // System.out.println("Test AddHome");
        // System.out.println(mansion.addHome(2000, "401 Broadway Ave N", "Pegasus",
        // "WI", 54660, "Large", "available"));
        // System.out.println("--------------");

        // //updateHome
        // System.out.println("Test UpdateHome");
        // System.out.println(mansion.updateHome(2000, "406 Broadwave Ave N Unit 102",
        // "Pegasus", "WI", 54660, "Large", "sold"));
        // System.out.println("--------------");

        // Test listHome
        // System.out.println("Test ListHome");
        // for (String houseInfo : mansion.listInventory()) {
        //     System.out.println(houseInfo);
        // }
        // System.out.println("--------------");

    }

    // Parameterized constructor
    public Home(int square_feet, String address, String city, String state, int zip_code, String Model_name,
            String sale_status) {

        try {
            this.square_feet = square_feet;
            this.address = address;
            this.city = city;
            this.state = state;
            this.zip_code = zip_code;
            this.Model_name = Model_name;
            this.sale_status = sale_status;

        } catch (Exception e) {
            System.out.println("Failed to initialize home.");
        }
    }

    // addHome, RemoveHome, UpdateHome Methods
    // Add home information, requires all home information
    public String addHome(int square_feet, String address, String city, String state, int zip_code, String Model_name,
            String sale_status) {

        try {
            if (square_feet > 0 && !address.isEmpty() && !city.isEmpty()
                    && !state.isEmpty() && zip_code > 0 && !Model_name.isEmpty()
                    && (sale_status.equalsIgnoreCase("sold")
                            || sale_status.equalsIgnoreCase("available")
                            || sale_status.equalsIgnoreCase("under contract"))) {

                this.square_feet = square_feet;
                this.address = address;
                this.city = city;
                this.state = state;
                this.zip_code = zip_code;
                this.Model_name = Model_name;
                this.sale_status = sale_status;

                return "Home added.";
            } else {
                return "Invalid home information.";
            }

        } catch (Exception e) {
            return "Failed to add home.";
        }
    }

    // Remove home information, requires model name, address and zip code
    public String removeHome(String Model_name, String address, int zip_code) {

        try {
            if (this.Model_name.equals(Model_name) && this.address.equals(address)
                    && this.zip_code == zip_code && !this.address.isEmpty()) {

                this.square_feet = 0;
                this.address = "";
                this.city = "";
                this.state = "";
                this.zip_code = 0;
                this.Model_name = "";
                this.sale_status = "";

                return "Home removed.";
            } else {
                return "Home information does not match.";
            }

        } catch (Exception e) {
            return "Failed to remove home.";
        }
    }

    // Update home information, requires all home information
    public String updateHome(int square_feet, String address, String city, String state, int zip_code,
            String Model_name, String sale_status) {

        try {
            if (!this.address.isEmpty()) {

                if (square_feet > 0 && !address.isEmpty() && !city.isEmpty()
                        && !state.isEmpty() && zip_code > 0 && !Model_name.isEmpty()
                        && (sale_status.equalsIgnoreCase("sold")
                                || sale_status.equalsIgnoreCase("available")
                                || sale_status.equalsIgnoreCase("under contract"))) {

                    this.square_feet = square_feet;
                    this.address = address;
                    this.city = city;
                    this.state = state;
                    this.zip_code = zip_code;
                    this.Model_name = Model_name;
                    this.sale_status = sale_status;

                    return "Home updated.";
                } else {
                    return "Invalid home information.";
                }

            } else {
                return "Home does not exist.";
            }

        } catch (Exception e) {
            return "Failed to update home.";
        }
    }

    // List home inventory
    public String[] listInventory() {

        try {
            if (!this.address.isEmpty()) {

                String[] homeInfo = {
                        "Square Feet: " + square_feet,
                        "Address: " + address,
                        "City: " + city,
                        "State: " + state,
                        "Zip Code: " + zip_code,
                        "Model Name: " + Model_name,
                        "Sale Status: " + sale_status
                };

                return homeInfo;
            } else {
                return new String[] { "Home does not exist." };
            }

        } catch (Exception e) {
            return new String[] { "Failed to list home." };
        }
    }

}