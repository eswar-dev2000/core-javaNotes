package setter_getters;

public class Student {
	private String sname;
	private int sid;
	private double fee;
	 
	public void setSname(String sname) {
		this.sname=sname;
	}
	public void setSid(int sid) {
		this.sid=sid;
	}
	public void setFee(double fee) {
		this.fee=fee;
	}
	public String getSname() {
		return this.sname;
	}
	public int getInt() {
		return this.sid;
	}
	public double getFee() {
		return this.fee;
	}
	@Override
	public String toString() {
		return "Student [sname=" + sname + ", sid=" + sid + ", fee=" + fee + "]";
	}
	

}
