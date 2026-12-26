package crm.ru.api.models.request.leads;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmailAddressData {

    private String emailAddress;
    private Boolean primary;
    private Boolean optOut;
    private Boolean invalid;
    private String lower;
}
