package com.demo;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class App 
{
    public static void main( String[] args )
    {
    	
    	EntityManagerFactory factory = Persistence.createEntityManagerFactory("keerthi");
    	EntityManager entity = factory.createEntityManager();
    	entity.getTransaction().begin();
    	
//    	Employee emp1 = new Employee("keerthi",2000,"kochi");
//    	Employee emp2 = new Employee("suresh",4773,"hyd");
//    	Employee emp3 = new Employee("ramu",8273,"goa");
//    	Employee emp4 = new Employee("krishna",1882,"nlg");
//    	Employee emp5 = new Employee("krupa",700,"kdd");    	
//    	
//    	entity.persist(emp1);
//    	entity.persist(emp2);
//    	entity.persist(emp3);
//    	entity.persist(emp4);
//    	entity.persist(emp5);
    	
    	
    	/* fetching of all employee details */
    	
//    	Query q1 = entity.createQuery("select e from Employee e");
//    	List<Employee> li = q1.getResultList();
//    	for(Employee e : li) {
//    		System.out.println("Employee id :"+e.getEmpid());
//    		System.out.println("\tEmployee Name :"+e.getEmpname());
//    		System.out.println("\tEmployee Salary :"+e.getEmpsal());
//    		System.out.println("\tEmployee Address :"+e.getEmpadd());
//    	}
    	
    	
/*-------------------convert names to upper case-------------------*/
//    	Query q2 = entity.createQuery("select UPPER(e.empname) from Employee e");
//    	List<String> li1 = q2.getResultList(); 
//    	for(String st : li1) {
//    		System.out.println("Employee Name :"+st);
//    	}
    	
    	
/* ----------------select max salary of employee--------------------*/
//    	Query q3 = entity.createQuery("select MAX(e.empsal) from Employee e");
//    	int maxSal  = (int) q3.getSingleResult();
//    	System.out.println("Maximum salary is:"+maxSal);

    	
/*----------------- prints only name starts with k-------------------*/
//    	Query q4 = entity.createQuery("select e from Employee e where e.empname like 'k%'");
//    	List<Employee> li2 = q4.getResultList();
//    	for(Employee ee:li2) {
//    		System.out.println("Employee id :"+ee.getEmpid());
//    		System.out.println("Employee name :"+ee.getEmpname());
//    	}
    	
    	
 /*----------------update all employees salary extra 5000--------------------*/   	
//    	Query q5 = entity.createQuery("update Employee set empsal=empsal+5000 where empsal<7000");
//    	int updatedrecords = q5.executeUpdate();
//    	System.out.println("Updated salaries :"+updatedrecords);
    	
 
 /*--------------print all names in ascending order---------------*/
    	Query q6 = entity.createQuery("select e from Employee e order by e.empname ASC");
    	List<Employee> ll = q6.getResultList();
    	for(Employee ss:ll) {
    		System.out.println(ss.getEmpname());
    	}
    	
    	
    	
    	entity.getTransaction().commit();
	}   
}
