package com.example.demo;

import com.example.demo.Models.*;
import com.example.demo.Repos.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;


@Component
public class DatabaseInit implements CommandLineRunner{
	@Autowired 
	private UserRepository userRepository;
	@Autowired 
	private ChallengeRepository challengeRepository;
	@Autowired 
	private AttemptRepository attemptRepo;
	@Autowired 
	private CompanyRepository companyRepo;
    @Autowired 
	private ProfileRepository profileRepository;
    @Autowired 
	private ContactInfoRepository contactInfoRepository;
    @Autowired 
	private SkillRepository skillRepository;
    @Autowired 
	private UserSkillRepository userSkillRepository;
    @Autowired 
	private ProjectRepository projectRepository;
    @Autowired 
	private SavedProfileRepository savedProfileRepository;
    @Autowired 
	private WorkExperienceRepository workExperienceRepository;
	
	public DatabaseInit(CompanyRepository companyRepo,
                        ChallengeRepository challengeRepo,
                        UserRepository userRepo,
                        AttemptRepository attemptRepo) {
        this.companyRepo = companyRepo;
        this.challengeRepository = challengeRepo;
        this.userRepository = userRepo;
        this.attemptRepo = attemptRepo;
    }

	@Override
	public void run(String... args) throws Exception {

		if (companyRepo.count() > 0) return;
		
		// userRepository.deleteAll();
		
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

		// Companies
		Company instream = companyRepo.save(new Company("InStream"));
        Company globex   = companyRepo.save(new Company("Globex"));
        Company devcore  = companyRepo.save(new Company("DevCore"));


		// Users (challenges page)
		Users jobseeker = new Users("Bobert","bob@sample.com", encoder.encode("bob_pass"),"test jobseeker biography", UserType.JOBSEEKER, "Bob", "Lake", "BSc Cyber Security", 2024, "American", new ArrayList<String>() {{ add("coding"); add("CSS"); add("project management"); }}, "7th of Decemeber");
		userRepository.save(jobseeker);

		Users jobseeker2 = new Users("El","el@sample.com", encoder.encode("el_pass"),"test jobseeker2 biography", UserType.JOBSEEKER, "El", "P", "BSc Software Engineering", 2023, "American", new ArrayList<String>() {{ add("coding"); add("CSS"); add("project management"); }}, "7th of Decemeber");
		userRepository.save(jobseeker2);

		Users instreamAccount = new Users("InstreamUser","instreamemail@sample.com", encoder.encode("instream_pass"),"test instream bibliography", UserType.RECRUITER, null, null, null, null, null, new ArrayList<String>(){}, null);
		userRepository.save(instreamAccount);

		Users globexAccount = new Users(globex.getName(), "globex@sample.com", encoder.encode("globex_pass"),"test globex bibliography", UserType.RECRUITER, null, null, null, null, null, new ArrayList<String>(){}, null);
		userRepository.save(globexAccount);

		Users devcoreAccount = new Users(devcore.getName(), "devcore@sample.com", encoder.encode("devcore_pass"),"test devciore bibliography", UserType.RECRUITER, null, null, null, null, null, new ArrayList<String>(){}, null);
		userRepository.save(devcoreAccount);

		// Resources
		Challenge coding = new Challenge(instream.getName(), "Coding Challenge", "www.instream.org.uk", Difficulty.ADVANCED, ChallengeType.CODING, instreamAccount);
		challengeRepository.save(coding);

		Challenge crit = new Challenge(globex.getName(), "Critical Thinking Test", "www.codewars.com/kata/5748838ce2fab90b86001b1a", Difficulty.BEGINNER, ChallengeType.CRITICALTHINKING, globexAccount);
		challengeRepository.save(crit);

		Challenge num = new Challenge(devcore.getName(), "Numerical Reasoning Test", "www.codewars.com/kata/56dbe7f113c2f63570000b86", Difficulty.INTERMEDIATE, ChallengeType.NUMERICAL, devcoreAccount);
		challengeRepository.save(num);

		// Users (leaderboard page)
		createUser("Morgan", "riley.recruiter@example.com", encoder.encode("riley_pass"), null, UserType.RECRUITER, "Riley", "Morgan", null, null, null, null, null);
        Users aisha = createUser("Aisha", "aisha@example.com", encoder.encode("aisha_pass"), null, UserType.JOBSEEKER, "Aisha", "Soergasigar", "BSc Computer Science", 2025, "American", new ArrayList<String>() {{ add("data analysis"); add("leading"); add("auditing code"); }}, "12th of March");
        Users marcus = createUser("Marcus", "marcus@example.com", encoder.encode("marcus_pass"), null, UserType.JOBSEEKER, "Marcus", "Chen", "BSc Computer Science", 2025, "British", new ArrayList<String>() {{ add("Java"); add("Spring Boot"); add("Microservices"); }}, "15th of January");
		Users sarah = createUser("Sarah", "sarah@example.com", encoder.encode("sarah_pass"), null, UserType.JOBSEEKER, "Sarah", "Williams", "BSc Data Science", 2025, "Canadian", new ArrayList<String>() {{ add("Python"); add("Pandas"); add("Data Visualization"); }}, "22nd of February");
		Users james = createUser("James", "james@example.com", encoder.encode("james_pass"), null, UserType.JOBSEEKER, "James", "Anderson", "BSc Software Engineering", 2024, "American", new ArrayList<String>() {{ add("C#"); add("Agile"); add("Unit Testing"); }}, "10th of March");
		Users emily = createUser("Emily", "emily@example.com", encoder.encode("emily_pass"), null, UserType.JOBSEEKER, "Emily", "Rodriguez", "BSc Computer Science", 2025, "Mexican", new ArrayList<String>() {{ add("JavaScript"); add("React"); add("Node.js"); }}, "5th of April");
		Users daniel = createUser("Daniel", "daniel@example.com", encoder.encode("daniel_pass"), null, UserType.JOBSEEKER, "Daniel", "Kim", "BSc Cyber Security", 2024, "South Korean", new ArrayList<String>() {{ add("Penetration Testing"); add("Linux"); add("Cryptography"); }}, "19th of May");
		Users olivia = createUser("Olivia", "olivia@example.com", encoder.encode("olivia_pass"), null, UserType.JOBSEEKER, "Olivia", "Brown", "BSc Data Science", 2025, "Australian", new ArrayList<String>() {{ add("SQL"); add("Tableau"); add("Statistics"); }}, "30th of June");
		Users michael = createUser("Michael", "michael@example.com", encoder.encode("michael_pass"), null, UserType.JOBSEEKER, "Michael", "Johnson", "BSc Computer Science", 2024, "Irish", new ArrayList<String>() {{ add("C++"); add("Docker"); add("Git"); }}, "12th of July");
		Users greg = createUser("Greg", "greg@example.com", encoder.encode("greg_pass"), null, UserType.JOBSEEKER, "Greg", "Xenon", "BSc Software Engineering", 2025, "Greek", new ArrayList<String>() {{ add("TypeScript"); add("System Design"); add("CI/CD"); }}, "25th of August");
		Users dana = createUser("Dana", "dana@example.com", encoder.encode("dana_pass"), null, UserType.JOBSEEKER, "Dana", "Core", "BSc Cyber Security", 2025, "German", new ArrayList<String>() {{ add("Cloud Security"); add("AWS"); add("Networking"); }}, "3rd of September");
		Users ivy = createUser("Ivy", "ivy@example.com", encoder.encode("ivy_pass"), null, UserType.JOBSEEKER, "Ivy", "Stream", "BSc Data Science", 2024, "Singaporean", new ArrayList<String>() {{ add("R"); add("Spark"); add("Big Data"); }}, "14th of October");
		Users liam = createUser("Liam", "liam@example.com", encoder.encode("liam_pass"), null, UserType.JOBSEEKER, "Liam", "Bright", "BSc Computer Science", 2025, "French", new ArrayList<String>() {{ add("Android"); add("Kotlin"); add("Firebase"); }}, "7th of November");
		Users vera = createUser("Vera", "vera@example.com", encoder.encode("vera_pass"), null, UserType.JOBSEEKER, "Vera", "Rollins", "BSc Software Engineering", 2024, "Swedish", new ArrayList<String>() {{ add("HTML/CSS"); add("SASS"); add("UI/UX Design"); }}, "21st of December");
		Users blessing = createUser("Blessing", "blessing@example.com", encoder.encode("blessing_pass"), "Passionate full-stack developer with experience in Java and React. " +
            "Looking for graduate software engineering roles in London.", UserType.JOBSEEKER, "Blessing", "Kinkani", "BSc Computer Science", 2024, "British", new ArrayList<String>() {{ add("Coding"); add("SASS"); add("UI/UX Design"); }}, "5th of October");
		Users marcus2 = createUser("Marcus2", "marcus2@example.com", encoder.encode("marcus2_pass"), "Backend developer specialising in Python and cloud technologies. " +
            "Interested in fintech and data engineering roles.", UserType.JOBSEEKER, "Marcus", "Thompson", "BSc Software Engineering", 2024, "Danish", new ArrayList<String>() {{ add("HTML"); add("Java"); add("AWS"); }}, "22nd of December");
		Users priya = createUser("Priya", "priya@example.com", encoder.encode("priya_pass"), "Frontend focused developer with a love for UI/UX design. " +
            "Strong experience with React and JavaScript.", UserType.JOBSEEKER, "Priya", "Patel", "BSc Computer Science", 2024, "French", new ArrayList<String>() {{ add("C++"); add("C#"); add("C"); }}, "1st of December");
		Users james2 = createUser("James2", "james2@example.com", encoder.encode("james2_pass"), "Data science graduate with strong Python and machine learning skills. " +
            "Looking for data analyst or ML engineer roles.", UserType.JOBSEEKER, "James", "Okafor", "BSc Data Science", 2024, "Britsh", new ArrayList<String>() {{ add("CSS"); add("Java"); add("UI/UX Design"); }}, "3rd of November");

		// Attempts
        attemptRepo.save(new Attempt(aisha,   coding, 87)); // coding
        attemptRepo.save(new Attempt(marcus,  crit,   85)); // critical-thinking
        attemptRepo.save(new Attempt(sarah,   num,    80)); // numerical
        attemptRepo.save(new Attempt(james,   crit,   78)); // situational-judgement -> crit bucket
        attemptRepo.save(new Attempt(emily,   coding, 76)); // coding
        attemptRepo.save(new Attempt(daniel,  crit,   74)); // abstract -> crit bucket
        attemptRepo.save(new Attempt(olivia,  crit,   72)); // critical-thinking
        attemptRepo.save(new Attempt(michael, num,    70)); // numerical
        attemptRepo.save(new Attempt(greg,    coding, 65)); // coding
        attemptRepo.save(new Attempt(dana,    crit,   68)); // abstract -> crit bucket
        attemptRepo.save(new Attempt(ivy,     crit,   70)); // critical-thinking
        attemptRepo.save(new Attempt(liam,    crit,   69)); // logical -> crit bucket
        attemptRepo.save(new Attempt(vera,    crit,   66)); // verbal -> crit bucket

		// Skills
		Skill java = skillRepository.save(new Skill("Java"));
        Skill python = skillRepository.save(new Skill("Python"));
        Skill react = skillRepository.save(new Skill("React"));
        Skill springBoot = skillRepository.save(new Skill("Spring Boot"));
        Skill sql = skillRepository.save(new Skill("SQL"));
        Skill javascript = skillRepository.save(new Skill("JavaScript"));
	

		// Blessing profile
		Profile blessingProfile = new Profile(blessing,
            "Brunel University",
            "Computer Science",
            "First Class"
        );
        blessingProfile.setAboutMe(
            "Passionate full-stack developer with experience in Java and React. " +
            "Looking for graduate software engineering roles in London."
        );
        blessingProfile.setLeaderboardRank(1);
        blessingProfile.setAverageScore(new BigDecimal("92.5"));
        profileRepository.save(blessingProfile);

        contactInfoRepository.save(new ContactInfo(
            blessing, "07700900001",
            "https://linkedin.com/in/blessing-kinkani"
        ));

        userSkillRepository.save(new UserSkill(
            blessing.getId(), java.getSkillId(), 90));
        userSkillRepository.save(new UserSkill(
            blessing.getId(), springBoot.getSkillId(), 85));
        userSkillRepository.save(new UserSkill(
            blessing.getId(), react.getSkillId(), 80));
        userSkillRepository.save(new UserSkill(
            blessing.getId(), sql.getSkillId(), 75));

        Project blessingProject = projectRepository.save(new Project(
            blessing,
            "TalentSearch Platform",
            "A graduate recruitment platform built with Spring Boot and React.",
            "group"
        ));
        blessingProject.setGrade("First Class");
        projectRepository.save(blessingProject);

        workExperienceRepository.save(new WorkExperience(
            blessing,
            "Software Engineer Intern",
            "Google",
            LocalDate.of(2023, 6, 1),
            LocalDate.of(2023, 9, 1),
            "Worked on backend services using Java and Spring Boot."
        ));


		// Marcus profile
		Profile marcusProfile = new Profile(marcus2,
            "King's College London",
            "Software Engineering",
            "2:1"
        );
        marcusProfile.setAboutMe(
            "Backend developer specialising in Python and cloud technologies. " +
            "Interested in fintech and data engineering roles."
        );
        marcusProfile.setLeaderboardRank(2);
        marcusProfile.setAverageScore(new BigDecimal("88.0"));
        profileRepository.save(marcusProfile);

        contactInfoRepository.save(new ContactInfo(
            marcus2, "07700900002",
            "https://linkedin.com/in/marcus-thompson"
        ));

        userSkillRepository.save(new UserSkill(
            marcus2.getId(), python.getSkillId(), 95));

        userSkillRepository.save(new UserSkill(
            marcus2.getId(), sql.getSkillId(), 85));

        Project marcusProject = projectRepository.save(new Project(
            marcus2,
            "Cloud Data Pipeline",
            "Built a data pipeline using Python and AWS.",
            "individual"
        ));
        marcusProject.setGrade("2:1");
        projectRepository.save(marcusProject);

        workExperienceRepository.save(new WorkExperience(
            marcus2,
            "Data Engineer Intern",
            "Amazon",
            LocalDate.of(2023, 7, 1),
            LocalDate.of(2023, 9, 30),
            "Built data pipelines using Python and AWS."
        ));

		// Priya profile
		Profile priyaProfile = new Profile(priya,
            "University of Manchester",
            "Computer Science",
            "First Class"
        );
        priyaProfile.setAboutMe(
            "Frontend focused developer with a love for UI/UX design. " +
            "Strong experience with React and JavaScript."
        );
        priyaProfile.setLeaderboardRank(3);
        priyaProfile.setAverageScore(new BigDecimal("85.5"));
        profileRepository.save(priyaProfile);

        contactInfoRepository.save(new ContactInfo(
            priya, "07700900003",
            "https://linkedin.com/in/priya-patel"
        ));

        userSkillRepository.save(new UserSkill(
            priya.getId(), react.getSkillId(), 95));
        userSkillRepository.save(new UserSkill(
            priya.getId(), javascript.getSkillId(), 90));
        userSkillRepository.save(new UserSkill(
            priya.getId(), sql.getSkillId(), 70));

        Project priyaProject = projectRepository.save(new Project(
            priya,
            "E-Commerce Dashboard",
            "Built a responsive dashboard using React and JavaScript.",
            "individual"
        ));
        priyaProject.setGrade("First Class");
        projectRepository.save(priyaProject);

        workExperienceRepository.save(new WorkExperience(
            priya,
            "Frontend Developer Intern",
            "Spotify",
            LocalDate.of(2024, 1, 1),
            null,   // currently working here
            "Building React components for the web player."
        ));

		// James profile
		Profile jamesProfile = new Profile(james2,
            "University of Birmingham",
            "Data Science",
            "2:1"
        );
        jamesProfile.setAboutMe(
            "Data science graduate with strong Python and machine learning skills. " +
            "Looking for data analyst or ML engineer roles."
        );
        jamesProfile.setLeaderboardRank(4);
        jamesProfile.setAverageScore(new BigDecimal("83.0"));
        profileRepository.save(jamesProfile);

        contactInfoRepository.save(new ContactInfo(
            james2, "07700900004",
            "https://linkedin.com/in/james-okafor"
        ));

        userSkillRepository.save(new UserSkill(
            james2.getId(), python.getSkillId(), 90));
        userSkillRepository.save(new UserSkill(
            james2.getId(), sql.getSkillId(), 85));
        
        Project jamesProject = projectRepository.save(new Project(
            james2,
            "ML Sentiment Analyser",
            "Built a sentiment analysis model using Python and scikit-learn.",
            "individual"
        ));
        jamesProject.setGrade("2:1");
        projectRepository.save(jamesProject);

        workExperienceRepository.save(new WorkExperience(
            james2,
            "Data Analyst Intern",
            "Barclays",
            LocalDate.of(2023, 6, 1),
            LocalDate.of(2023, 9, 1),
            "Analysed customer data using Python and SQL."
        ));

		// Recruiters (Talent Search)
		Users alice = userRepository.save(new Users("Alice","alice@techcorp.com", encoder.encode("alicetech_pass"),"Alice tech", UserType.RECRUITER, "Alice", "Smith", null, null, null, new ArrayList<String>(){}, null));

        Users david = userRepository.save(new Users("Startupco","david@startupco.com", encoder.encode("startupco_pass"),"Startupco bibliography", UserType.RECRUITER,
		"David", "Jones", null, null, null, new ArrayList<String>(){}, null));

		// Saved profiles
			// Alice saves Blessing and Marcus
        savedProfileRepository.save(new SavedProfile(alice, blessing));
        savedProfileRepository.save(new SavedProfile(alice, marcus2));

        	// David saves Priya and James
        savedProfileRepository.save(new SavedProfile(david, priya));
        savedProfileRepository.save(new SavedProfile(david, james2));

	}

	private Users createUser(String displayName, String email, String password, String bibliography, UserType userType, String firstName, String lastName, String degree, Integer gradYear, String nationality, ArrayList<String> skills, String dateOfBirth) {
        Users user = new Users(displayName, email, password, bibliography, userType, firstName, lastName, degree, gradYear, nationality, skills, dateOfBirth);
        user.setDegree(degree);
        user.setGradYear(gradYear);
        return userRepository.save(user);
    }
}
