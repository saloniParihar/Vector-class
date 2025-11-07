import java.util.*;
class vectorexample
{
    public static void main(String args[])
    {
        Vector list = new Vector();
        
        //first method-list.addElements()
        list.addElement("Ram");
        list.addElement("Shyam");
        list.addElement("Kunal");
        list.addElement("Raj");
        System.out.println("Vectors elements are="+list);

        //second method-list.addElementAt(item,index)
        list.insertElementAt("Saloni",1);
        System.out.println("Vectors elements after add element are="+list);

        //third method-size
        System.out.println("Size of Vector="+list.size());
        
        //fourth method-removeElement
        list.removeElement("Saloni");
        System.out.println("Vector after removing="+list);

        //removeElementAt
        list.removeElementAt(1);
        System.out.println("Vector after ="+list);

        //removeAllElements
        list.removeAllElements();
        System.out.println("Vector after removing all elements ="+list);



        
    }
}