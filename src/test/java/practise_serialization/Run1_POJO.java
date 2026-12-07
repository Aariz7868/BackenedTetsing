package practise_serialization;

import java.io.File;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;



   
 class Project1 {
	
   String projectName;
   String projectStatus;
   int teamSize;
   List<String> teamMember;
   ProjectManager projectManager;

   

    public Project1(String projectName, String projectStatus, int teamSize, List<String> teamMember,
		ProjectManager projectManager) {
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
    
    public void setProjectManager(ProjectManager projectManager) {
        this.projectManager = projectManager;
    }
    public ProjectManager getProjectManager() {
        return projectManager;
    }
    
}



 class ProjectManager {
  String name;
  String empId;


    public ProjectManager(String name, String empId) {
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

public class Run1_POJO {
	public static void main(String[] args) throws Throwable, DatabindException, IOException {
		List<String> list = new ArrayList<String>();
		list.add("John");
		list.add("David");
		list.add("Stev");
	
		ProjectManager pM= new ProjectManager("Sagar", "tp_01");
		
	Project1 projectObj = new Project1("Aariz", "Created", 10, list, pM);
	
	ObjectMapper objM = new ObjectMapper();
	objM.writeValue(new File("./Project1.json"), projectObj);
	}
}
