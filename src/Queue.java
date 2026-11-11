public class Queue {//Queue ADT (Abstract Data Type) FIFO - First In First Out
    //enqueue: add a value to the end of the queue              big O(1)
    //dequeue: remove the value from the front of the queue     big O(1) *amertized
    //peek: look at the front of the queue
    //isEmpty: return true if the queue is empty, false otherwise
    //size: return the number of items in the queue

    /** Implementation:
     * Array-Based approach: (Circular Buffer)
     *  keep items in spot but
     *  wrap back around if size>length but start+size=length
     *  when size=length, copy from queue start (wrapping included) and set start back to 0
     *
     * Link-Based approach:
     *  two linked lists; two halves of a list.
     *  front of list=1,2,3,null
     *  end of list=6,5,4,null (reversed order to access last item)
     *  when front runs out, reverse the end list and then make it the front
     *  front of list=null
     *  new front of list=4,5,6,null
     */








}
