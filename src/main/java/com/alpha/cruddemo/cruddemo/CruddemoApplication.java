package com.alpha.cruddemo.cruddemo;

import com.alpha.cruddemo.cruddemo.dao.AppDAO;
import com.alpha.cruddemo.cruddemo.entity.Instructor;
import com.alpha.cruddemo.cruddemo.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}


    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO){
        return runner ->{

            //createInstructor(appDAO);
            //findInstructor(appDAO);
            //deleteInstructor(appDAO);
            //findInstructorDetailByID(appDAO);
            //deleteInstructorDetail(appDAO);
        };
    }

    private void deleteInstructorDetail(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Deleting");
        appDAO.deleteInstructorDetailById(theId);
        System.out.println("Deleted ❌");
    }

    private void findInstructorDetailByID(AppDAO appDAO) {
        int theID = 1;
        InstructorDetail tempInstructorDetail = appDAO.findInstructorDetailById(theID);

        System.out.println("The Instructor details : "+ tempInstructorDetail);

        System.out.println("The instructor associated "+ tempInstructorDetail.getInstructor());

    }

    private void deleteInstructor(AppDAO appDAO) {
        int theId=2;
        System.out.println("Deleting");
        appDAO.deleteInstructorById(theId);
        System.out.println("Delete");
    }

    private void findInstructor(AppDAO appDAO) {
        int theID=2;
        System.out.println("Finding instructor id : "+theID);

        Instructor tempInstructor = appDAO.findInstructorById(theID);

        System.out.println("The instructor :"+tempInstructor+"\n");

        System.out.println("The associated detail only : "+tempInstructor.getInstructorDetail());
    }

    private void createInstructor(AppDAO appDAO) {
        /*
        Instructor tempInstructor = new Instructor("Alpha","Malachie","alpha@gmail.com");

        InstructorDetail tempInstructorDetail = new InstructorDetail("https://www.youtube.com/watch?v=WSv37PZUklE&list=RDvGl8TL5ssCU&index=2",
                "Singing");
*/
        Instructor tempInstructor = new Instructor("Malaki","ALphonse","malaki@gmail.com");

        InstructorDetail tempInstructorDetail = new InstructorDetail("https://www.youtube.com/watch?v=WSv37PZUklE&list=RDvGl8TL5ssCU&index=2",
                "Singing okey");



        tempInstructor.setInstructorDetail(tempInstructorDetail);

        System.out.println("Saving..." +tempInstructor);
        appDAO.save(tempInstructor);
        System.out.println("DONE✅");
    }

}
