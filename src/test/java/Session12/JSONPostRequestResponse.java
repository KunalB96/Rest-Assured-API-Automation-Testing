package Session12;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class JSONPostRequestResponse {

	
	/*
	 
	{
	 
    "name": "morpheus",
    "job": "leader",
    "id": "536",
    "createdAt": "2025-04-16T07:15:02.949Z"
    
    }
	 
	
	 */
	
	public String name;
	public String job;
	public String id;
	public String createdAt;
}
