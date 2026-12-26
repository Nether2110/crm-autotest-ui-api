package crm.ru.api.models.request.leads;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeadRequest {

    private String status;
    private String salutationName;
    private String firstName;
    private String lastName;
    private String name;
    private String accountName;

    private List<EmailAddressData> emailAddressData;
    private String emailAddress;
    private Boolean emailAddressIsOptedOut;
    private Boolean emailAddressIsInvalid;

    private List<PhoneNumberData> phoneNumberData;
    private String phoneNumber;
    private Boolean phoneNumberIsOptedOut;
    private Boolean phoneNumberIsInvalid;

    private String title;
    private String website;

    private String addressPostalCode;
    private String addressStreet;
    private String addressState;
    private String addressCity;
    private String addressCountry;

    private String source;
    private BigDecimal opportunityAmount;
    private String opportunityAmountCurrency;

    private String campaignName;
    private String campaignId;

    private String industry;
    private String description;

    private String assignedUserName;
    private String assignedUserId;

    private List<String> teamsIds;
    private Map<String, String> teamsNames;
}