class LRUCache {
    class Node{
        int key,val;
        Node prev,next;
        Node(int key,int val){
            this.val=val;
            this.key=key;
        }
    }
    Map<Integer,Node> map;
    Node tail;
    Node head;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        map=new HashMap<>();
        tail=new Node(-1,-1);
        head=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node curr=map.get(key);
        remove(curr);
        insertUpdate(curr);
        return curr.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            
            remove(map.get(key));
            map.remove(key);
            
        }
        if(map.size()==capacity){
            Node lru=tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
        Node newNode=new Node(key,value);
        map.put(key,newNode);
        insertUpdate(newNode);
    }

    public void remove(Node node){
        Node a=node.prev;
        Node b=node.next;
        a.next=b;
        b.prev=a;
    }
    public void insertUpdate(Node node){
        Node a=head.next;
        node.next=a;
        head.next=node;

        node.prev=head;
        a.prev=node;
    }
}
