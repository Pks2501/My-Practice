package MalaysianHackerRank;

public class DeliveredOrder extends ShippedOrder{
	
	@Override
	public void  trackOrder() {
		super.trackOrder();
		System.out.println("Order delivered....");
	}
	

}
