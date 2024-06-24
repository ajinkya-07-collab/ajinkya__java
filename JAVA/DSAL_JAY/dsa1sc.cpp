#include<iostream>
#include<iomanip>
using namespace std;
class client
{
	private:
		string name;
		long long tel_number;
	public:
		client()
		{
			name="N";
			tel_number=-1;
		}
		void read()
		{
			cout<<"\nEnter the name of client: ";
			cin>>name;
			cout<<"\nEnter the telephone number of client: ";
			cin>>tel_number;
		}
		void display()
		{
			cout<<setw(5)<<name<<" "<<tel_number;
			
		}
		friend class node;
		friend class hashingSC;
};//client
class node
{
	private:
		client c;
		node *next;
	public:
		node()
		{
			next=NULL;
		}
		friend class hashingSC;
		
};//node
class hashingSC
{
	private:
		node hashtable[10];
	public:
		int hashfun(long long key)
		{
			int index;
			index=key%10;
			return index;#include<iostream>
#include<iomanip>
using namespace std;
class client
{
	private:
		string name;
		long long tel_number;
	public:
		client()
		{
			name="N";
			tel_number=-1;
		}
		void read()
		{
			cout<<"\nEnter the name of client: ";
			cin>>name;
			cout<<"\nEnter the telephone number of client: ";
			cin>>tel_number;
		}
		void display()
		{
			cout<<setw(5)<<name<<" "<<tel_number;
			
		}
		friend class node;
		friend class hashingSC;
};//client
class node
{
	private:
		client c;
		node *next;
	public:
		node()
		{
			next=NULL;
		}
		friend class hashingSC;
		
};//node
class hashingSC
{
	private:
		node hashtable[10];
	public:
		int hashfun(long long key)
		{
			int index;
			index=key%10;
			return index;
		}
		void insert(client c)
		{
			int index;
			index=hashfun(c.tel_number);
			if(hashtable[index].c.tel_number==-1)
			{
				hashtable[index].c=c;
			}
			else
			{
				cout<<"\nCollision Occured....";
				node *pnew;
				pnew=new node();
				pnew->c=c;
				pnew->next=hashtable[index].next;
				hashtable[index].next=pnew;
			
			}
				cout<<"\nInfo inserted....\n";
			
		}
		void display1()
		{
		    cout<<"\nHashTable :";
			cout<<"\nindex"<<" "<<"Name"<<" "<<"Telephone number\n";
			for(int i=0; i<10;i++)
			{
				cout<<i;
				hashtable[i].c.display();
				node *start;
				start=hashtable[i].next;
				while(start!=NULL)
				{
					cout<<" ";
					start->c.display();
					cout<<" ";
					start=start->next;
				}
				cout<<"\n";
	    	}
		}
};
int main()
{
	client c;
	hashingSC h;
	while(1)
	{
		int choice;
	    cout<<"\n1.Read client info";
		cout<<"\n2.insert client info";
		cout<<"\n3.display client info";
		cout<<"\nEnter your choice: ";
		cin>>choice;
		switch(choice)
		{
			case 1: c.read();
			        break;
			case 2: h.insert(c);
			        break;
		    case 3: h.display1();
		            break;
		    default: return 0;
		}
	}
}
#include<iostream>
#include<iomanip>
using namespace std;
class client
{
	private:
		string name;
		long long tel_number;
	public:
		client()
		{
			name="N";
			tel_number=-1;
		}
		void read()
		{
			cout<<"\nEnter the name of client: ";
			cin>>name;
			cout<<"\nEnter the telephone number of client: ";
			cin>>tel_number;
		}
		void display()
		{
			cout<<setw(5)<<name<<" "<<tel_number;
			
		}
		friend class node;
		friend class hashingSC;
};//client
class node
{
	private:
		client c;
		node *next;
	public:
		node()
		{
			next=NULL;
		}
		friend class hashingSC;
		
};//node
class hashingSC
{
	private:
		node hashtable[10];
	public:
		int hashfun(long long key)
		{
			int index;
			index=key%10;
			return index;
		}
		void insert(client c)
		{
			int index;
			index=hashfun(c.tel_number);
			if(hashtable[index].c.tel_number==-1)
			{
				hashtable[index].c=c;
			}
			else
			{
				cout<<"\nCollision Occured....";
				node *pnew;
				pnew=new node();
				pnew->c=c;
				pnew->next=hashtable[index].next;
				hashtable[index].next=pnew;
			
			}
				cout<<"\nInfo inserted....\n";
			
		}
		void display1()
		{
		    cout<<"\nHashTable :";
			cout<<"\nindex"<<" "<<"Name"<<" "<<"Telephone number\n";
			for(int i=0; i<10;i++)
			{
				cout<<i;
				hashtable[i].c.display();
				node *start;
				start=hashtable[i].next;
				while(start!=NULL)
				{
					cout<<" ";
					start->c.display();
					cout<<" ";
					start=start->next;
				}
				cout<<"\n";
	    	}
		}
};
int main()
{
	client c;
	hashingSC h;
	while(1)
	{
		int choice;
	    cout<<"\n1.Read client info";
		cout<<"\n2.insert client info";
		cout<<"\n3.display client info";
		cout<<"\nEnter your choice: ";
		cin>>choice;
		switch(choice)
		{
			case 1: c.read();
			        break;
			case 2: h.insert(c);
			        break;
		    case 3: h.display1();
		            break;
		    default: return 0;
		}
	}
}

		}
		void insert(client c)
		{
			int index;
			index=hashfun(c.tel_number);
			if(hashtable[index].c.tel_number==-1)
			{
				hashtable[index].c=c;
			}
			else
			{
				cout<<"\nCollision Occured....";
				node *pnew;
				pnew=new node();
				pnew->c=c;
				pnew->next=hashtable[index].next;
				hashtable[index].next=pnew;
			
			}
				cout<<"\nInfo inserted....\n";
			
		}
		void display1()
		{
		    cout<<"\nHashTable :";
			cout<<"\nindex"<<" "<<"Name"<<" "<<"Telephone number\n";
			for(int i=0; i<10;i++)
			{
				cout<<i;
				hashtable[i].c.display();
				node *start;
				start=hashtable[i].next;
				while(start!=NULL)
				{
					cout<<" ";
					start->c.display();
					cout<<" ";
					start=start->next;
				}
				cout<<"\n";
	    	}
		}
};
int main()
{
	client c;
	hashingSC h;
	while(1)
	{
		int choice;
	    cout<<"\n1.Read client info";
		cout<<"\n2.insert client info";
		cout<<"\n3.display client info";
		cout<<"\nEnter your choice: ";
		cin>>choice;
		switch(choice)
		{
			case 1: c.read();
			        break;
			case 2: h.insert(c);
			        break;
		    case 3: h.display1();
		            break;
		    default: return 0;
		}
	}
}
