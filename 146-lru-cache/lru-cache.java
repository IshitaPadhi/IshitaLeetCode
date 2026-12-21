class LRUCache {
    class Node{
        int key;
        int value;
        Node prev;
        Node next;
        Node(int key,int value){
            this.key=key;
            this.value=value;
        }
    }
    HashMap<Integer,Node>map;
    int capacity;
    Node head;
    Node tail;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        map=new HashMap<>();
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;

    }
    // Insert node right after head
    private void insert(Node node){
        Node temp=head.next;
        node.next=temp;
        node.prev=head;
        head.next=node;
        temp.prev=node;
    }
    // Remove a node from doubly linked list
    private void remove(Node node){
        Node prev=node.prev;
        Node next=node.next;
        prev.next=next;
        next.prev=prev;
    }

    
    public int get(int key) {//O(1)
        if(!map.containsKey(key)){
            return -1;
        }
        Node node=map.get(key);
        //move it to the most recently used position
        remove(node);
        insert(node);
        return node.value;
    }
    
    public void put(int key, int value) {
       
        //if key is already present then we overrwrite the value
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.value=value;
            remove(node);
            insert(node);
            return;
        }
        //if Cache is full then we remove the last element out 
        if(map.size()==capacity){
            Node lru=tail.prev; //to track the last node
            remove(lru);
            map.remove(lru.key);
        }
        //first checking conditions and then inserting 
        Node newNode=new Node(key,value);
        insert(newNode);
        map.put(key,newNode);

    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */