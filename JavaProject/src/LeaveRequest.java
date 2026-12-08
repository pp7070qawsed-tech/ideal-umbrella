public class LeaveRequest { //휴가 신청서
    private User applicant; // 신청자
    private int days;       // 신청 일 수
    private String reason;  // 사유
    private String status;  // 처리 상태 (대기 / 승인 / 반려)

    public LeaveRequest(User applicant, int days, String reason){
        this.applicant = applicant;
        this.days = days;
        this.reason = reason;
        status = "대기";
    }

    public User getApplicant(){
        return applicant;
    }

    public int getDays(){
        return days;
    }

    public String getReason(){
        return reason;
    }

    public String getStatus(){
        return status;
    }

    public void setStatus(String status){
        this.status = status;
    }
}