package orders;

public class Order {

    int orderId;
    String customerName;

    public Order(int orderId,String customerName)
    {
        this.orderId=orderId;
        this.customerName=customerName;
    }
    public int getOrderId() {
    	return orderId;
    }
    public String getCustomerName() {
    	return customerName;
    }

    @Override
    public String toString()
    {
        return
            "Order ID: "+
            orderId+
            " Customer: "+
            customerName;
    }
}