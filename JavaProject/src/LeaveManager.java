void main() {
    User user1 = new User("윤예빈");
    Approver approver = new Approver();
    Information info = new Information();

    LeaveRequest request1 = new LeaveRequest(user1, 3, "개인 사유");
    info.printRequest(request1);

    // 승인 처리
    approver.approve(request1);
    System.out.println("--- 승인 처리 후 ---");
    info.printRequest(request1);
    info.printUser(user1);

}