public class Seat{
	public enum SeatType{
		
		REGULAR,PREMIUM,VIP,RECLINER
	}
	
    private String seatId;
    private SeatType seatType;
	private double price;
	private boolean isAvailable;
	
	Seat(){}
	Seat(String seatId, SeatType seatType,double price, boolean isAvailable){
		setSeatId(seatId);
		this.seatType=seatType;
		setPrice(price);
		this.isAvailable=isAvailable;
	}
	//book seat
	public boolean bookSeat() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Seat " + seatId + " booked successfully!");
            return true;
        } else {
            System.out.println("Seat " + seatId + " is already booked.");
            return false;
        }
    }
	//cancel seat
	public boolean cancelSeat() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Booking for seat " + seatId + " has been canceled.");
            return true;
        } else {
            System.out.println("Seat " + seatId + " was not booked.");
            return false;
        }
    }
	
	public boolean isAvailable() {
        return isAvailable;
    }

	@Override
	public String toString(){
		return String.format(" %s %s %.2f %b",seatId,seatType,price,isAvailable);
	}
	public void setSeatId(String seatId){
		this.seatId=seatId;
	}
	public void setPrice(double price){
		this.price=price;}
	public String getSeatId(){
		return seatId;
	}
	public double getPrice(){
		return price;
	}
	public SeatType getSeatType() {
        return seatType;
    }
    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

	
	
}