package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	Collectible[] inventoryArray;
	int curStored;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	public NaiveInventory() {
		inventoryArray = new Collectible[INITIAL_CAPACITY];
	}

	@Override
	public void collect(Collectible collectible) {
		if(curStored >= inventoryArray.length)
		{
			Collectible[] temp = new Collectible[inventoryArray.length * 2];
			for(int i =0; i < inventoryArray.length; i++)
			{
				temp[i] = inventoryArray[i];
			}
			inventoryArray = temp;
		}
		
		inventoryArray[curStored] = collectible;
			curStored++;
	}

	@Override
	public float getTotalWeight() {
		float total = 0;
		for (Collectible collectible : inventoryArray) {
			if(collectible != null)
				total += collectible.getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return curStored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return inventoryArray;
	}
}
