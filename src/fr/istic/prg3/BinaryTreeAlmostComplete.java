/**
 * 
 */
package fr.istic.prg3;

import java.util.Objects;



/**
 * @version 1.0
 *
 */
public class BinaryTreeAlmostComplete {
	
	protected int rootValue;
	protected BinaryTreeAlmostComplete left;
	protected BinaryTreeAlmostComplete right;
	protected BinaryTreeAlmostComplete up;
	protected int nbDescendants;
	
	
	public BinaryTreeAlmostComplete(int value) {
		this(value, null);
	}
	
	
	public BinaryTreeAlmostComplete(int[] values) {
		// DONE
		this.rootValue = values[0];
		this.left = null;
		this.right = null;
		this.up = null;
		this.nbDescendants = 0;

		for (int i = 1; i < values.length; i++) {
			this.addValue(values[i]);
		} 
	}
	
	
	public BinaryTreeAlmostComplete(int value, BinaryTreeAlmostComplete parent) {
		this.rootValue = value;
		this.left = null;
		this.right = null;
		this.up = parent;
		this.updateNumberOfDescendants();
	}
	
	
	
	
	
	
	public void addValue(int value) {
		if (Objects.isNull(this.left)) {
			this.left = new BinaryTreeAlmostComplete(value, this);
			this.updateNumberOfDescendants();
		}
		else {
			if (Objects.isNull(this.right)) {
				this.right = new BinaryTreeAlmostComplete(value, this);
				this.updateNumberOfDescendants();
			}
			else {
				// both left and right exist
				int nbDescLeft = this.left.nbDescendants;
				if (getLevels(nbDescLeft) == getLevels(nbDescLeft + 1)) {
					// the lowest level of left child is not full
					this.left.addValue(value);
				}
				else {
					// the lowest level of left child is full
					int nbDescRight = this.right.nbDescendants;
					if (nbDescLeft > nbDescRight) {
						// the lowest level of left child is full, AND the lowest level of right child is not full
						this.right.addValue(value);
					}
					else {
						// both left and right child are full and have the same level
						this.left.addValue(value);
					}
				}
			}
		}
	}
	
	
	
	protected static int getLevels(int n) {
		return (int)(Math.log(n + 1) / Math.log(2));
	}
	
	
	protected BinaryTreeAlmostComplete getRightmostLowestNode() {
		if(this.left == null && this.right == null){
			return this;
		}
		if(this.right == null){
			return this.left;
		}

		if(getLevels(this.left.nbDescendants) == getLevels(this.right.nbDescendants)){
			return this.right.getRightmostLowestNode();
		}
		return this.left.getRightmostLowestNode();
	}

	public boolean estComplet(int nbDesc){
		int somme = 0;
		for (int i=0; i<=getLevels(nbDesc); i++){
			somme += Math.pow(2, i);
		}
		return nbDesc+1 == somme;
	}
	
	
	
	
	public void siftDown() {
		int current = this.rootValue;
		if(Objects.nonNull(this.right)){
			if(this.left.rootValue > current){
				this.rootValue = this.left.rootValue;
				this.left.rootValue = current;
				this.left.siftDown();
			}else{
				this.rootValue = this.right.rootValue;
				this.right.rootValue = current;
				this.right.siftDown();
			}
		} else if(Objects.nonNull(this.left) && this.left.rootValue>current) {
			this.rootValue = this.left.rootValue;
			this.left.rootValue = current;
			this.left.siftDown();			
		}
	}
	
	
	public void siftUp() {
		int current = this.rootValue;
		if (this.up !=null && current > up.rootValue){
			int temp = up.rootValue;
			up.rootValue = current;
			this.rootValue = temp;
			up.siftUp();
		}
	}
	
	
	
	public String toString() {
		return this.toString("");
	}
	
	
	public String toString(String offset) {
		String res = "";
		res = offset + this.rootValue + " (" + this.nbDescendants + " descendants)\n";
		
		if (Objects.nonNull(this.left)) {
        	res += this.left.toString(offset + "  ");
    	}
    
    	if (Objects.nonNull(this.right)) {
        	res += this.right.toString(offset + "  ");
    	}
    
    	return res;
	}
	
	
	
	protected void updateNumberOfDescendants() {
		this.nbDescendants = 0;
		if (Objects.nonNull(this.left)) {
			this.nbDescendants += 1 + this.left.nbDescendants;
		}
		if (Objects.nonNull(this.right)) {
			this.nbDescendants += 1 + this.right.nbDescendants;
		}
		if (Objects.nonNull(this.up)) {
			up.updateNumberOfDescendants();
		}
	}
	

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		BinaryTreeAlmostComplete treeUneVal = new BinaryTreeAlmostComplete(42);
		BinaryTreeAlmostComplete treeUnFG = new BinaryTreeAlmostComplete(new int[] {10, 20});
		BinaryTreeAlmostComplete treeDeuxF = new BinaryTreeAlmostComplete(new int[] {10, 20, 30});
		BinaryTreeAlmostComplete myTree = new BinaryTreeAlmostComplete(new int[] {109, 107,111,112,103,104,110,101,106,102,108,105});
		System.out.println(myTree.toString());
		myTree.siftDown();
		System.out.println(myTree.toString());
	}

}
