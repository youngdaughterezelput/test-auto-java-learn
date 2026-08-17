package pages;

public record CheckoutDetails(
    String firstName,
    String lastName,
    String address,
    String city,
    String state,
    String postcode,
    String phone,
    String email
) {
}
