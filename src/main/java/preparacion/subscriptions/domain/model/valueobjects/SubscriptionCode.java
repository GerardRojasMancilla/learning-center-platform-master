package preparacion.subscriptions.domain.model.valueobjects;


import java.util.regex.Pattern;

/*
*subscriptionCode (String, único,
formato: "TCS-XXXXX")
*
* */
public record SubscriptionCode(String code) {
    private static final Pattern CODE_PATTERN = Pattern.compile("TCS-\\d{5}");

    public SubscriptionCode {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Subscription code must not be null or blank");
        }
        if (!CODE_PATTERN.matcher(code).matches()) {
            throw new IllegalArgumentException("Subscription code must follow the format TCS-XXXXX");
        }
    }

    public String getCode(){
        return code;
    }

}
