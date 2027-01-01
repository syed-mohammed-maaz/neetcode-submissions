class Node{
    int key,val;
    Node next,prev;

    Node(int key,int value){
        this.key=key;
        this.val=value;
        this.next=null;
        this.prev=null;
    }
}

class LRUCache {


    Map<Integer,Node> cache;
    int max;
    Node left,right;
    
    public LRUCache(int capacity) {
       cache=new HashMap<>(capacity);
       max=capacity;
       left=new Node(0,0);
       right=new Node(0,0);
       left.next=right;
       right.prev=left;

    }

    public void remove(Node node){
        Node prev=node.prev;
        Node next=node.next;
        prev.next=next;
        next.prev=prev;;
    }

    public void insert(Node node){
        Node prev=right.prev;
        prev.next=node;
        node.prev=prev;
        node.next=right;
        right.prev=node;
    }

    
    public int get(int key) {
        if(cache.containsKey(key)){
            Node node=cache.get(key);
            remove(node);
            insert(node);

            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            Node n=cache.get(key);
            remove(n);
        }

        Node node=new Node(key,value);
        cache.put(key,node);
        insert(node);

        if(cache.size()>max){
            cache.remove(left.next.key);
            remove(left.next);
        }
    }
}
