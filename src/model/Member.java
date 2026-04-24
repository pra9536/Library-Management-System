package model;

public class Member {

    private int memberId;
    private String name;
    private String email;
    private String phone;
    private String membershipDate;

    // Constructor
    public Member(int memberId, String name, String email,
                  String phone, String membershipDate) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipDate = membershipDate;
    }

    public Member(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters
    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getMembershipDate() { return membershipDate; }
    public void setMembershipDate(String membershipDate) {
        this.membershipDate = membershipDate;
    }

    @Override
    public String toString() {
        return "Member{ID=" + memberId + ", Name='" + name +
               "', Email='" + email + "', Phone='" + phone + "'}";
    }
}
