package com.DTO;

import java.math.BigDecimal;

public class RevenueResponse {

    private BigDecimal total;
    private Long appointments;

    public RevenueResponse() {}

    public RevenueResponse(BigDecimal total, Long appointments) {
        this.total = total;
        this.appointments = appointments;
    }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public Long getAppointments() { return appointments; }
    public void setAppointments(Long appointments) { this.appointments = appointments; }
}
