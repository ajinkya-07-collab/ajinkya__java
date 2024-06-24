#include <iostream>
#include <iomanip>
using namespace std;

#define size 13

class linear_probing {
    int hash[size], flag[size];

public:
    linear_probing() {
        int i;
        for (i = 0; i < size; i++) {
            flag[i] = 0;
        }
    }

    void insert(int x) {
        int i, loc;
        loc = x % size;
        for (i = 0; i < size; i++) {
            if (flag[loc] == 0) {
                hash[loc] = x;
                flag[loc] = 1;
                break;
            }
            else {
                loc = (loc + 1) % size;
            }
        }
    }

    void create() {
        int x, i, n;
        cout << "\nEnter the number of phone numbers to be inserted:\n";
        cin >> n;
        cout << "\nEnter the Phone numbers to be inserted in Hash table ->\n";
        for (i = 0; i < n; i++) {
            cin >> x;
            insert(x);
        }
    }

    int find(int x) {
        int loc = x % size;
        int i;
        for (i = 0; i < size; i++) {
            if (flag[loc] == 1 && hash[loc] == x) {
                return loc;
            }
            else
                loc = (loc + 1) % size;
        }
        return -1;
    }

    void search() {
        int x, loc;
        cout << "\nEnter the phone number to be search:\n";
        cin >> x;
        if ((loc = find(x)) == -1)
            cout << "\nPhone number is not found\n";
        else
            cout << "\nPhone number " << x << " is found at " << loc << "th location\n\n";
    }

    void print() {
        int i;
        cout << "\nHash Table is ->"
             << endl;
        for (i = 0; i < size; i++) {
            cout << "(" << i << ") -> ";
            if (flag[i] == 1) {
                cout << hash[i] << "\n";
            }
            else if (flag[i] == 0)
                cout << "----\n";
        }
    }
};

class quadratic_probing {
    int hash[size], flag[size];

public:
    quadratic_probing() {
        int i;
        for (i = 0; i < size; i++) {
            flag[i] = 0;
        }
    }

    void insert(int x) {
        int i, loc, count = 0;
        loc = x % size;
        for (i = 0; i < size; i++) {
            if (flag[loc] == 0) {
                hash[loc] = x;
                flag[loc] = 1;
                break;
            } else {
                loc = (loc + count * count) % size;
                count++;
            }
        }
    }

    void create() {
        int x, i, n;
        cout << "\nEnter the number of phone numbers to be inserted:\n";
        cin >> n;
        cout << "\nEnter the Phone numbers to be inserted in Hash table ->\n";
        for (i = 0; i < n; i++) {
            cin >> x;
            insert(x);
        }
    }

    int find(int x) {
        int loc = x % size;
        int i, count = 0;
        for (i = 0; i < size; i++) {
            if (flag[loc] == 1 && hash[loc] == x) {
                return loc;
            } else {
                loc = (loc + count * count) % size;
                count++;
            }
        }
        return -1;
    }

    void search() {
        int x, loc;
        cout << "\nEnter the phone number to be searched:\n";
        cin >> x;
        if ((loc = find(x)) == -1)
            cout << "\nPhone number is not found\n";
        else
            cout << "\nPhone number " << x << " is found at " << loc << "th location\n\n";
    }

    void print() {
        int i;
        cout << "\nHash Table is ->"
             << endl;
        for (i = 0; i < size; i++) {
            cout << "(" << i << ") -> ";
            if (flag[i] == 1) {
                cout << hash[i] << "\n";
            } else if (flag[i] == 0)
                cout << "----\n";
        }
    }
};



int main() {
    cout << "----------------- Linear Probing -----------------\n";
    linear_probing lp;
    lp.create();
    lp.print();
    lp.search();
    cout << "----------------- Quadratic Probing -----------------\n";
    quadratic_probing qp;
    qp.create();
    qp.print();
    qp.search();

    return 0;
}
