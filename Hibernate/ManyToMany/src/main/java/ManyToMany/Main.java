package ManyToMany;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("manytomany_unit");

        EntityManager em = emf.createEntityManager();

        EntityTransaction et = em.getTransaction();

        et.begin();
        
     // Remove all subjects from existing student
        Student s= em.find(Student.class,1);
        
        
        //Remove particular subject from existing student
//        Subject sub = em.find(Subject.class, 201);
//        Student s= em.find(Student.class, 1);
//        if(sub!=null && s!=null) {
//        	 s.getSub().removeIf(
//        		        subject -> subject.getId().equals(sub.getId())
//        		    );
//        	 
//        	 sub.getStudents().removeIf(
//        		        student -> student.getId().equals(s.getId())
//        		    );
//        }
//
//        System.out.println(s.getSub().size());
        
        
        //et.commit();
        
        
        
//        Subject s1 = em.find(Subject.class, 201);
//        Subject s2 = em.find(Subject.class, 203);
//        
//        List<Subject> subjects = new ArrayList<>();
//
//        subjects.add(s1);
//        subjects.add(s2);
//        
//        Student st = new Student(3, "Rahul", 22, subjects);
//        
//        em.persist(st);
//        et.commit();
        
        //create new Student with existing subject
//        Subject sub = em.find(Subject.class,101);
//        Student st = new Student();
//        st.setId(10);
//        st.setName("Charan");
//        st.setAge(22);
//       // st.getCourse().add(sub);
//        em.persist(st);
//        et.commit();
        
   
        
        
        //for existing student add the existing subject
     //   Student s = em.find(Student.class,1);	//find existing record
        
     //   Subject sub = em.find(Subject.class,202);	//find existing sbuject
        

//        if (s != null && sub != null) {
////            s.getSub().add(sub);
//        	
//        	 s.getSub().removeIf(
//        		        subject -> subject.getId().equals(sub.getId())
//        		    );

        		    // Add JS only once
        		  //  s.getSub().add(sub);
        	
        
        //em.flush();

       // et.commit();
        
        
        
        //Adding a mew subject to existing student
//        Student s = em.find(Student.class, 1);
//        
//        Subject sub = new Subject(204,"React","1 month");
//        em.persist(sub);
//        s.getSub().add(sub);
//        
        
        

        // Creating subjects
//        Subject s1 = new Subject(201, "Java", "3 months");
//        Subject s2 = new Subject(202, "JS", "1 month");
//        Subject s3 = new Subject(203, "SQL", "1 month");

        // Student 1 subjects
//        List<Subject> sub1 = new ArrayList<>();
//        sub1.add(s1);
//        sub1.add(s3);

        // Student 2 subjects
//        List<Subject> sub2 = new ArrayList<>();
//        sub2.add(s1);
//        sub2.add(s2);

        // Save subjects individually
//        em.persist(s1);
//        em.persist(s2);
//        em.persist(s3);

        // Creating students
//        Student st1 = new Student(1, "Rohan", 20, sub1);
//        Student st2 = new Student(2, "Ritik", 10, sub2);
//
//        // Save students
//        em.persist(st1);
//        em.persist(st2);

//        et.commit();

        // Fetching subjects of a student
      // Student s = em.find(Student.class, 1);

//        if (s != null) {
//
//            System.out.println("Student: " + s.getName());
//
//            List<Subject> subjects = s.getSub();
//
//            for (Subject subject : subjects) {
//
//                System.out.println(subject.getName());
//            }
//        }

        em.close();
        emf.close();
    }
}