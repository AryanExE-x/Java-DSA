/* =====================================================================
   CSD2001 — Sample Question 2

   INSTRUCTIONS FOR STUDENTS:
   Fill in the function marked "TODO — YOUR CODE HERE".
   Do NOT change any other part of this file (struct definition, helper
   functions, or main()) — the test harness depends on them.

   hasCycle(head):
       Return 1 if the list contains a cycle, 0 otherwise.
       You can use Floyd's slow/fast pointer technique — O(n) time,
       O(1) EXTRA space (no visited-set / hash table allowed).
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

/* Makes the list cyclic by pointing the last node's `next` back at the
   node located at index `pos` (0-indexed). Pass pos = -1 for no cycle. */
struct Node* makeCyclic(struct Node* head, int pos) {
    if (head == NULL || pos < 0) return head;

    struct Node* target = head;
    for (int i = 0; i < pos; i++) target = target->next;

    struct Node* tail = head;
    while (tail->next != NULL) tail = tail->next;

    tail->next = target;
    return head;
}

/* Safe free that works even if the list is (or was made) cyclic.
   Detects a cycle with Floyd's algorithm, finds its start point, cuts
   the link there, then frees normally. */
void freeList(struct Node* head) {
    if (head == NULL) return;

    struct Node* slow = head;
    struct Node* fast = head;
    struct Node* meetNode = NULL;

    while (fast != NULL && fast->next != NULL) {
        slow = slow->next;
        fast = fast->next->next;
        if (slow == fast) { meetNode = slow; break; }
    }

    if (meetNode != NULL) {
        struct Node* p1 = head;
        struct Node* p2 = meetNode;
        while (p1 != p2) { p1 = p1->next; p2 = p2->next; }
        struct Node* temp = p1;
        while (temp->next != p1) temp = temp->next;
        temp->next = NULL;
    }

    struct Node* curr = head;
    while (curr != NULL) {
        struct Node* next = curr->next;
        free(curr);
        curr = next;
    }
}

/* ---------- FUNCTION: hasCycle ---------- */
/* Return 1 if the list has a cycle, 0 if it terminates in NULL.
   Must use Floyd's slow/fast pointer technique — O(n) time, O(1) space. */
int hasCycle(struct Node* head) {
    /* --- Edge cases (already handled for you) --- */
    if (head == NULL || head->next == NULL) return 0;

    struct Node* slow = head;
    struct Node* fast = head;

    //TODO FROM HERE
    while (fast != NULL && fast->next != NULL) {
        slow = slow->next;
        fast = fast->next->next;
        if (slow == fast) return 1;
    }

    return 0;
}
//TODO TILL HERE
/* ---------- Test harness (do not modify) ---------- */

void runCycleTest(int name, int arr[], int size, int cyclePos, int expected) {
    struct Node* head = buildList(arr, size);
    head = makeCyclic(head, cyclePos);

    int result = hasCycle(head);

    printf("Test %d: cyclePos=%d -> hasCycle() = %d | Expected: %d | %s\n",
           name, cyclePos, result, expected,
           (result == expected) ? "PASS" : "FAIL");

    freeList(head);   /* safe even if the list is cyclic */
}

int main() {
    printf("========== hasCycle() tests ==========\n\n");

    int c1[] = {1, 2, 3, 4, 5};
    runCycleTest(1, c1, 5, -1, 0);          /* no cycle */

    int c2[] = {1, 2, 3, 4, 5};
    runCycleTest(2, c2, 5, 0, 1);           /* cycle back to head */

    int c3[] = {1, 2, 3, 4, 5};
    runCycleTest(3, c3, 5, 2, 1);           /* cycle into the middle */

    int c4[] = {10};
    runCycleTest(4, c4, 1, -1, 0);          /* single node, no cycle */

    int c5[] = {10};
    runCycleTest(5, c5, 1, 0, 1);           /* single node points to itself */

    int c6[1] = {0};
    runCycleTest(6, c6, 0, -1, 0);          /* empty list */

    return 0;
}
