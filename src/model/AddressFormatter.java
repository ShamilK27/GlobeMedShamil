package model;

public class AddressFormatter {

    public static String formatAddress(String address) {
        if (address == null || address.isEmpty()) {
            return "";
        }
        return address.replace(",", ",\n");
    }
}
