# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:

        curr_node_list_1 = list1
        curr_node_list_2 = list2

        response_head = ListNode(None)

        curr_response_node = response_head

        while curr_node_list_1 and curr_node_list_2:

            if curr_node_list_1.val <= curr_node_list_2.val:
                curr_response_node.next = curr_node_list_1
                curr_response_node = curr_response_node.next
                curr_node_list_1 = curr_node_list_1.next
            else:
                curr_response_node.next = curr_node_list_2
                curr_response_node = curr_response_node.next
                curr_node_list_2 = curr_node_list_2.next

        if not curr_node_list_1 and curr_node_list_2:
            curr_response_node.next = curr_node_list_2
        elif not curr_node_list_2 and curr_node_list_1:
            curr_response_node.next = curr_node_list_1

        return response_head.next

            
        