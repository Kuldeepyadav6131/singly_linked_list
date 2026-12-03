import java.util.Scanner;

public class All_Singly_linked_list 
{
    static class node
    {
        int data;
        node next;
         node(int data)
        {
            this.data=data;
            this.next=null;
        }

    }
    node head=null;
    node create_node()
    {
        System.out.print("enter the data in node=");
        Scanner k=new Scanner(System.in);
        node create;
        create=new node(k.nextInt());
        create.next=null;
        return create;

    }
    void insert_start()
    {
        node k1;
        k1=create_node();

        if(head==null)
        {
             head=k1;
        }
        else
        {
             k1.next=head;
             head=k1;
        }
    }
    void display()
    {
        node temp;
        if(head==null)
            {
                System.out.println("there is no any node to display");
            
            }
        else
            {
                temp=head;
                while(temp!=null)
                {
                    System.out.print(temp.data+"------>");
                    temp=temp.next;

                }
            }
    }
    void insert_end()
    {
        node k1;
        k1=create_node();
        

        if(head==null)
        {
           head=k1; 
        }
        else
        {
            node temp;
            temp=head;
            
            while(temp.next!=null)
            {
               temp=temp.next;

            }
            temp.next=k1;
            k1.next=null;
        }
    }
    void insert_middle()
    {
        node k1,h,temp;
        k1=create_node();
        if(head==null)
        {
            head=k1;

        }
        else
        {
            int d;
            System.out.print("enter the data you want to insert=");
            Scanner k=new Scanner(System.in);
            d=k.nextInt();

        temp=head;
        while (temp.next.data!=d) 
        {
            temp=temp.next;
            
        }
       h= temp.next;
       temp.next=k1;
       k1.next=h;
            

        }
    }
    void delete_start()
    {
        if(head==null)
        {
            System.out.println("there is no any node to delete");
        }
        else
        {
            node temp;
            temp=head.next;
            head=temp;
        }
    }
    void delete_end()
    {
        node temp,h;
        if(head==null)
        {
            System.out.println("there is no any node to delete");
        }
        else
        {
            temp=head;
            while(temp.next.next!=null)
            {
                temp=temp.next;
            }
            h=temp.next;
            temp.next=null;
        }
    }
    void delete_middle()
    {
        node temp,h;
        if(head==null)
        {
            System.out.println("there is no any node to delete");
        }
        else if(head.next==null)
        {
            System.out.println("I can't delete a node because here only one node");

        }
        else
        {
            temp=head;
            int d;
            System.out.print("enter the data you want to delete=");
            Scanner k=new Scanner(System.in);
            d=k.nextInt();

            while (temp.next.next.data!=d)
            {
                temp=temp.next;
                

            }
            h=temp.next.next;
            temp.next=null;
            temp.next=h;


        }

    }


    public static void main(String[] args) 
    {
        All_Singly_linked_list m=new All_Singly_linked_list();
        int choice;
        
do{
        
        System.out.print("\n enter the your choice=");
        Scanner k=new Scanner (System.in);
        choice=k.nextInt();

        System.out.println("1.) insert the start" );
        System.out.println("2.)  display the all node");
        System.out.println("3.) insert the end" );
        System.out.println("4.) insert the middle" );
        System.out.println("5.) delete the start" );
        System.out.println("6.) delete the end" );
        System.out.println("7.) delete the middlee" );
        System.out.println("8 . ) Exit the program");
        

        switch (choice) 
        {
            case 1:
                m.insert_start();
                break;
            case 2:
                m.display();
                break;
            case 3:
                m.insert_end();
                break;
            case 4:
                m.insert_middle();
                break;
            case 5:
                m.delete_start();
                break;
            case 6:
                m.delete_end();
                break;
            case 7:
                m.delete_middle();
                break;

            default:
            System.out.println("invalid choice");
        
            
                
        }

    }
    while(choice!=8);
    }
   
    
}
