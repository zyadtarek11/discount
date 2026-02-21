import java.util.ArrayList;

public class Discount
{
    ArrayList<Double> discounts = new ArrayList<Double>();
    double discount = 10.0;
    double amount = 0;
    boolean discountState = true; 
    double minRequired = 100;
    double shippingCost = 20; //default value
    
	public double calculateTotal(String[] args) {
	    for(int i =0; i < discounts.size();i++){
		if (amount < 0){
		    return 0;
		}
		else if (amount > minRequired && discountState ){
		    amount = amount * (discount / 100);
		}
		else{
		return amount + shippingCost;
		}
	    }
	    return amount + shippingCost;
	}
}