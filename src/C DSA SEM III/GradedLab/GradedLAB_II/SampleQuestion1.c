struct Node {
    int data;
    struct Node *next;
    struct Node *prev;
};
/* EDITABLE REGION */

void insertFront(struct Node** head, int data) {
    struct Node* newNode = malloc(sizeof(struct Node));

    if (newNode == NULL) {
        return;
    }

    newNode->data = data;
    newNode->prev = NULL;
    newNode->next = *head;

    if (*head != NULL) {
        (*head)->prev = newNode;
    }

    *head = newNode;
}

int insertAfter(struct Node* head, int key, int data) {
    struct Node* temp = head;

    // Find the first node containing key
    while (temp != NULL && temp->data != key) {
        temp = temp->next;
    }

    if (temp == NULL) {
        return 0;
    }

    struct Node* newNode = malloc(sizeof(struct Node));

    if (newNode == NULL) {
        return 0;
    }

    newNode->data = data;
    newNode->prev = temp;
    newNode->next = temp->next;

    // Fix the next node's backward link
    if (temp->next != NULL) {
        temp->next->prev = newNode;
    }

    // Fix the current node's forward link
    temp->next = newNode;
    return 1;
}


void insertRear(struct Node** head, int data) {
    struct Node* newNode = malloc(sizeof(struct Node));

    if (newNode == NULL) {
        return;
    }

    newNode->data = data;
    newNode->next = NULL;

    // If list is empty
    if (*head == NULL) {
        newNode->prev = NULL;
        *head = newNode;
        return;
    }

    struct Node* temp = *head;

    // Traverse to the last node
    while (temp->next != NULL) {
        temp = temp->next;
    }

    // Link the new node at the rear
    temp->next = newNode;
    newNode->prev = temp;
}


int deleteFirst(struct Node** head) {
    if (*head == NULL) {
        return -1;
    }

    struct Node* temp = *head;
    int value = temp->data;

    *head = temp->next;

    if (*head != NULL) {
        (*head)->prev = NULL;
    }

    free(temp);

    return value;
}

int deleteLast(struct Node** head) {
    if (*head == NULL) {
        return -1;
    }

    struct Node* temp = *head;

    // Only one node
    if (temp->next == NULL) {
        int value = temp->data;
        free(temp);
        *head = NULL;
        return value;
    }

    // Find the last node
    while (temp->next != NULL) {
        temp = temp->next;
    }

    int value = temp->data;

    temp->prev->next = NULL;

    free(temp);

    return value;
}

int deleteValue(struct Node** head, int key) {
    struct Node* temp = *head;

    // Find the first matching node
    while (temp != NULL && temp->data != key) {
        temp = temp->next;
    }

    if (temp == NULL) { //if key not found ya fir empty ll
        return 0;
    }

    // If deleting the first node
    if (temp->prev == NULL) {
        *head = temp->next;

        if (*head != NULL)
            (*head)->prev = NULL;
            free(temp);
            return 1;
        
    } 
    else {
        temp->prev->next = temp->next;

        if (temp->next != NULL)
            temp->next->prev = temp->prev;
        
    }
    free(temp);
    return 1;
}

void insertAfterPosition(struct Node** head, int pos, int data) {
    if (pos < 1 || *head == NULL) {
        printf("Invalid position\n");
        return;  
    }

    struct Node* temp = *head;

    // Reach the node at the given position
    for (int i = 1; temp != NULL && i < pos; i++) {
        temp = temp->next;
    }

    if (temp == NULL) {
        printf("Invalid position\n");
        return;
    }

    struct Node* newNode = malloc(sizeof(struct Node));

    if (newNode == NULL) {
        return;
    }

    newNode->data = data;

    // Set the new node's links
    newNode->prev = temp;
    newNode->next = temp->next;

    // Update the next node's backward link
    if (temp->next != NULL) {
        temp->next->prev = newNode;
    }

    // Update the current node's forward link
    temp->next = newNode;
}


/* END EDITABLE REGION */


//0 indexing 

void insertAfterPosition(struct Node** head, int pos, int data) {
    if (pos < 0 || *head == NULL) {
        printf("Invalid index\n");
        return;
    }

    struct Node* temp = *head;

    // Reach the node at index pos
    for (int i = 0; temp != NULL && i < pos; i++) {
        temp = temp->next;
    }

    if (temp == NULL) {
        printf("Invalid index\n");
        return;
    }

    struct Node* newNode = malloc(sizeof(struct Node));

    if (newNode == NULL) {
        return;
    }

    newNode->data = data;

    newNode->prev = temp;
    newNode->next = temp->next;

    if (temp->next != NULL) {
        temp->next->prev = newNode;
    }

    temp->next = newNode;
}
