
public class EncapsulationExercise {
    public static void main(String[] args){

        System.out.println("Account class: ");
        Account p1 = new Account ("1", "Osama",40);
        Account p2 = new Account("2", "Ahmed", 500);
        Account p3 = new Account("3", "Ziyad", 1000);
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());

        p1.credit(60);

        p2.credit(100);
        p2.debit(600);

        p3.debit(1000);
        p3.debit(10);

        System.out.println();
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());

        p1.transferTo(p2,40);
        p3.transferTo(p1,100);

        System.out.println();

        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());



        System.out.println("Employee Class: ");
        Employee e1 = new Employee("1","Saud",10000);
        Employee e2 = new Employee("2", "Omar", 5000);
        Employee e3 = new Employee("3", "Aziz", 15000);

        System.out.println(e1.toString());
        System.out.println(e2.toString());
        System.out.println(e3.toString());

        e1.raisedSalary(10);
        e2.raisedSalary(100);
        e3.raisedSalary(15);

        System.out.println();

        System.out.println(e1.toString());
        System.out.println(e2.toString());
        System.out.println(e3.toString());

    }
         /*  v  had to make it static to fit all classes inside a single main class*/
    public static class Account {
        private String id;
        private String name;
        private int balance;

        public Account (){}
        public Account(String id, String name, int balance){
            this.id = id;
            this.name = name;
            this.balance = balance;
        }

        public void setId(String id){
            this.id = id;
        }
        public void setName (String name){
            this.name = name;
        }
        public void setBalance (int balance){
            this.balance = balance;
        }
        public String getId(){
            return id;
        }
        public String getName(){
            return name;
        }
        public int getBalance(){
            return balance;
        }

        public int credit(int amount){
            balance += amount;
            System.out.println(name +" Added Credit: +"+amount);
            return getBalance();
        }

        public int debit(int amount ){
            if(balance >= amount){
                System.out.println(name+ " Withdrew: -"+ amount);
                balance -= amount;
            }else {
                System.out.println(name + " You can't withdraw "+ amount + ", Current balance: "+balance);
            }
            return getBalance();
        }

        public int transferTo(Account another, int amount){
            // I used the return int (-1 and 1) to handle if statements in main, but i thought i'd handle them here without changing the return type.
            if (getBalance() > 0 && getBalance() - amount >= 0)
            {
                System.out.println(name + " Successfully transferred "+amount+" To "+ another.getName() + ", Details: ");
                debit(amount);
                another.credit(amount);
                return 1;
            }else {
                System.out.println(name +" You don't have enough money to transfer to "+ another.getName());
                return -1;
            }
        }

        public String toString(){
            return "Id: "+ id +"\nName: "+ name +"\nBalance: "+ balance + "\n";
        }

    /*
    *
    *
    *
    *
    *
    */

    }

          /*  v  had to make it static to fit all classes inside a single main class*/
    public static class Employee{
        private String id;
        private String name;
        private int salary;

        public Employee(){}
        public Employee(String id, String name, int salary){
            this.id = id;
            this.name= name;
            this.salary = salary;
        }
        public void setId(String id){
            this.id = id;
        }
        public void setName(String name){
            this.name = name;
        }
        public void setSalary(int salary){
            this.salary = salary;
        }

        public String getId(){
            return id;
        }
        public String getName(){
            return name;
        }
        public int getSalary(){
            return salary;
        }

        public int getAnnualSalary(){
            return salary*12;
        }

        public int raisedSalary(int percent){
            salary +=  percent * salary / 100;
            System.out.println(name + "'s Salary was raised by %"+percent);
            return salary;
        }

        public String toString(){
            return "Id: "+ id +"\nName: "+ name +"\nSalary: "+ salary + "\nAnnual Salary: "+ getAnnualSalary()+ "\n";
        }


    }

}


