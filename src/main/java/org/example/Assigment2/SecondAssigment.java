package org.example.Assigment2;
class ChaiShop
{
    int chaiPrice=10;
    int totalSold=140;


}
//inheritance
class Owner extends ChaiShop{
    public void profit() {
        System.out.println(chaiPrice*totalSold);
    }
}

//encapsulation
class Student{
    private int rollNo;
    private String name;

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
//polymorphism
class Techar extends Student{
    public void college(){
        System.out.println("Method Overloading");
    }
    public void college(int id)
    {
        System.out.println("Method Overloading with parameter");
    }

    @Override
    public void setName(String name) {
        super.setName(name);
    }
}

//interfaces
interface ChaiShop1{
    void prepareChai();
    void sellChai();
}

class Owner1 implements ChaiShop1 {

    public void prepareChai() {
        System.out.println("Preparing chai");
    }

    public void sellChai() {
        System.out.println("Selling chai");
    }
}

public class SecondAssigment {

   public void main()
   {
       Owner1 owner1=new Owner1();
       Owner owner=new Owner();
       Student st=new Student();
       Techar tc=new Techar();
       owner1.prepareChai();
       owner1.sellChai();
       tc.college();
       tc.college(20);
       tc.setName("Method Overiding");
       owner.profit();
       st.setName("Dileep");
       st.getName();
       st.setRollNo(28);
       st.getRollNo();

   }
}
