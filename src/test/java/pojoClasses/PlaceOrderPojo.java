package pojoClasses;

import java.util.List;

public class PlaceOrderPojo {
	
	public List<OrderObjects> orders;
	
	public List<OrderObjects> getorder()
	{
		return orders;
	}
	
	public void setorder(List<OrderObjects> Orderobjects)
	{
		this.orders=Orderobjects;
	}

}
