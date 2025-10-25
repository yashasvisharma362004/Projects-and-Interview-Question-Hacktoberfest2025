class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        int carry = 0;
        int sum = 0;
       while(temp1 != null && temp2 != null){
            sum = temp1.val+temp2.val+carry;
            carry = sum/10;
            dummy.next = new ListNode(sum%10);
            temp1 = temp1.next;
            temp2 = temp2.next;
            dummy = dummy.next;
       }
       while(temp1 != null){
        sum = temp1.val+carry;
        carry = sum/10;
        dummy.next = new ListNode(sum%10);
        temp1 = temp1.next;
        dummy = dummy.next;
       }
        while(temp2 != null){
        sum = temp2.val+carry;
        carry = sum/10;
        dummy.next = new ListNode(sum%10);
        temp2 = temp2.next;
        dummy = dummy.next;
       }
       if(carry>0){
        dummy.next = new ListNode(carry);
       }
       return curr.next;
    }
}
 
