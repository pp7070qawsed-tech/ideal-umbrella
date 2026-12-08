public class Information {
    // 직원 정보
    public void printUser(User user){
        System.out.println("직원명: " + user.getEMname());
        System.out.println("잔여 휴가: " + user.getPTO_Days() + "일");
        System.out.println("이번달 근태: " + user.getWorkDays() + "일");
    }

    // 휴가 신청서
    public void printRequest(LeaveRequest request){
        System.out.println("신청자: " + request.getApplicant().getEMname());
        System.out.println("신청 일 수: " + request.getDays() + "일");
        System.out.println("사유: " + request.getReason());
        System.out.println("상태: " + request.getStatus());
    }

}
