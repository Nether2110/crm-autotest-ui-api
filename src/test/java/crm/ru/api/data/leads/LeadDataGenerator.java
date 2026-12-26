package crm.ru.api.data.leads;


import crm.ru.api.models.request.leads.EmailAddressData;
import crm.ru.api.models.request.leads.LeadRequest;
import crm.ru.api.models.request.leads.PhoneNumberData;
import crm.ru.data.BaseTestData;

import java.util.List;

import static crm.ru.api.data.BaseTestData.*;

public class LeadDataGenerator extends BaseTestData {

    public static LeadRequest generateLead() {

        String firstName = getRandomFirstName();
        String lastName = getRandomLastName();
        String email = getRandomEmail();
        String secondEmail = getRandomEmail();
        String phone = getRandomPhoneNumber();
        String secondPhone = getRandomPhoneNumber();

        return LeadRequest.builder()
                .status("Assigned")
                .salutationName("Mr.")
                .firstName(firstName)
                .lastName(lastName)
                .name(firstName + " " + lastName)
                .accountName(getRandomCompanyName())

                .emailAddress(email)
                .emailAddressIsOptedOut(false)
                .emailAddressIsInvalid(false)
                .emailAddressData(List.of(
                        EmailAddressData.builder()
                                .emailAddress(email)
                                .primary(true)
                                .optOut(false)
                                .invalid(false)
                                .lower(email.toLowerCase())
                                .build(),
                        EmailAddressData.builder()
                                .emailAddress(secondEmail)
                                .primary(false)
                                .optOut(false)
                                .invalid(false)
                                .lower(secondEmail.toLowerCase())
                                .build()
                ))

                .phoneNumber(phone)
                .phoneNumberIsOptedOut(false)
                .phoneNumberIsInvalid(false)
                .phoneNumberData(List.of(
                        PhoneNumberData.builder()
                                .phoneNumber(phone)
                                .primary(true)
                                .type("Mobile")
                                .optOut(false)
                                .invalid(false)
                                .build(),
                        PhoneNumberData.builder()
                                .phoneNumber(secondPhone)
                                .primary(false)
                                .type("Mobile")
                                .optOut(false)
                                .invalid(false)
                                .build()
                ))

                .title(getRandomTitle())
                .website(getRandomWebsite())

                .addressPostalCode("12345")
                .addressStreet("Test Street 1")
                .addressState("California")
                .addressCity("Los Angeles")
                .addressCountry("USA")

                .source("Call")
                .opportunityAmount(getRandomOpportunityAmount())
                .opportunityAmountCurrency("USD")

                .campaignName(null)
                .campaignId(null)

                .industry("Banking")
                .description(getRandomDescription())

                .assignedUserName(null)
                .assignedUserId(null)

                .teamsIds(List.of())
                .teamsNames(java.util.Map.of())

                .build();
    }
}
