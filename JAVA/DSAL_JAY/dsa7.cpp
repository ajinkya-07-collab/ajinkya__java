#include<iostream>
using namespace std;

class tree
{
    int a[20][20], l, u, w, i, j, v, e, visited[20];

    public:
    void input();
    void display();
    void minimum();
};

void tree :: input()
{
    cout<<"Enter the no of branches :"<<endl;
    cin>>v;
    for (i=0 ; i<v; i++)
    {
        visited[i]=0;
        for (j=0; j<v; j++)
        {
            a[i][j]=999;
        }
    }
    cout<<"Enter the no of connections :"<<endl;
    cin>>e;
    for (i=0 ; i<e; i++)
    {
        cout<<"Enter the end of the connections :"<<endl;
        cin>>l>>u;
        cout<<"Enter the cost of the company :"<<endl;
        cin>>w;
        a[l-1][u-1]=a[u-1][l-1]=w;
    }
}

void tree :: display()
{
    cout<<"Adjacency Matrix is : ";
    for (i = 0 ; i<v ; i++)
    {
        cout<<endl;
        for (j=0 ; j<v; j++)
        {
            cout<<a[i][j]<<"  ";
        }
        cout<<endl;
    }
}

void tree ::minimum()
{
    int p=0 , q=0, total=0, min;
    visited[0]=1;
    for (int count=0; count<(v-1); count++)
    {
        min=999;
        for( i=0 ; i<v ; i++)
        {
            if (visited[1]==1);
            {
                for(j=0 ; j<v ; j++)
                {
                    if (visited[j] != 1)
                    {
                        if (min > a[i][j])
                        {
                            min = a[i][j];
                            p=i;
                            q=j;
                        }
                    }
                }
            }
        }
        visited[p]=1;
        visited[q]=1;
        total = total + min;
        cout<<"Minimum cost connection is "<<(p+1)<<" -> "<<(q+1)<<"with charge : "<<min<<endl;
    }
    cout<<"The Minimum total cost of connection of all branches is : "<<total<<endl;

}

int main(){
    
    return 0;
}