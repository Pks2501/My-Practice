package MalaysianHackerRank;

public class ShippedOrder extends Order{
	
	@Override
	public void  trackOrder() {
		super.trackOrder();
		System.out.println("Order shipped....");
	}
	

}
