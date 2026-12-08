public class User {
    private String EMname; // 직원명
    private int PTO_Days; // 잔여 휴가 일 수
    private int workDays; // 이번달 근태 일 수

    public User() {
        EMname = "";
        PTO_Days = 10;
        workDays = 0;
    }

    public User(String name) {
        EMname = name;
        PTO_Days = 10;
        workDays = 0;
    }

    public String getEMname(){
        return EMname;
    }

    public int getPTO_Days(){
        return PTO_Days;
    }

    public int getWorkDays(){
        return workDays;
    }

    public boolean hasEnoughPTO(int days){
        return PTO_Days >= days;
    }

    public void usePTO(int days){
        PTO_Days = PTO_Days - days;
    }

    public void test(){
        System.out.println(PTO_Days);
    }
}
