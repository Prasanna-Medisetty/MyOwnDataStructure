package PractiseDSA;

public class ArrayListImplement extends ArrayListDataStruct{


    public ArrayListImplement(int n) {
        super(n);
    }

    public static void main(String[] args) {
        int n = 6;
        ArrayListImplement obj=new ArrayListImplement(n);

        System.out.println(obj.addAtFirst(6));
        System.out.println(obj.addAtLast(6));
        System.out.println(obj.addAtLast(7));
        System.out.println(obj.addAtLast(8));
        System.out.println(obj.addAtLast(9));

        System.out.println(obj.size());

        System.out.println(obj.removeFromFirst());
        System.out.println(obj.removeFromLast());
        System.out.println(obj.elementSearch(11));
        System.out.println(obj.size());
      //  System.out.println(obj.setElement(3,9));
        System.out.println(obj.getElement(3));
    }
}
