struct Node {
    int data;
    struct Node* next;
};

void insertAtFront(struct Node **head,int val){
    struct Node *newNode = malloc(sizeof(struct Node));
    if(newNode==NULL) return -1;

    if(*head==NULL){ //incase of empty linkedlist
        newNode->next=newNode; //set its next to itself
        *head=newNode; //set head as newnode and then return to end
        return;
    }
    struct Node *last=*head;
    while(last->next!=*head){
        last=last->next;
    }
    newNode->next=last->next;
    last->next=newNode;
    *head=newNode;
}

int insertAfter(struct Node *head,int key,int val){
    if(head==NULL) return 0;
    struct Node *temp=head;

    do{
        if(temp->data==key){
            struct Node *newNode = malloc(sizeof(struct Node));
            if(newNode==NULL) return -1;

            newNode->data=val;
            newNode->next=temp->next;
            temp->next=newNode;
            return 1;
        }
        temp=temp->next;
    } while(temp!=head);
    return 0;
}

int deleteFirst(struct Node **head){
    if(*head==NULL) return 0;

    struct Node *temp=*head;
    int val = temp->data;

    if(temp->next==temp){
        free(temp);
        *head=NULL;
        return;
    }

    struct Node *last=*head;
    while(last->next!=*head){
        last=last->next;
    }
    *head=temp->next;
    last->next=*head;
    free(temp);
    return val;
}
int deleteLast(struct Node **head){
    if(*head==NULL) return -1;

    struct Node *temp=*head;

    if(temp->next==temp){
        int val=temp->data;
        free(temp);
        *head=NULL;
        return val;
    }
    struct Node *prev=NULL;
    while(temp->next!=*head){
        prev=temp;  //node before temp .
        temp=temp->next;
    }
    int val=temp->data;
    prev->next=*head;
    free(temp);
    return val;
}

void print(struct Node *head){
    if (head==NULL) return;

    struct Node *temp=head;
    do{
        printf("%d -> ", temp->data);
        temp=temp->next;
    }while(temp!=head);
    printf("(back to head)\n");
}