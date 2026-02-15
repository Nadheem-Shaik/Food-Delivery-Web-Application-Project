package com.tap.model;  
import java.util.HashMap;  
public class Cart {  
	HashMap<Integer,CartItem> items = new HashMap<Integer,CartItem>();  
	public HashMap<Integer,CartItem> getAllItems() {  
		return items;  
	}  
	public void addItems(CartItem item) {  
		int itemId = item.getItemId();  
		if(items.containsKey(itemId)) {  
			CartItem existing = items.get(itemId);  
			existing.setQuantity(existing.getQuantity()+1);  
			existing.setSubTotal(existing.getQuantity()*existing.getPrice());  
		}else {  
			items.put(itemId,item);  
		}  
	}  
	public void remove(int itemId) {  
		items.remove(itemId);  
	}  
	public double totalAmount() {  
		double total=0;  
		for(CartItem item:items.values()) {  
			total+=item.getSubTotal();  
		}  
		return total;  
	}  
	public void incQuantity(int itemId) {  
		CartItem item = items.get(itemId);  
		if(item!=null) {  
			item.setQuantity(item.getQuantity()+1);  
			item.setSubTotal(item.getQuantity()*item.getPrice());  
		}  
	}  
	public void decQuantity(int itemId) {  
		CartItem item = items.get(itemId);  
		if(item!=null) {  
			int qty = item.getQuantity()-1;  
			if(qty<=0) {  
				items.remove(itemId);  
			}else {  
				item.setQuantity(qty);  
				item.setSubTotal(qty*item.getPrice());  
			}  
		}  
	}  
}