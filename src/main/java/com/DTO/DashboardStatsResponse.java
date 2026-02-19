package com.DTO;


public class DashboardStatsResponse {

    private Long totalPatients;
    private Long totalDoctors;
    private Long todayAppointments;
    private Long monthlyRevenue;

    public DashboardStatsResponse() {}

    public DashboardStatsResponse(Long totalPatients, Long totalDoctors,
                                  Long todayAppointments, Long monthlyRevenue) {
        this.totalPatients = totalPatients;
        this.totalDoctors = totalDoctors;
        this.todayAppointments = todayAppointments;
        this.monthlyRevenue = monthlyRevenue;
    }

    public Long getTotalPatients() { return totalPatients; }
    public void setTotalPatients(Long totalPatients) { this.totalPatients = totalPatients; }

    public Long getTotalDoctors() { return totalDoctors; }
    public void setTotalDoctors(Long totalDoctors) { this.totalDoctors = totalDoctors; }

    public Long getTodayAppointments() { return todayAppointments; }
    public void setTodayAppointments(Long todayAppointments) { this.todayAppointments = todayAppointments; }

    public Long getMonthlyRevenue() { return monthlyRevenue; }
    public void setMonthlyRevenue(Long monthlyRevenue) { this.monthlyRevenue = monthlyRevenue; }
}
