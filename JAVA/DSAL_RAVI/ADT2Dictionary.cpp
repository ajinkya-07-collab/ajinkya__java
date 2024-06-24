#include <iostream>
#include <list>
#include <vector>
using namespace std;

// Define a structure for key-value pair
struct KeyValuePair {
    int key;
    int value;
};

// Define a class for the Dictionary ADT
class Dictionary {
private:
    // Size of the hash table
    static const int TABLE_SIZE = 10;
    // Array of lists to store key-value pairs
    list<KeyValuePair> table[TABLE_SIZE];

    // Hash function to determine the index in the hash table
    int hashFunction(int key) {
        return key % TABLE_SIZE;
    }

public:
    // Function to insert a key-value pair into the dictionary
    void insert(int key, int value) {
        int index = hashFunction(key);
        // Check if key already exists, if yes, update the value
        for (auto& pair : table[index]) {
            if (pair.key == key) {
                pair.value = value;
                return;
            }
        }
        // If key doesn't exist, add it to the list
        table[index].push_back({key, value});
    }

    // Function to find the value corresponding to a given key
    int find(int key) {
        int index = hashFunction(key);
        // Search for the key in the list at the calculated index
        for (auto& pair : table[index]) {
            if (pair.key == key) {
                return pair.value;
            }
        }
        // If key not found, return a default value (you can choose appropriate handling)
        return -1; // Assuming -1 as default value
    }

    // Function to delete a key-value pair from the dictionary
    void remove(int key) {
        int index = hashFunction(key);
        // Search for the key in the list at the calculated index
        for (auto it = table[index].begin(); it != table[index].end(); ++it) {
            if (it->key == key) {
                table[index].erase(it);
                return;
            }
        }
    }
};

int main() {
    Dictionary dict;

    int key, value, choice;

    do {
        cout << "Menu:\n";
        cout << "1. Insert key-value pair\n";
        cout << "2. Find value for key\n";
        cout << "3. Remove key-value pair\n";
        cout << "4. Exit\n";
        cout << "Enter your choice: ";
        cin >> choice;

        switch (choice) {
            case 1:
                cout << "Enter key: ";
                cin >> key;
                cout << "Enter value: ";
                cin >> value;
                dict.insert(key, value);
                break;
            case 2:
                cout << "Enter key to find: ";
                cin >> key;
                cout << "Value for key " << key << ": " << dict.find(key) << endl;
                break;
            case 3:
                cout << "Enter key to remove: ";
                cin >> key;
                dict.remove(key);
                cout << "Key-value pair removed.\n";
                break;
            case 4:
                cout << "Exiting...\n";
                break;
            default:
                cout << "Invalid choice\n";
        }
    } while (choice != 4);

    return 0;
}
