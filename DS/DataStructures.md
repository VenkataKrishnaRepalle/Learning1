# Data Structures

This document provides an overview of common data structures used in computer science, along with their definitions, properties, and typical use cases.

## Table of Contents
1. [Arrays](#arrays)
2. [Linked Lists](#linked-lists)
3. [Stacks](#stacks)
4. [Queues](#queues)
5. [Maps](#maps)
6. [Sets](#sets)
7. [Trees](#trees)
8. [Graphs](#graphs)


## Arrays
An array is a collection of elements identified by index or key. It is a fixed-size data structure that stores elements of the same type in contiguous memory locations.

**Properties:**
- Fixed size
- Elements are of the same type
- Fast access by index

**Use Cases:**
- Storing a list of items
- Implementing other data structures like stacks and queues
- Matrix representation
- Sorting algorithms
- Searching algorithms

**Examples:**
```java
int[] numbers = {1, 2, 3, 4, 5};
```

**Time Complexity:**
- Access: O(1)
- Search: O(n)
- Insertion: O(n)
- Deletion: O(n)
- Space Complexity: O(n)

**Common Operations:**
- Accessing an element: `array[index]`
- Modifying an element: `array[index] = value`
- Iterating through elements: `for (int i = 0; i < array.length; i++) { ... }`
- Finding the length: `array.length`
- Sorting: `Arrays.sort(array)`
- Searching: `Arrays.binarySearch(array, key)`
- Copying: `System.arraycopy(src, srcPos, dest, destPos, length)`
- Resizing: Create a new array and copy elements
- Multidimensional arrays: `int[][] matrix = new int[rows][cols];`

**Common Variants:**
- **Dynamic Arrays (e.g., ArrayList in Java):** Arrays that can grow or shrink in size dynamically.
  ```java
  ArrayList<Integer> dynamicArray = new ArrayList<>();
  dynamicArray.add(1);
  dynamicArray.add(2);
  dynamicArray.remove(0);
  ```
- **Multidimensional Arrays:** Arrays with more than one dimension, often used to represent matrices or grids.
  ```java
  int[][] matrix = new int[3][3];
  matrix[0][1] = 5;
  ```
- **Sparse Arrays:** Arrays where most elements are default values (e.g., 0), often optimized using maps.
  ```java
  Map<Integer, Integer> sparseArray = new HashMap<>();
  sparseArray.put(100, 1); // Only store non-default values
  ```
- **Circular Arrays:** Arrays that treat the end as connected to the beginning, useful for circular buffers.
  ```java
  int[] circularArray = new int[5];
  int front = 0, rear = 0;
  rear = (rear + 1) % circularArray.length;
  ```
- **Associative Arrays (e.g., HashMap in Java):** Arrays that use key-value pairs instead of integer indices (also called maps or dictionaries).
  ```java
  Map<String, Integer> associativeArray = new HashMap<>();
  associativeArray.put("apple", 3);
  associativeArray.put("banana", 5);
  ```
- **Jagged Arrays:** Arrays of arrays where inner arrays can have different lengths.
  ```java
  int[][] jaggedArray = new int[3][];
  jaggedArray[0] = new int[2];
  jaggedArray[1] = new int[4];
  jaggedArray[2] = new int[1];
  ```
- **Typed Arrays (e.g., in JavaScript):** Arrays that enforce a specific data type for all elements (common in JavaScript for binary data).
  ```javascript
  let intArray = new Int32Array([1, 2, 3, 4]);
  ```
- **Fixed-size Arrays:** Arrays whose size is set at creation and cannot be changed.
  ```java
  int[] fixedArray = new int[5];
  fixedArray[0] = 10;
  ```
- **Resizable Arrays:** Arrays that can grow or shrink in size dynamically.
  ```java
  ArrayList<Integer> resizableArray = new ArrayList<>();
  resizableArray.add(10);
  resizableArray.add(20);
  resizableArray.remove(0);
  ```
- **Immutable Arrays:** Arrays whose contents cannot be changed after creation.
  ```java
  List<Integer> immutableArray = List.of(1, 2, 3, 4, 5);
  // immutableArray.add(6); // Throws UnsupportedOperationException
  ```
- **Bit Arrays:** Arrays that store bits (0 or 1) efficiently, often used for flags or compact data storage.
  ```java
  BitSet bitArray = new BitSet(8);
  bitArray.set(0); // Set bit at index 0 to 1
  bitArray.clear(1); // Set bit at index 1 to 0
  boolean isSet = bitArray.get(0); // true
  ```
  ```javascript
  let bitArray = new Uint8Array(1); // 8 bits
  bitArray[0] |= 1 << 2; // Set bit 2
  ```

**Common Libraries/Frameworks:**
- Java: `java.util.Arrays`, `java.util.ArrayList`
- JavaScript: Native array methods, `TypedArray`

**Examples in Java:**
```java
int[] numbers = {1, 2, 3, 4, 5};
System.out.println(numbers[0]); // Accessing the first element
numbers[1] = 10; // Modifying the second element
for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]); // Iterating through elements
}
Arrays.sort(numbers); // Sorting the array
int index = Arrays.binarySearch(numbers, 10); // Searching for an element
```

## Linked Lists
A linked list is a linear data structure where elements, called nodes, are stored in non-contiguous memory locations. Each node contains data and a reference (or pointer) to the next node in the sequence.

**Properties:**
- Dynamic size
- Elements can be of different types
- Efficient insertions and deletions

**Use Cases:**
- Implementing stacks and queues
- Dynamic memory allocation
- Graph adjacency lists

**Examples:**
```java
class Node { int data; Node next; }
```

**Time Complexity:**
- Access: O(n)
- Search: O(n)
- Insertion: O(1) (at head)
- Deletion: O(1) (at head)
- Space Complexity: O(n)

**Common Operations:**
- Inserting a node: `newNode.next = head; head = newNode;`
- Deleting a node: `head = head.next;`
- Traversing the list: `while (current != null) { ... current = current.next; }`
- Searching for a value: `while (current != null) { if (current.data == value) return current; current = current.next; }`
- Finding the length: `int length = 0; while (current != null) { length++; current = current.next; }`
- Reversing the list: `Node prev = null; Node current = head; while (current != null) { Node next = current.next; current.next = prev; prev = current; current = next; } head = prev;`

**Common Variants:**
- **Singly Linked List:** Each node contains data and a reference to the next node. Traversal is only possible in one direction.
  ```java
  class Node {
      int data;
      Node next;
      Node(int data) { this.data = data; }
  }
  Node head = new Node(1);
  head.next = new Node(2);
  ```
- **Doubly Linked List:** Each node contains data, a reference to the next node, and a reference to the previous node. Traversal is possible in both directions.
  ```java
  class DNode {
      int data;
      DNode prev, next;
      DNode(int data) { this.data = data; }
  }
  DNode head = new DNode(1);
  DNode second = new DNode(2);
  head.next = second;
  second.prev = head;
  ```
- **Circular Linked List:** The last node points back to the first node, forming a circle. Can be singly or doubly linked.
  ```java
  class Node {
      int data;
      Node next;
      Node(int data) { this.data = data; }
  }
  Node head = new Node(1);
  Node second = new Node(2);
  head.next = second;
  second.next = head; // Circular link
  ```
- **Skip List:** A layered linked list with multiple levels, where higher levels allow faster traversal by skipping nodes. Supports fast search, insertion, and deletion (average O(log n)).
  ```java
  class SkipNode {
      int data;
      SkipNode[] forward; // Array of forward pointers for each level
      SkipNode(int data, int level) { this.data = data; forward = new SkipNode[level + 1]; }
  }
  ```
- **Unrolled Linked List:** Each node stores an array of elements instead of a single element, reducing pointer overhead and improving cache performance.
  ```java
  class UnrolledNode {
      int[] elements = new int[4]; // Example block size
      int numElements = 0;
      UnrolledNode next;
  }
  ```
- **Self-adjusting Linked List (e.g., Move-to-Front):** A linked list that reorders itself based on access patterns, such as moving accessed elements to the front.
  ```java
  void moveToFront(Node head, int key) {
      Node prev = null, curr = head;
      while (curr != null && curr.data != key) {
          prev = curr;
          curr = curr.next;
      }
      if (curr != null && prev != null) {
          prev.next = curr.next;
          curr.next = head;
          head = curr;
      }
  }
  ```

**Common Libraries/Frameworks:**
- Java: `java.util.LinkedList`
- JavaScript: Custom implementations or libraries like `singly-linked-list`

**Examples in Java:**
```java
class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; this.next = null; }
}
class LinkedList {
    Node head;
    void insert(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }
    void delete() {
        if (head != null) {
            head = head.next;
        }
    }
    void traverse() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
```

## Stacks
A stack is a linear data structure that follows the Last In First Out (LIFO) principle. Elements can be added or removed only from the top of the stack.

**Properties:**
- LIFO order
- Dynamic size
- Efficient push and pop operations

**Use Cases:**
- Expression evaluation
- Backtracking algorithms
- Function call management (call stack)

**Examples:**
```java
class Stack { int top; int[] arr; }
```

**Time Complexity:**
- Access: O(n)
- Search: O(n)
- Insertion (Push): O(1)
- Deletion (Pop): O(1)
- Space Complexity: O(n)

**Common Operations:**
- Pushing an element: `stack.push(value);`
- Popping an element: `stack.pop();`
- Peeking at the top element: `stack.peek();`
- Checking if the stack is empty: `stack.isEmpty();`
- Finding the size of the stack: `stack.size();`

**Common Variants:**
- **Array-based Stack:** A stack implemented using an array. The size is fixed at creation.
  ```java
  class ArrayStack {
      int[] arr;
      int top;
      ArrayStack(int size) {
          arr = new int[size];
          top = -1;
      }
      void push(int value) {
          if (top < arr.length - 1) arr[++top] = value;
      }
      int pop() {
          if (top >= 0) return arr[top--];
          return -1; // Stack underflow
      }
  }
  ```
- **Linked List-based Stack:** A stack implemented using a linked list. The size can grow dynamically.
  ```java
  class Node {
      int data;
      Node next;
      Node(int data) { this.data = data; }
  }
  class LinkedListStack {
      Node top;
      void push(int value) {
          Node node = new Node(value);
          node.next = top;
          top = node;
      }
      int pop() {
          if (top == null) return -1;
          int value = top.data;
          top = top.next;
          return value;
      }
  }
  ```
- **Dynamic Stack:** A stack that can grow in size as needed, typically implemented using a resizable array (like ArrayList in Java).
  ```java
  import java.util.ArrayList;
  class DynamicStack {
      ArrayList<Integer> list = new ArrayList<>();
      void push(int value) { list.add(value); }
      int pop() {
          if (list.isEmpty()) return -1;
          return list.remove(list.size() - 1);
      }
  }
  ```
- **Bounded Stack:** A stack with a fixed maximum capacity. Push operations fail or throw an error if the stack is full.
  ```java
  class BoundedStack {
      int[] arr;
      int top;
      int capacity;
      BoundedStack(int capacity) {
          this.capacity = capacity;
          arr = new int[capacity];
          top = -1;
      }
      boolean push(int value) {
          if (top >= capacity - 1) return false; // Stack full
          arr[++top] = value;
          return true;
      }
      int pop() {
          if (top < 0) return -1;
          return arr[top--];
      }
  }
  ```

**Common Libraries/Frameworks:**
- Java: `java.util.Stack`, `java.util.Deque`
- JavaScript: Custom implementations or libraries like `stack-js`

**Examples in Java:**
```java
class Stack {
    int top;
    int[] arr;
    Stack(int size) {
        arr = new int[size];
        top = -1;
    }
    void push(int value) {
        if (top < arr.length - 1) {
            arr[++top] = value;
        }
    }
    int pop() {
        if (top >= 0) {
            return arr[top--];
        }
        return -1; // Stack underflow
    }
    int peek() {
        if (top >= 0) {
            return arr[top];
        }
        return -1; // Stack is empty
    }
    boolean isEmpty() {
        return top == -1;
    }
    int size() {
        return top + 1;
    }
}
```

## Queues
A queue is a linear data structure that follows the First In First Out (FIFO) principle. Elements can be added at the rear and removed from the front of the queue.

**Properties:**
- FIFO order
- Dynamic size
- Efficient enqueue and dequeue operations

**Use Cases:**
- Task scheduling
- Print spooling
- Breadth-first search (BFS) algorithms

**Examples:**
```java
class Queue { int front, rear; int[] arr; }
```

**Time Complexity:**
- Access: O(n)
- Search: O(n)
- Insertion (Enqueue): O(1)
- Deletion (Dequeue): O(1)
- Space Complexity: O(n)

**Common Operations:**
- Enqueuing an element: `queue.enqueue(value);`
- Dequeuing an element: `queue.dequeue();`
- Peeking at the front element: `queue.peek();`
- Checking if the queue is empty: `queue.isEmpty();`
- Finding the size of the queue: `queue.size();`

**Common Variants:**
- **Array-based Queue:** A queue implemented using an array. The size is fixed at creation.
  ```java
  class ArrayQueue {
      int[] arr;
      int front, rear, size;
      ArrayQueue(int capacity) {
          arr = new int[capacity];
          front = 0;
          rear = -1;
          size = 0;
      }
      void enqueue(int value) {
          if (size == arr.length) return; // Queue full
          arr[++rear] = value;
          size++;
      }
      int dequeue() {
          if (size == 0) return -1; // Queue empty
          int value = arr[front++];
          size--;
          return value;
      }
  }
  ```
- **Linked List-based Queue:** A queue implemented using a linked list. The size can grow dynamically.
  ```java
  class Node {
      int data;
      Node next;
      Node(int data) { this.data = data; }
  }
  class LinkedListQueue {
      Node front, rear;
      void enqueue(int value) {
          Node node = new Node(value);
          if (rear != null) rear.next = node;
          rear = node;
          if (front == null) front = node;
      }
      int dequeue() {
          if (front == null) return -1;
          int value = front.data;
          front = front.next;
          if (front == null) rear = null;
          return value;
      }
  }
  ```
- **Circular Queue:** A queue implemented using an array where the end wraps around to the beginning, forming a circle.
  ```java
  class CircularQueue {
      int[] arr;
      int front, rear, size;
      CircularQueue(int capacity) {
          arr = new int[capacity];
          front = 0;
          rear = 0;
          size = 0;
      }
      void enqueue(int value) {
          if (size == arr.length) return; // Queue full
          arr[rear] = value;
          rear = (rear + 1) % arr.length;
          size++;
      }
      int dequeue() {
          if (size == 0) return -1; // Queue empty
          int value = arr[front];
          front = (front + 1) % arr.length;
          size--;
          return value;
      }
  }
  ```
- **Priority Queue:** A queue where each element has a priority, and elements are dequeued in order of priority (not strictly FIFO).
  ```java
  import java.util.PriorityQueue;
  PriorityQueue<Integer> pq = new PriorityQueue<>();
  pq.add(5);
  pq.add(2);
  pq.add(8);
  int min = pq.poll(); // Returns 2 (smallest element)
  ```
- **Deque (Double-ended Queue):** A queue that allows insertion and removal of elements from both the front and the rear.
  ```java
  import java.util.Deque;
  import java.util.LinkedList;
  Deque<Integer> deque = new LinkedList<>();
  deque.addFirst(1); // Insert at front
  deque.addLast(2);  // Insert at rear
  int front = deque.removeFirst(); // Remove from front
  int rear = deque.removeLast();   // Remove from rear
  ```

**Common Libraries/Frameworks:**
- Java: `java.util.Queue`, `java.util.LinkedList`, `java.util.PriorityQueue`
- JavaScript: Custom implementations or libraries like `queue-fifo`

**Examples in Java:**
```java
class Queue {
    int front, rear;
    int[] arr;
    Queue(int size) {
        arr = new int[size];
        front = 0;
        rear = -1;
    }
    void enqueue(int value) {
        if (rear < arr.length - 1) {
            arr[++rear] = value;
        }
    }
    int dequeue() {
        if (front <= rear) {
            return arr[front++];
        }
        return -1; // Queue underflow
    }
    int peek() {
        if (front <= rear) {
            return arr[front];
        }
        return -1; // Queue is empty
    }
    boolean isEmpty() {
        return front > rear;
    }
    int size() {
        return rear - front + 1;
    }
}
```

## Maps
A map is a collection of key-value pairs, where each key is unique and is used to retrieve its corresponding value. Maps are also known as dictionaries or associative arrays in other languages.

**Properties:**
- Stores data as key-value pairs
- Keys are unique
- Fast lookup, insertion, and deletion (depending on implementation)

**Use Cases:**
- Storing and retrieving data by a unique key
- Implementing caches
- Counting frequencies
- Indexing data

**Common Variants:**
- **HashMap:**
    - Unordered map based on hash table.
    - Allows one null key and multiple null values.
    - Not thread-safe.
    - Example:
      ```java
      import java.util.HashMap;
      HashMap<String, Integer> map = new HashMap<>();
      map.put("apple", 3);
      map.put("banana", 5);
      int value = map.get("apple"); // 3
      ```
- **LinkedHashMap:**
    - Maintains insertion order of keys.
    - Slightly slower than HashMap due to ordering.
    - Example:
      ```java
      import java.util.LinkedHashMap;
      LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
      map.put("apple", 3);
      map.put("banana", 5);
      for (String key : map.keySet()) {
          System.out.println(key); // apple, banana (in order)
      }
      ```
- **TreeMap:**
    - Keys are sorted according to their natural ordering or a custom comparator.
    - Does not allow null keys.
    - Example:
      ```java
      import java.util.TreeMap;
      TreeMap<String, Integer> map = new TreeMap<>();
      map.put("banana", 5);
      map.put("apple", 3);
      for (String key : map.keySet()) {
          System.out.println(key); // apple, banana (sorted)
      }
      ```

**Common Libraries/Frameworks:**
- Java: `java.util.HashMap`, `java.util.LinkedHashMap`, `java.util.TreeMap`

## Sets
A set is a collection of unique elements. Sets do not allow duplicate values and are commonly used to test membership, remove duplicates, and perform set operations like union and intersection.

**Properties:**
- No duplicate elements
- Fast membership test, insertion, and deletion (depending on implementation)

**Use Cases:**
- Removing duplicates from a collection
- Membership testing
- Mathematical set operations (union, intersection, difference)

**Common Variants:**
- **HashSet:**
    - Unordered set based on hash table.
    - Allows one null element.
    - Example:
      ```java
      import java.util.HashSet;
      HashSet<String> set = new HashSet<>();
      set.add("apple");
      set.add("banana");
      set.add("apple"); // Duplicate, will not be added
      System.out.println(set.contains("banana")); // true
      ```
- **LinkedHashSet:**
    - Maintains insertion order of elements.
    - Example:
      ```java
      import java.util.LinkedHashSet;
      LinkedHashSet<String> set = new LinkedHashSet<>();
      set.add("apple");
      set.add("banana");
      for (String s : set) {
          System.out.println(s); // apple, banana (in order)
      }
      ```
- **TreeSet:**
    - Elements are sorted according to their natural ordering or a custom comparator.
    - Does not allow null elements.
    - Example:
      ```java
      import java.util.TreeSet;
      TreeSet<String> set = new TreeSet<>();
      set.add("banana");
      set.add("apple");
      for (String s : set) {
          System.out.println(s); // apple, banana (sorted)
      }
      ```

**Common Libraries/Frameworks:**
- Java: `java.util.HashSet`, `java.util.LinkedHashSet`, `java.util.TreeSet`


## Trees
A tree is a hierarchical data structure consisting of nodes, where each node has a value and a list of child nodes. The top node is called the root, and nodes with no children are called leaves.

**Properties:**
- Hierarchical structure
- Dynamic size
- Efficient search, insertion, and deletion operations

**Use Cases:**
- Representing hierarchical data (e.g., file systems)
- Binary search trees for efficient searching
- Expression trees

**Examples:**
```java
class TreeNode { int data; List<TreeNode> children; }
```

**Time Complexity:**
- Access: O(n)
  - Search: O(log n) for balanced trees
  - Insertion: O(log n) for balanced trees
  - Deletion: O(log n) for balanced trees
- Space Complexity: O(n)

**Common Operations:**
- Inserting a node: `insert(value);`
- Deleting a node: `delete(value);`
- Traversing the tree: `preOrder(node); inOrder(node); postOrder(node); levelOrder(node);`
- Searching for a value: `search(node, value);`
- Finding the height of the tree: `height(node);`
- Finding the number of nodes: `countNodes(node);`

**Common Variants:**
- **Binary Tree:** A tree in which each node has at most two children, referred to as the left child and the right child.
  ```java
  class BinaryTreeNode {
      int data;
      BinaryTreeNode left, right;
      BinaryTreeNode(int data) { this.data = data; }
  }
  // Usage
  BinaryTreeNode root = new BinaryTreeNode(1);
  root.left = new BinaryTreeNode(2);
  root.right = new BinaryTreeNode(3);
  ```
- **Binary Search Tree (BST):** A binary tree where for each node, all elements in the left subtree are less than the node, and all elements in the right subtree are greater.
  ```java
  class BSTNode {
      int data;
      BSTNode left, right;
      BSTNode(int data) { this.data = data; }
  }
  class BST {
      BSTNode root;
      void insert(int data) {
          root = insertRec(root, data);
      }
      BSTNode insertRec(BSTNode node, int data) {
          if (node == null) return new BSTNode(data);
          if (data < node.data) node.left = insertRec(node.left, data);
          else if (data > node.data) node.right = insertRec(node.right, data);
          return node;
      }
  }
  // Usage
  BST bst = new BST();
  bst.insert(10);
  bst.insert(5);
  bst.insert(15);
  ```
- **AVL Tree:** A self-balancing binary search tree where the heights of the two child subtrees of any node differ by at most one.
  ```java
  class AVLNode {
      int data, height;
      AVLNode left, right;
      AVLNode(int data) { this.data = data; height = 1; }
  }
  class AVLTree {
      AVLNode root;
      // Insert, delete, rotate, and balance methods would be here
  }
  // Usage
  AVLTree avl = new AVLTree();
  // avl.insert(20); avl.insert(10); avl.insert(30); // etc.
  ```
- **Red-Black Tree:** A self-balancing binary search tree where each node has an extra bit for color (red or black) and balancing is maintained through color and rotation rules.
  ```java
  class RBNode {
      int data;
      boolean isRed;
      RBNode left, right, parent;
      RBNode(int data) { this.data = data; isRed = true; }
  }
  class RedBlackTree {
      RBNode root;
      // Insert, delete, rotate, and color-fix methods would be here
  }
  // Usage
  RedBlackTree rbt = new RedBlackTree();
  // rbt.insert(7); rbt.insert(3); rbt.insert(18); // etc.
  ```
- **B-Tree:** A self-balancing search tree in which nodes can have more than two children. Commonly used in databases and filesystems.
  ```java
  class BTreeNode {
      int[] keys;
      int t; // Minimum degree
      BTreeNode[] children;
      int n; // Number of keys
      boolean leaf;
      BTreeNode(int t, boolean leaf) {
          this.t = t;
          this.leaf = leaf;
          keys = new int[2 * t - 1];
          children = new BTreeNode[2 * t];
          n = 0;
      }
  }
  class BTree {
      BTreeNode root;
      int t;
      BTree(int t) { this.t = t; root = null; }
      // Insert, search, and split methods would be here
  }
  // Usage
  BTree btree = new BTree(3);
  // btree.insert(10); btree.insert(20); // etc.
  ```
- **Trie (Prefix Tree):** A tree used to efficiently store and retrieve keys in a dataset of strings, where each node represents a character of a key.
  ```java
  class TrieNode {
      TrieNode[] children = new TrieNode[26];
      boolean isEndOfWord;
  }
  class Trie {
      TrieNode root = new TrieNode();
      void insert(String word) {
          TrieNode node = root;
          for (char c : word.toCharArray()) {
              int idx = c - 'a';
              if (node.children[idx] == null) node.children[idx] = new TrieNode();
              node = node.children[idx];
          }
          node.isEndOfWord = true;
      }
  }
  // Usage
  Trie trie = new Trie();
  trie.insert("apple");
  ```
- **Segment Tree:** A tree used for storing information about intervals or segments, allowing efficient range queries and updates.
  ```java
  class SegmentTree {
      int[] tree;
      int n;
      SegmentTree(int[] arr) {
          n = arr.length;
          tree = new int[2 * n];
          build(arr);
      }
      void build(int[] arr) {
          for (int i = 0; i < n; i++) tree[n + i] = arr[i];
          for (int i = n - 1; i > 0; --i) tree[i] = tree[i << 1] + tree[i << 1 | 1];
      }
      int rangeSum(int l, int r) { // sum on interval [l, r)
          int sum = 0;
          for (l += n, r += n; l < r; l >>= 1, r >>= 1) {
              if ((l & 1) == 1) sum += tree[l++];
              if ((r & 1) == 1) sum += tree[--r];
          }
          return sum;
      }
  }
  // Usage
  int[] arr = {1, 3, 5, 7, 9, 11};
  SegmentTree st = new SegmentTree(arr);
  int sum = st.rangeSum(1, 4); // sum from index 1 to 3
  ```
- **Fenwick Tree (Binary Indexed Tree):** A data structure that provides efficient methods for calculation and manipulation of prefix sums in a table of values.
  ```java
  class FenwickTree {
      int[] bit;
      int n;
      FenwickTree(int n) {
          this.n = n;
          bit = new int[n + 1];
      }
      void update(int index, int value) {
          for (; index <= n; index += index & -index) bit[index] += value;
      }
      int query(int index) {
          int sum = 0;
          for (; index > 0; index -= index & -index) sum += bit[index];
          return sum;
      }
  }
  // Usage
  FenwickTree ft = new FenwickTree(10);
  ft.update(3, 5);
  int prefixSum = ft.query(3);
  ```

**Common Libraries/Frameworks:**
- Java: Custom implementations or libraries like `Apache Commons Collections`
- JavaScript: Custom implementations or libraries like `js-tree`

**Examples in Java:**
```java
class TreeNode {
    int data;
    List<TreeNode> children;
    TreeNode(int data) {
        this.data = data;
        this.children = new ArrayList<>();
    }
}
class Tree {
    TreeNode root;
    void insert(int parentData, int data) {
        TreeNode parentNode = search(root, parentData);
        if (parentNode != null) {
            parentNode.children.add(new TreeNode(data));
        }
    }
    TreeNode search(TreeNode node, int value) {
        if (node == null) return null;
        if (node.data == value) return node;
        for (TreeNode child : node.children) {
            TreeNode result = search(child, value);
            if (result != null) return result;
        }
        return null;
    }
    void preOrder(TreeNode node) {
        if (node == null) return;
        System.out.println(node.data);
        for (TreeNode child : node.children) {
            preOrder(child);
        }
    }
}
```

## Graphs
A graph is a collection of nodes (vertices) connected by edges. Graphs can be directed or undirected, weighted or unweighted.

**Properties:**
- Can represent complex relationships
- Dynamic size
- Efficient traversal and pathfinding algorithms

**Use Cases:**
- Social networks
- Network routing
- Recommendation systems

**Examples:**
```java
class Graph { Map<Integer, List<Integer>> adjList; }
```

**Time Complexity:**
- Access: O(V + E)
- Search: O(V + E)
- Insertion: O(1)
- Deletion: O(V + E)
- Space Complexity: O(V + E)

**Common Operations:**
- Adding a vertex: `addVertex(value);`
- Adding an edge: `addEdge(src, dest);`
- Removing a vertex: `removeVertex(value);`
- Removing an edge: `removeEdge(src, dest);`
- Traversing the graph: `DFS(vertex); BFS(vertex);`
- Searching for a path: `hasPath(src, dest);`
- Finding connected components: `connectedComponents();`
- Finding shortest path: `dijkstra(src);`

**Common Variants:**
- **Directed Graph:** A graph in which edges have a direction, going from one vertex to another (not bidirectional).
  ```java
  import java.util.*;
  class DirectedGraph {
      Map<Integer, List<Integer>> adjList = new HashMap<>();
      void addEdge(int src, int dest) {
          adjList.putIfAbsent(src, new ArrayList<>());
          adjList.get(src).add(dest);
      }
  }
  // Usage
  DirectedGraph dg = new DirectedGraph();
  dg.addEdge(1, 2);
  dg.addEdge(2, 3);
  ```
- **Undirected Graph:** A graph in which edges do not have a direction; connections are bidirectional.
  ```java
  import java.util.*;
  class UndirectedGraph {
      Map<Integer, List<Integer>> adjList = new HashMap<>();
      void addEdge(int u, int v) {
          adjList.putIfAbsent(u, new ArrayList<>());
          adjList.putIfAbsent(v, new ArrayList<>());
          adjList.get(u).add(v);
          adjList.get(v).add(u);
      }
  }
  // Usage
  UndirectedGraph ug = new UndirectedGraph();
  ug.addEdge(1, 2);
  ug.addEdge(2, 3);
  ```
- **Weighted Graph:** A graph in which each edge has an associated weight or cost.
  ```java
  import java.util.*;
  class WeightedGraph {
      Map<Integer, List<int[]>> adjList = new HashMap<>(); // int[]{neighbor, weight}
      void addEdge(int u, int v, int w) {
          adjList.putIfAbsent(u, new ArrayList<>());
          adjList.get(u).add(new int[]{v, w});
      }
  }
  // Usage
  WeightedGraph wg = new WeightedGraph();
  wg.addEdge(1, 2, 10);
  wg.addEdge(2, 3, 5);
  ```
- **Unweighted Graph:** A graph in which all edges are considered to have the same weight (or no weight).
  ```java
  // Same as UndirectedGraph or DirectedGraph, just without weights.
  ```
- **Cyclic Graph:** A graph that contains at least one cycle (a path that starts and ends at the same vertex).
  ```java
  // Any graph where a cycle exists, e.g. 1-2-3-1
  UndirectedGraph cg = new UndirectedGraph();
  cg.addEdge(1, 2);
  cg.addEdge(2, 3);
  cg.addEdge(3, 1); // This creates a cycle
  ```
- **Acyclic Graph:** A graph with no cycles. In directed graphs, this is called a Directed Acyclic Graph (DAG).
  ```java
  // A simple DAG: 1 -> 2 -> 3
  DirectedGraph dag = new DirectedGraph();
  dag.addEdge(1, 2);
  dag.addEdge(2, 3);
  ```
- **Bipartite Graph:** A graph whose vertices can be divided into two disjoint sets such that every edge connects a vertex in one set to a vertex in the other set.
  ```java
  // Example: Set1 = {1,3}, Set2 = {2,4}, edges: 1-2, 3-4
  UndirectedGraph bg = new UndirectedGraph();
  bg.addEdge(1, 2);
  bg.addEdge(3, 4);
  ```

**Common Libraries/Frameworks:**
- Java: Custom implementations or libraries like `JGraphT`
- JavaScript: Custom implementations or libraries like `graphlib`

**Examples in Java:**
```java
class Graph {
    Map<Integer, List<Integer>> adjList;
    Graph() {
        adjList = new HashMap<>();
    }
    void addVertex(int value) {
        adjList.putIfAbsent(value, new ArrayList<>());
    }
    void addEdge(int src, int dest) {
        adjList.putIfAbsent(src, new ArrayList<>());
        adjList.putIfAbsent(dest, new ArrayList<>());
        adjList.get(src).add(dest);
        adjList.get(dest).add(src); // For undirected graph
    }
    void DFS(int vertex, Set<Integer> visited) {
        visited.add(vertex);
        System.out.println(vertex);
        for (int neighbor : adjList.get(vertex)) {
            if (!visited.contains(neighbor)) {
                DFS(neighbor, visited);
            }
        }
    }
}
```

## Internal Working of HashMap and ConcurrentHashMap

### HashMap
- Stores key-value pairs in an array of buckets.
- Each key's `hashCode()` is computed and mapped to a bucket index using `(hash & (n-1))`, where `n` is the array size.
- If multiple keys map to the same bucket (collision), entries are stored in a linked list.
- In Java 8+, if the number of entries in a bucket exceeds 8 and keys are comparable, the linked list is converted to a balanced red-black tree for faster search.
- On `put()`, checks for existing key (using `equals()`), updates value or adds a new node.
- On `get()`, computes the bucket index, then traverses the list/tree to find the key.
- Not thread-safe.

### ConcurrentHashMap
- Designed for thread-safe operations.
- Divides the map into segments (Java 7) or uses a bucket array with fine-grained locks (Java 8+).
- Each bucket can be locked independently, allowing concurrent reads and updates.
- Uses CAS (Compare-And-Swap) and synchronized blocks for updates.
- No locking for read operations; only the bucket being modified is locked during writes.
- No null keys or values allowed.

### When HashMap Uses LinkedList vs Tree
- **LinkedList**: Used for collision handling when the number of entries in a bucket is less than 8.
- **Tree (Red-Black Tree)**: Used when the number of entries in a bucket exceeds 8 and keys are comparable. This improves search performance from O(n) to O(log n).

| Feature                | HashMap                | ConcurrentHashMap         |
|------------------------|------------------------|---------------------------|
| Thread Safety          | No                     | Yes (fine-grained locks)  |
| Null Keys/Values       | Allowed                | Not Allowed               |
| Collision Handling     | Linked List/Tree       | Linked List/Tree          |
| Performance            | Fast, not safe         | Slightly slower, safe     |
| Use Case               | Single-threaded        | Multi-threaded            |

### LinkedList vs Tree in HashMap
- **LinkedList**: Used for buckets with few collisions (less than 8 entries).
- **Tree**: Used for buckets with many collisions (8 or more entries and comparable keys).

### When to Use LinkedList vs Tree (General Data Structures)
| Use Case                        | LinkedList         | Tree                |
|----------------------------------|-------------------|---------------------|
| Sequential access               | Yes               | Sometimes           |
| Fast insert/delete (anywhere)   | Yes               | Yes (with balancing)|
| Fast search/sorted data         | No                | Yes                 |
| Hierarchical data               | No                | Yes                 |
| Random access by index          | No                | No (unless array-based tree)|

Choose **LinkedList** for linear, sequential data; choose **Tree** for hierarchical or sorted data with efficient search.
