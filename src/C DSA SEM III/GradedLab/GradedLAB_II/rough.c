struct Node {
    int data;
    struct Node *next;
    struct Node *prev;
};
void insertAtFront(struct Node **head,int data){
    struct Node* newNode = malloc(sizeof(struct Node));
    if(newNode==NULL){
        return;
    }
    newNode->data=data;
    newNode->prev=NULL;
    newNode->next=*head;
    if(*head!=NULL){  //check if head is not null, then set its prev to newNode
        (*head)->prev=newNode;
    }
    (*head)=newNode;
}
//create a newnode and check if its null->then return 0;
//set data, prev as null and next as head
//check if head is not null, then set head's prev = newNode
//move head to newNode


int insertAfter(struct Node *head, int key, int data){
    struct Node *temp=head;

    while(temp!=NULL && temp->data==key){
        temp=temp->next;
    }
    if(temp==NULL) return 0;
    struct Node *newNode = malloc(sizeof(struct Node));
    if(newNode==NULL) return -1;

    newNode->data=data;
    newNode->next=temp->next;
    newNode-prev=temp;

    if(temp->next!=NULL){ //check if next node of temp is not null. and if not null then set its prev as newNode
        temp->next->prev=newNode;
    }
    temp->next=newNode;
    return 1;
}
//create and store head in temp
//while loop iteration till temp is not null and data matches key
//check if temp is null then return 0;
//create newNode and check if its null then return -1;
//set newnode's data next= temp's next,  prev as temp;
//check if temp's next is not null then temp's next's prev as newnode
//connect temp's next to newnode



void insertAtRear(struct Node **head,int data){
    struct Node *temp=*head;
    struct Node *newNode=malloc(sizeof(struct Node));
    if(newNode==NULL) return;
    newNode->data=data;
    newNode->next=NULL;

    if(*head==NULL){  //in case of empty list
        newNode->prev=NULL;
        *head=newNode;
        return;
    }

    while(temp->next!=NULL){ //traverse to last node
        temp = temp->next;
    }
    temp->next=newNode;
    newNode->prev=temp;
}

int deleteAtFirst(struct Node **head){
    if(*head==NULL) return 0;
    struct Node *temp= *head;
    int val=temp->data;
    *head=temp->next;
    if(*head!=NULL){
        (*head)->prev=NULL;
    }
    free(temp);
    return val;
}

int deleteAtRear(struct Node **head){
    if(*head==NULL) return -1;
    struct Node *temp = *head;
    if(temp->next==NULL){ //only one node
        int val =temp->data;
        free(temp);
        *head=NULL;
        return val;
    }

    //traverse to last node
    while(temp->next!=NULL){
        temp=temp->next;
    }
    int val=temp->data;
    temp->prev->next=NULL;
    free(temp);
    return val;

}

int deleteByValueI(struct Node **head,int key){
    struct Node* temp = *head;
    while(temp!=NULL && temp->data=key){
        temp=temp->next;
    }
    if(temp==NULL) return -1;

    if(temp->prev==NULL){ //if key is in the first node
        (*head)=temp->next;
        if(*head!=NULL){ //if the next node to temp, i.e head is not null then set its prev to null
            (*head)->prev=NULL;
            free(temp);
            return 1;
        }
    } 
    else{
        temp->prev->next=temp->next;
        if(temp->next!=NULL){
            temp->next->prev=temp->prev;
        }
    }
    free(temp);
    return 1;
}
