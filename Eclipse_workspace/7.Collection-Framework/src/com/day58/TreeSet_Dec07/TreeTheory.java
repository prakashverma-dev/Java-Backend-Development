package com.day58.TreeSet_Dec07;

/*
 
 # What is Tree Data Structure and Types of tree ?
 # What is Binary Tree and its Variations Tree?
 # What is Binary Search Tree and Self-Balancing Binary Search Tree ?
 # What is Red-Black Tree ?


# Tree : Tree Data Structure is non-linear Data Structure, It is  Hierachical Data Structure where It stores data in Hirachical way rather Linear Fashion like LinkedList, Array Etc.

In Tree, We create different Nodes. In tree all about creating Nodes like LinkedList.

Like LinkedList, Tree also have node concept and here a node can store three things in memory : 
 
 [  [Left Pointer ] [ Key/Data ]  [Right Pointer] ]  	;Left Pointer refers to the Left Node.
 	
 														 Left Pointer refers to the Right Node.

Similar to LinkedList, tree Stores Data in Node form.
 

Tree and Graph Major Difference is that Tree Doesn't have any closing loops.
Tree has Root Node, Internal Nodes, Leaf Nodes which Graph Doesnot have.


# There are some Terminology Related To Tree Data Structure : -

Root : Top Node or Starting Node of Tree, called Root Node.A root having node Parent Node, called Root node.

Parent Node and Child Node : Every Node have Parent Node and Parent Node can have child node or Not.

Children Node : any node which extends parent node, called children Node. 

Ancestors Node : All Nodes of Parent to PArent till reach Root Node, called as Anchestors of that child Node.

Leaf Node : A node having zero child or no branch, called Leaf Node.




Edge : A line which connects two nodes i.e Parent and Child Node, called as Edge.

Levels : We level each node to Target Nodes with Levels startting from 0,1, 2, so on..

'Depth' of a Node : The no of Edges to travel to reach Target Node from Root Node, called as Depth. It can be calculated via Levels Drawing.

'Height' of The Tree : The Leaf Nodes, which have highest Depth from the root Node, refers as Height of Tree.

SubTree : A SubTree can be PArt of Main Tree which having its own Root Node and every Terminology. A Single Node can also called a SubTree of Main Tree.




# Types of Tree : -

1) Binary Tree : Each node has up to two children.

2) Binary Search Tree(BST) : A type of Binary Tree where for each node, the left child node has a lower value, and the right child node has a higher value.

3) AVL Tree/Self-balancing Binary Search Tree : A type of Binary Search Tree that self-balances so that for every node, the difference in height between the left and right subtrees is at most 1. This balance is maintained through rotations when nodes are inserted or deleted.

4) Red-Black Tree : 



1) Binary Tree(BT) : When we have at Most 2 child node i.e 2 or 1 or 0 for every node in Tree, but not more than 2 node, called as Binary Tree.

How to Draw Binary Tree/Demerit of Binary Tree :  While drawing Binary Tree, we can draw it in any order, so it will hard for loop-up or search an element from Binary Tree, The Time complexity would be O(N) - linear Time Complexity.
				  
  x
 / \
y   z
     \
     q
      \
      p
      \
       c
 
 
 
				    
2) Binary Search Tree(BST) : It is type of Binary Tree where for each node, the left child node has a lower value, and the right child node has a higher value while drawing the Binary Search Tree.

Binary Search Tree implemented to put the data/node in some order, so In Searching of an element would be easy with O(LogN) time complexity for Average Case. 

Rule of Binary Search Tree : i) When we insert any new node value at each node, firstly we compare the new node value with Current Node or Root Node, and The higher value will put in right side of Tree and the lower value will put left side of Tree.
 
 
 ii) If There is already Present Higher Value at right side, we again compare with Present Node and put either in left side or right side.
 
 iii) If There is already Present Lower value at left side, we again compare with Present Node and put either in left side or right side.
 
 iv) If keys or Data are duplicates we can put in either side from Parent Node. Putting In Left Side called as 'Left Biased' and Putting IN right side called as 'Right Biased'. But In entire Tree follow one pattern either Left Biased or Right Biased.
 
 
 
 Ex: Draw/Create Binary Search Tree(BST) with following keys or Data -
	4,2,3,6,5,7,1
 

		4 
	  /   \
 	 2     6
	/ \    / \
   1   3  5   7
   
 Ex2:  8,7,12,15,2,5. Draw the Binary Search Tree for this -
 
  				 8
  				/  \
			  7    12
			 /		 \
			2  		  15
 			\
 			 5
 
   
 Note : In BST, The Top Left LEaf node element, will be smallest element from the TRee.
 	            The Top right LEaf node element, will be largest element from the TRee.
 Note : In any Binary Search tree, By Checking its 'IN ORDER' sequence it always gives the Sorted Array/Data.  
 
 		Average Case for Binary Search tree :  Height of BST(h) : O (Log N)
 
 

3) Self-Balancing Binary Search Tree /AVL Tree : The Demerit of Binary Search tree is that when data is already sorted then Binary Search Tree structure would perform an Linear Structure and we will get O(N) Search Time Complexity. Ex :

1, 2 ,3, 4, 5

1
\
 2
  \
   3
    \
     4
      \
       5
       
Self Balancing BST is also called as AVL Tree.

A self-balancing tree is a tree data structure that automatically adjusts its shape and node positions during insertions and deletions to keep its height roughly minimal, guaranteeing O(log n)) time for search, insert, and delete operations.




 # How to make Binary Search Tree as Balanced : TO achieve the Time Complexity of Binary Search Tree as O( Log N ) always in the worst case. It is done via when we maintaining the height of BST as either -1 or 0 or +1. 
 
 By Rotating the LL, RR, LR, RL with these rotations we can achive the Binary Search Tree as balanced. 

The only difference between a Regular Binary Search Tree and an AVL Tree is that AVL Tree/Balanced BST do rotation operations in addition, to keep the tree balance.

 
 Balance Factor = (Height of Left Sub-Tree)  - ( Height of Right Sub Tree)  =  would be  -1 or 0 or +1
                = 2 - 2 = 0 --> henced, Balacned BST.
	   0
	/	 \
   0      0
  /        \
 0 			0
 
 
Height = The no of Edges we pass or cross to reach to leaf node.


Note : For Balanced Binary Search Tree, the heigh of the Tree would be always O(Log N) even in worst case of searching an element.




4) Red-Black Tree :  A Red-Black Tree is a type of 'Self-Balancing Binary Search Tree' with specific properties that ensures it remains Balanced, providing efficient insetions, deletion and loop up operations. It was introduced by Rudolf Bayer in 1972, After AVL Tree introduction.

A self-balancing Red-Black tree is a specialized Binary Search Tree (BST) that automatically keeps its height balanced during insertions and deletions, guaranteeing (O(log n)) time complexity for searching, inserting, and deleting data in worst case.

In Red-Black tree, a node stores four things : Left Node, Color, Key, Right Node 

In Red-Black tree each Node would be In Black Color or Red Color only.

It also takes O(LogN) Search time complexity with better arrangement of Nodes in Red and Black Colors.

# Rules of Red-Black Tree : To stay balanced, a Red-Black tree must always obey five rules -

i) Node color : Each Node is either Red or Black In color.
					
ii) Root Node : The root node must be Black Node. 

iii) Red Node Positioning : No two Red Nodes can come after another red Node. ie. No Two Red Nodes can be adjacent.

iv) Equal Black Node-Height : At from any node, The total no of Black nodes in left side must have same no in Right side.

v) NIL Node :  All leaf Node having no child would have Black Node with No Data stores, store NIL/null pointers. 



In Red-Black Tree, It enforcing strict rules that force the tree to rearrange itself whenever it gets too unbalanced.



Note : a) Insert / Delete Speed In Red-Black tree is faster than AVL Tree.
	   b) Always O(LogN) time compelxity for worst case.
	   c) Real-World Usage : Java uses Red-Black tree to implement the TreeMap, TreeSet, in order to achive best Time Complexity of O(Log N) in searchng an eleemnt in worst Case. 







 
 
 
 */
public class TreeTheory {

	public static void main(String[] args) {

	}

}
