



#include<iostream>
using namespace std;
const int MAX = 10;

class node
{
    int data;
    node *lchild;
    node *rchild;

public:
    node(int a)
    {
        this->data = a;
        lchild = NULL;
        rchild = NULL;
    }
    friend class obst;
};

class obst
{
public:
    int N;
    int a[MAX];
    float q[MAX], p[MAX], W[MAX][MAX], C[MAX][MAX];
    int r[MAX][MAX];
    node *root;

    obst(int n = 0)
    {
        root = NULL;
        N = n + 1;
        for (int i = 0; i < N; i++)
        {
            a[i] = 0;
            q[i] = 0;
            p[i] = 0;
            for (int j = 0; j < N; j++)
            {
                W[i][j] = 0;
                C[i][j] = 0;
                r[i][j] = 0;
            }
        }
    }

    void read()
    {
        cout << "Enter value(for a):";
        for (int i = 0; i < N; i++)
        {
            cin >> a[i];
        }

        cout << "Enter success probabilities:";
        for (int i = 0; i < N; i++)
        {
            cin >> p[i];
        }

        cout << "Enter failure probabilities:";
        for (int i = 0; i < N; i++)
        {
            cin >> q[i];
        }
    }

    void const_obst()
    {

        for (int i = 0; i < N; i++) //first row
        {
            W[i][i] = q[i];
            C[i][i] = 0;
            r[i][i] = 0;
        }

        for (int i = 0; i < N; i++) //second row
        {
            W[i][i + 1] = W[i][i] + p[i + 1] + q[i + 1];
            C[i][i + 1] = W[i][i + 1];
            r[i][i + 1] = i + 1;
        }
        int i;
        for (int m = 2; m < N; m++)
        {
            for (int i = 0; i < N - m; i++)
            {
                int j = i + m;
                W[i][j] = W[i][j - 1] + p[j] + q[j];
                int min_k = i + 1;
                int min_cost = C[i][min_k - 1] + C[min_k][j];
                for (int k = i + 1; k <= j; k++)
                {
                    int new_cost = C[i][k - 1] + C[k][j];
                    if (new_cost < min_cost)
                    {
                        min_cost = new_cost;
                        min_k = k;
                    }
                }
                C[i][j] = min_cost + W[i][j];
                r[i][j] = min_k;
            }
        }
    }

    node *build_tree(int i, int j)
    {
        int index, key;
        node *pnew;

        if (r[i][j] == 0)
            return nullptr;
        else
        {
            index = r[i][j];
            key = a[index];
            pnew = new node(key);
            pnew->lchild = build_tree(i, r[i][j] - 1);
            pnew->rchild = build_tree(r[i][j], j);
            return pnew;
        }
    }

    void build_obst()
    {
        if (root == nullptr)
        {
            root = build_tree(0, N - 1);
        }
    }

    void inorder(node *root)
    {
        if (root != nullptr)
        {
            inorder(root->lchild);
            cout << root->data << " ";
            inorder(root->rchild);
        }
    }
};

int main()
{
    int n;
    cout << "Enter number of keys : ";
    cin >> n;
    obst o(n);
    o.read();
    o.const_obst();
    o.build_obst();
    o.inorder(o.root);
    return 0;
}
