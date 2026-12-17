/* =====================================================================
   CSD2001 — Sample Question 1

   INSTRUCTIONS FOR STUDENTS:
   Fill in the function marked "TODO — YOUR CODE HERE".
   Do NOT change any other part of this file (struct definition, helper
   functions, or main()) — the test harness depends on them.

   mergeSorted(l1, l2): 
       Merge two already-sorted singly linked lists into a single sorted
       list. You must REUSE the existing nodes (no new malloc calls) and
       run in O(m + n) time, O(1) extra space.
   ===================================================================== */

#include <stdio.h>
#include <stdlib.h>

struct Node {
    int data;
    struct Node* next;
};

/* ---------- Helper functions (already implemented — do not modify) ---------- */

struct Node* createNode(int data) {
    struct Node* n = (struct Node*) malloc(sizeof(struct Node));
    if (n == NULL) {
        printf("Memory allocation failed.\n");
        exit(1);
    }
    n->data = data;
    n->next = NULL;
    return n;
}

/* Builds a linked list from an array and returns its head. */
struct Node* buildList(int arr[], int size) {
    if (size == 0) return NULL;
    struct Node* head = createNode(arr[0]);
    struct Node* tail = head;
    for (int i = 1; i < size; i++) {
        tail->next = createNode(arr[i]);
        tail = tail->next;
    }
    return head;
}

void printList(struct Node* head) {
    struct Node* temp = head;
    while (temp != NULL) {
        printf("%d", temp->data);
        if (temp->next != NULL) printf(" -> ");
        temp = temp->next;
    }
    printf(" -> NULL\n");
}

void freeList(struct Node* head) {
    struct Node* temp;
    while (head != NULL) {
        temp = head;
        head = head->next;
        free(temp);
    }
}

/* ---------- FUNCTION: mergeSorted ---------- */
/* Merge two sorted lists l1 and l2 into one sorted list. Reuse nodes.
   Return the head of the merged list.                                    */
struct Node* mergeSorted(struct Node* l1, struct Node* l2) {
    /* --- Edge cases (already handled for you) --- */
    if (l1 == NULL) return l2;
    if (l2 == NULL) return l1;
//TODO IMPLEMENT THE CODE
 struct Node head;
 struct Node *tail;
 tail=&head;

 while(l1!=NULL && l2!=NULL){
    if(l1->data<=l2->data){
        tail->next=l1;
        l1=l1->next;
    }
    else{
        tail->next=l2;
        l2=l2->next;
    }
    tail=tail->next;
 }
 if(l1!=NULL){
    tail->next=l1;
 }
 else{
    tail->next=l2;
 }
 return head.next;
}
//TODO till here
/* ---------- Test harness (do not modify) ---------- */

int checkList(struct Node* head, int expected[], int expSize) {
    struct Node* temp = head;
    int i = 0;
    while (temp != NULL && i < expSize) {
        if (temp->data != expected[i]) return 0;
        temp = temp->next;
        i++;
    }
    return (temp == NULL && i == expSize);
}

void runMergeTest(int name, int a[], int asz, int b[], int bsz,
                   int expected[], int expSize) {
    struct Node* l1 = buildList(a, asz);
    struct Node* l2 = buildList(b, bsz);
    struct Node* result = mergeSorted(l1, l2);

    printf("Test %d:\n  Result: ", name);
    printList(result);
    printf("  %s\n\n", checkList(result, expected, expSize) ? "PASS" : "FAIL");

    freeList(result);
}

int main() {
    printf("========== mergeSorted() tests ==========\n\n");

    int a1[] = {1, 3, 5};
    int b1[] = {2, 4, 6};
    int exp1[] = {1, 2, 3, 4, 5, 6};
    runMergeTest(1, a1, 3, b1, 3, exp1, 6);

    int a2[] = {1, 2, 3};
    int b2[1] = {0};
    int exp2[] = {1, 2, 3};
    runMergeTest(2, a2, 3, b2, 0, exp2, 3);

    int a3[1] = {0};
    int b3[1] = {0};
    int exp3[1] = {0};
    runMergeTest(3, a3, 0, b3, 0, exp3, 0);

    int a4[] = {5, 10, 15, 20};
    int b4[] = {1, 2, 3};
    int exp4[] = {1, 2, 3, 5, 10, 15, 20};
    runMergeTest(4, a4, 4, b4, 3, exp4, 7);

    int a5[] = {2, 2, 4};
    int b5[] = {2, 3, 3};
    int exp5[] = {2, 2, 2, 3, 3, 4};
    runMergeTest(5, a5, 3, b5, 3, exp5, 6);

    return 0;
}
