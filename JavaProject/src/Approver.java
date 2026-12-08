public class Approver {
    private boolean permitStatus; //허가 여부

    public Approver(){
        permitStatus = false;
    }
    // 승인
    public void approve(LeaveRequest request){
        User user = request.getApplicant();

        if(user.hasEnoughPTO(request.getDays())){
            user.usePTO(request.getDays());
            request.setStatus("승인");
            permitStatus = true;
        } else {
            request.setStatus("반려");
            permitStatus = false;
        }
    }

    // 반려
    public void reject(LeaveRequest request){
        request.setStatus("반려");
        permitStatus = false;
    }

    public boolean getPermitStatus(){
        return permitStatus;
    }

}
