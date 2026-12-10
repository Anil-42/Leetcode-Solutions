class LFUCache {
    class Node{
        int key,value,freq;
        Node next,prev;
        Node(int key, int value, int freq){
            this.key=key;
            this.value=value;
            this.freq=freq;
        }
    }
    class DoublyLinkedList{
        Node head;
        Node tail;
        int size;
        DoublyLinkedList(){
            head=new Node(0,0,0);
            tail=new Node(0,0,0);
            head.next=tail;
            tail.prev=head;
            size=0;
        }

        void addFirst(Node node){
            node.next=head.next;
            head.next.prev=node;
            node.prev=head;
            head.next=node;
            size++;
        }      
        void remove(Node node){
            node.prev.next=node.next;
            node.next.prev=node.prev;
            size--;
        }
        Node removeLast(){
            Node l = tail.prev;
            remove(l);
            return l;
        }

    }
    int capacity;
    int minfreq;
    HashMap<Integer, Node> kmp;
    HashMap<Integer, DoublyLinkedList> fmp;
    public LFUCache(int capacity) {
        this.capacity=capacity;
        minfreq=1;
        kmp=new HashMap<>();
        fmp=new HashMap<>();
    }
    
    public int get(int key) {
        if(!kmp.containsKey(key)){
            return -1;
        }
        Node t = kmp.get(key);
        updateFreq(t);
        return t.value;
    }
    
    public void put(int key, int value) {
        if(kmp.containsKey(key)){
            Node node = kmp.get(key);
            node.value=value;
            updateFreq(node);
            return;
        }
        if(kmp.size()==capacity){
            DoublyLinkedList ll = fmp.get(minfreq);
            Node e = ll.removeLast();
            kmp.remove(e.key);
        }

        Node node = new Node(key,value,1);
        minfreq=1;
        kmp.put(key,node);
        if(!fmp.containsKey(minfreq)){
            DoublyLinkedList ll = new DoublyLinkedList();
            ll.addFirst(node);
            fmp.put(minfreq,ll);
        }
        else{
            DoublyLinkedList ll = fmp.get(minfreq);
            ll.addFirst(node);
        }
    }

    void updateFreq(Node node){
        DoublyLinkedList ll = fmp.get(node.freq);
        ll.remove(node);    

        if(node.freq==minfreq && ll.size==0){
            minfreq++;
        }
        node.freq++;
        if(!fmp.containsKey(node.freq)){
            DoublyLinkedList nn = new DoublyLinkedList();
            nn.addFirst(node);
            fmp.put(node.freq,nn);
        }
        else{
            DoublyLinkedList n = fmp.get(node.freq);
            n.addFirst(node);
        }
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */