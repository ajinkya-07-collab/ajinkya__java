#include <iostream>
using namespace std;

class node {
private:
    int data;
    node* next;

public:
    node() {
        data = 0;
        next = NULL;
    }
    friend class hashtab; 
};

class hashtab {
private:
    node hashtable[20];

public:
    hashtab() {
        
    }
    
    void insert(int x);
    void search(int x);
};

int hashl(int x) {
    int address = x % 20;
    return address;
}

void hashtab::insert(int x) {
    int index;
    index = hashl(x);
    if (hashtable[index].data == 0) {
        hashtable[index].data = x;
    }
    else {
        node* pNew = new node();
        pNew->data = x;
        pNew->next = hashtable[index].next;
        hashtable[index].next = pNew;
    }
}

void hashtab::search(int x) {
    int flag = 0; // Initialize flag
    int index;
    index = hashl(x);

    if (hashtable[index].data != 0) {
        if (hashtable[index].data == x) { // Fixed comparison
            flag = 1;
        }
    }
    else {
        node* temp = hashtable[index].next;
        while (temp != NULL) {
            if (temp->data == x) { // Fixed comparison
                flag = 1;
                break; // Break once found
            }
            temp = temp->next;
        }
    }
    if (flag == 1) {
        cout << "Key is Found" << endl; // Corrected the output message
    }
    else {
        cout << "Key is not Found" << endl; // Corrected the output message
    }
}

int main() {
    hashtab table;
    table.insert(5);
    table.insert(25);
    table.search(5); // Should output "Key is Found"
    table.search(25); // Should output "Key is Found"
    table.search(10); // Should output "Key is not Found"
    return 0;
}
