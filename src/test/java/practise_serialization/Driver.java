package practise_serialization;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

	
	public class Driver {
	   
		 public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
				List<String> list1=new ArrayList<>();
				list1.add("John");
				list1.add("David");
				list1.add("Stev");
				ProjectManager1 pm1=new ProjectManager1("Sagar", "tp01");
				ProjectManager1 pm2=new ProjectManager1("Anmol", "tp02");
				List<ProjectManager1> list2=new ArrayList<>();
				list2.add(pm1);
				list2.add(pm2);
				Project2 pObj=new Project2("Deepak", "created", 10, list1,list2 );
				
				ObjectMapper obj=new ObjectMapper();
				obj.writeValue(new File("./Project2.json"), pObj);
			}
	 }
	 class ProjectManager1 {

		   String name;
		   String empId;
		      
		   public ProjectManager1(String name, String empId) {
			super();
			this.name = name;
			this.empId = empId;
		}
		


		    public void setName(String name) {
		        this.name = name;
		    }
		    public String getName() {
		        return name;
		    }
		    
		    public void setEmpId(String empId) {
		        this.empId = empId;
		    }
		    public String getEmpId() {
		        return empId;
		    }
		    
		}
	 
	    class Project2 {
	    	String projectName;
	 	   String projectStatus;
	 	   int teamSize;
	 	   List<String> teamMember;
	 	   List<ProjectManager1> projectManager;

	     
	 	    public Project2(String projectName, String projectStatus, int teamSize, List<String> teamMember,
	 			List<ProjectManager1> projectManager) {
	 		super();
	 		this.projectName = projectName;
	 		this.projectStatus = projectStatus;
	 		this.teamSize = teamSize;
	 		this.teamMember = teamMember;
	 		this.projectManager = projectManager;
	 	}
	 	    
	 		public void setProjectName(String projectName) {
	 	        this.projectName = projectName;
	 	    }
	 	    public String getProjectName() {
	 	        return projectName;
	 	    }
	 	    
	 	    public void setProjectStatus(String projectStatus) {
	 	        this.projectStatus = projectStatus;
	 	    }
	 	    public String getProjectStatus() {
	 	        return projectStatus;
	 	    }
	 	    
	 	    public void setTeamSize(int teamSize) {
	 	        this.teamSize = teamSize;
	 	    }
	 	    public int getTeamSize() {
	 	        return teamSize;
	 	    }
	 	    
	 	    public void setTeamMember(List<String> teamMember) {
	 	        this.teamMember = teamMember;
	 	    }
	 	    public List<String> getTeamMember() {
	 	        return teamMember;
	 	    }
	 	    
	 	    public void setProjectManager(List<ProjectManager1> projectManager) {
	 	        this.projectManager = projectManager;
	 	    }
	 	    public List<ProjectManager1> getProjectManager() {
	 	        return projectManager;
	 	    }
		 
		}
	 

