

#include <iostream>
#include <iomanip>
#include <string>
using namespace std;

class client
{
private:
    string name;
    long long tel_number;

public:
    client()
    {
        name = "N";
        tel_number = -1;
    }

    void read()
    {
        cout << "Enter Client's Name : ";
        cin >> name;
        cout << "Enter Client's number : ";
        cin >> tel_number;
    }

    void display()
    {
        cout << setw(15) << name << "  " << tel_number << endl;
    }

    // Getter for telephone number
    long long getTelNumber() const {
        return tel_number;
    }

    friend class hashing_LP;
};

class hashing_LP
{
private:
    client hashtable[10];

public:
    int hashfun(long long key)
    {
        return key % 10;
    }

    void insert(client c)
    {
        int index = hashfun(c.getTelNumber());

        if (hashtable[index].tel_number == -1)
        {
            hashtable[index] = c;
        }
        else
        {
            cout << "Collision Occurred" << endl;
            // Linear probing
            for (int probe = 1; probe < 10; probe++)
            {
                int newIndex = (index + probe) % 10;
                if (hashtable[newIndex].tel_number == -1)
                {
                    hashtable[newIndex] = c;
                    cout << "Inserted at index " << newIndex << endl;
                    return;
                }
            }
            cout << "Hashtable is full!" << endl;
        }
    }

    void display()
    {
        cout << "Hashtable" << endl;
        cout << setw(5) << "Index" << setw(15) << "Name" << setw(20) << "Telephone Number" << endl;

        for (int i = 0; i < 10; i++)
        {
            cout << setw(5) << i;
            hashtable[i].display();
        }
    }
};

int main()
{
    hashing_LP h;

    // Insert some clients
    client c1, c2, c3;
    c1.read();
    c2.read();
    c3.read();

    h.insert(c1);
    h.insert(c2);
    h.insert(c3);

    // Display the hashtable
    h.display();

    return 0;
}
