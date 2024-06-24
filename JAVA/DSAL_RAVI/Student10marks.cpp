#include<iostream>
using namespace std;
// min heap
void mininsert(int arr[],int i)
{
    int parent=(i-1)/2;
    int cur=i;
    while(parent>=0 && arr[parent]>arr[cur])
    {
        swap(arr[parent],arr[cur]);
        cur=parent;
        parent=(cur-1)/2;
    }
}
//max heap
void maxinsert(int arr[],int i)
{
    int parent=(i-1)/2;
    int cur=i;
    while(parent>=0 && arr[parent]<arr[cur])
    {
        swap(arr[parent],arr[cur]);
        cur=parent;
        parent=(cur-1)/2;
    }
}
int main()
{	
 	int arr[100],i,n;
  	cout<<"Enter the total number of students= ";
	cin>>n;
  	cout<<"Enter the marks obtained=\n";
	/*for(i=0;i<n;i++)
	{	
		cin>>arr[i];
	}
	cout<<"Marks obtained are:";*/
	for(i=0;i<n;i++)
	{	
		cin>>arr[i];
		cout<<arr[i]<<" ";
	}
	cout<<endl;
  	for(int i=1;i<n;i++)
  	{
  		mininsert(arr,i);
  	}
  	cout<<"minimum marks obtained are:"<<arr[0]<<endl;  
  	for(int i=1;i<n;i++)
  	{
  	  maxinsert(arr,i);
  	}
  	cout<<"Maximum marks obtained are:"<<arr[0]<<endl;
  	return 0;
}
