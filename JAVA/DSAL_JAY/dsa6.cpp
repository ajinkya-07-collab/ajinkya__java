#include<iostream>
#include<stdlib.h>

using namespace std;

struct node
{
    char vertex;
    node * next;
};

class adjmatlist
{
    int m[10][10], n , i , j;
    char ch;
    char v[20];
    node *head [20];
    node *temp = NULL;

    public:
    adjmatlist()
    {
        for (i = 0 ; i<20 ; i++)
        {
            head[i] = NULL;
        }
    }

    void getgraph();
    void adjlist();

    void displaym();
    void displaya();

};

void adjmatlist :: getgraph()
{
    cout<<"Enter the no of vertices (max 20) :"<<endl;
    cin>>n;
    cout<<"Enter the names of vetrices :"<<endl;
    for (i=0; i<n ; i++) ;
    cin>>v[i];
    for (i=0 ; i<n ; i++)
    {
        for (j = 0 ; j < 20 ; j++)
        {
            cout<<"edge present between "<<v[i]<<"-----"<<v[j]<<"  then press enter y otherwise n"<<endl;
            cin>>ch;
            if (ch =='y')
            {
                m[i][j]=1;
            }
            else if (ch == 'n')
            {
                m[i][j]=0;
            }
            else 
            {
                cout<<"unkown entry";
            }
        }
    }
    adjlist();
}

void adjmatlist :: adjlist()
{
    for ( i=0 ; i<n ; i++)
    {
        node * p = new (struct node);
        p -> next = NULL;
        p -> vertex = v[i];
        head[i] = p;
    }

    for ( i=0 ; i<n ; i++)
    {
        for ( j=0 ; j<n ; j++)
        {
            if (m[i][j]==1)
            {
              node * p = new (struct node);
              p -> next = NULL;
              p -> vertex = v[j];  
              if (head[i] ->next == NULL)
              {
                head[i] -> next = p;
              }
              else 
              {
                temp = head[i];
                while (temp ->next != NULL)
                {
                    temp = temp->next;
                }
                temp ->next = p;
              }
              
            }
        }

    }
}

void adjmatlist :: displaym()
{
    for (i=0 ; i<n ; i++)
    {
        for (j=0 ; j<n ; j++)
        cout<<m[i][j]<<"  ";
    }
}

void adjmatlist :: displaya()
{
    cout<<"Adjacency list is :"<<endl;
    

    for(i=0 ; i<n ; i++)
    {
        if (head[i]==NULL)
        {
            cout<<"Adjaceny is not present : "<<endl;
            break;
        }
        else 
        {
            cout<<head[i]->vertex;
            temp=head[i]->next;
            while (temp != NULL)
            {
                cout<<" -> "<<temp ->vertex;
                temp = temp -> next;
            }
            
        }

    }
}





int main()

{  int m;   
   adjmatlist a;

   while(1)
   {
   cout<<"\n\n enter the choice"<<endl;
   cout<<"\n 1.enter graph"<<endl;
   cout<<"\n 2.display adjacency matrix"<<endl;
   cout<<"\n 3.display adjacency list"<<endl;
   cout<<"\n 4.exit"<<endl;
   cin>>m;
  
        switch(m)
       {              case 1: a.getgraph();
                                    break;
                     case 2: a.displaym();
                                   break;
                          
                           case 3: a.displaya();
                                   break;
                            case 4: exit(0);
                
                            default:  cout<<"\n unknown choice"<<endl;
         }
    }
    
    return 0;
}
