package crm.ru.api.models.request.leads;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PhoneNumberData {

    private String phoneNumber;
    private Boolean primary;
    private String type;
    private Boolean optOut;
    private Boolean invalid;
}