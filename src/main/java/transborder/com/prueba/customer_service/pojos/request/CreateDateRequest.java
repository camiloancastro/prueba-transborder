package transborder.com.prueba.customer_service.pojos.request;

import java.time.LocalDateTime;

public class CreateDateRequest {

    private LocalDateTime createDate;

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }
}
