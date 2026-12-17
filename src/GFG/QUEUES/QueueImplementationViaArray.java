package GFG.QUEUES;
//remove f++
//add arr[r++]=val;
//once r reaches size of arr. move r to 0

class CircularQueue{
    private int[] arr;
    private int f; //front-both at 0 intitially
    private int r; //rear-both at 0
    private int size;
    CircularQueue(int capacity) {
        arr = new int[capacity];
    }
    void add(int val){
        if(size==arr.length) {
            System.out.println("Queue is full");
            return;
        }
        arr[r]=val;
        r++;
        if(r==arr.length) r=0;
        size++;
    }
    int remove(){
        if(size==0) {
            System.out.println("Queue is empty");
            return -1;
        }
        int frontVal=arr[f];
        f++;
        if(f==arr.length) f=0;
        size--;
        return frontVal;
    }
    int peek(){
        if(size==0) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[f];
    }
    void display(){
        if(size==0) return;
        if(f>=r){
            for(int i=f;i<arr.length;i++){  //front se end tak
                System.out.print(arr[i] + " ");
            }
            for(int i=0;i<r;i++){  //start se rear tak...complete cycle banega
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        else{
            for(int i=f;i<r;i++){
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }
    
}

public class QueueImplementationViaArray {  //using circular array
    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(5);
        q.add(10);q.add(20);q.add(30);
        System.out.println(q.peek()); q.add(40);
        q.remove();
        q.display();
    }
}   
