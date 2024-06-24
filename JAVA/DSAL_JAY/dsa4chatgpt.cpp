#include<iostream>
using namespace std;

class node 
{
public:
    int data;
    node* left;
    node* right;

    node()
    {
        data = 0;
        left = NULL;
        right = NULL;
    }
    node(int key)
    {
        data = key;
        left = NULL;
        right = NULL;
    }
    friend class bst;
};

class bst
{
private:
    node * root;

public:
    bst()
    {
        root = NULL;
    }
    
    node* getRoot()
    {
        return root;
    }
    

    node * smallest(node * root)
    {
        node * temp = root;
        if (root == NULL)
        {
            return NULL;
        }
        else 
        {
            while(temp->left != NULL)
            {
                temp = temp->left;
            }
            return temp;
        }
    }

    node * largest(node * root)
    {
        node * temp = root;
        if (root == NULL)
        {
            return NULL;
        }
        else 
        {
            while(temp->right != NULL)
            {
                temp = temp->right;
            }
            return temp;
        }
    }

    node * insert(node * root, int key)
    {
        if (root == NULL)
        {
            node * pNew = new node(key);
            return pNew;
        }
        else 
        {
            if (key < root->data)
            {
                root->left = insert(root->left, key);
            }   
            else if (key > root->data)
            {
                root->right = insert(root->right, key);
            }
            else 
            {
                cout << "Cannot add as key is a duplicate value " << endl;
            }
            return root;
        }
    }

    void insert(int key)
    {
        root = insert(root, key);
    }

    void display()
    {
        int ch;
        cout << "How do you want to display the tree :" << endl;
        cout << "1. Preorder" << endl;
        cout << "2. Inorder " << endl;
        cout << "3. Postorder" << endl;
        cin >> ch;

        switch(ch)
        {
            case 1:
                preorder(root);
                break;
            case 2:
                inorder(root);
                break;
            case 3:
                postorder(root);
                break;
            default:
                cout << "Invalid choice" << endl;
        }
    }

    void preorder(node * root)
    {
        if (root != NULL)
        {
            cout << root->data << " ";
            preorder(root->left);
            preorder(root->right);
        }
    }

    void inorder(node * root)
    {
        if (root != NULL)
        {
            inorder(root->left);
            cout << root->data << " ";
            inorder(root->right);
        }
    }

    void postorder(node * root)
    {
        if (root != NULL)
        {
            postorder(root->left);
            postorder(root->right);
            cout << root->data << " ";
        }
    }

    node * search(node * root, int key)
    {
        if (root == NULL || root->data == key)
        {
            return root;
        }

        if (root->data < key)
        {
            return search(root->right, key);
        }

        return search(root->left, key);
    }
};

int main(){
    bst t;
    while(1)
    {
        int ch;
        cout << "\n1: Insert\n2: Display\n3: Search\n4: Smallest value\n5: Largest value\n6: Exit" << endl;
        cout << "Enter your choice: ";
        cin >> ch;

        switch(ch)
        {
            case 1:
                int num;
                cout << "How many values do you want to insert: ";
                cin >> num;
                for(int i = 0; i < num; i++)
                {
                    int rkey;
                    cout << "Enter the value to be inserted: ";
                    cin >> rkey;
                    t.insert(rkey);
                }
                break;

            case 2:
                cout << "This is the tree: ";
                t.display();
                cout << endl;
                break;

            case 3:
                int searchKey;
                cout << "Enter the value to search: ";
                cin >> searchKey;
                if (t.search(t.getRoot(), searchKey))
                {
                    cout << searchKey << " is found in the tree" << endl;
                }
                else
                {
                    cout << searchKey << " is not found in the tree" << endl;
                }
                break;

            case 4:
                if (t.smallest(t.getRoot()))
                {
                    cout << "Smallest value in the tree: " << t.smallest(t.getRoot())->data << endl;
                }
                else
                {
                    cout << "Tree is empty" << endl;
                }
                break;

            case 5:
                if (t.largest(t.getRoot()))
                {
                    cout << "Largest value in the tree: " << t.largest(t.getRoot())->data << endl;
                }
                else
                {
                    cout << "Tree is empty" << endl;
                }
                break;

            case 6:
                cout << "Exiting program" << endl;
                exit(0);

            default:
                cout << "Invalid choice" << endl;
        }
    }
    return 0;
}
