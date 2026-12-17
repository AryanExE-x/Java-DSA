/**..........EDITABLE REGION START/

void visitPage(struct History* h, const char* name) {
    // 1. Clear forward history by setting size to current position + 1
    h->size = h->current_index + 1;
    
    // 2. Allocate or copy the new page name into the history array
    // (Assuming h->urls is an array of strings/char pointers)
    h->urls[h->size] = strdup(name); 
    
    // 3. Move the current pointer to the newly visited page
    h->current_index = h->size;
    h->size++; // Increment total active size
}

int goBack(struct History* h, int k) {
    // Move back by k steps, but clamp at 0 (the homepage)
    if (h->current_index - k < 0) {
        h->current_index = 0;
    } else {
        h->current_index -= k;
    }
    
    // Return the number of steps actually moved backward
    return h->current_index; 
}

int goForward(struct History* h, int k) {
    // Move forward by k steps, but clamp at the maximum visited page index
    if (h->current_index + k >= h->size) {
        h->current_index = h->size - 1;
    } else {
        h->current_index += k;
    }
    
    // Return the number of steps actually moved forward
    return h->current_index;
}