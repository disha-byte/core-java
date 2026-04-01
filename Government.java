class Government {
	
	private String competativeExamNames[] = new String[9];   
	int index;
	
	public boolean addCompetativeExam(String competativeExamName){
		
		boolean isExamAdded = false;
		
		if(competativeExamName != null && !competativeExamName.isEmpty()
		   && index < competativeExamNames.length){
		
			competativeExamNames[index] = competativeExamName;
			index++;
		
			isExamAdded = true;
		}
		else{
			System.out.println(competativeExamName + " Competitive exam name not added!!");
		}
	
		return isExamAdded;
	}

	
	public void getCompetativeExamNames(){
		for(String competativeExamName : competativeExamNames){
			System.out.println(competativeExamName);
		}
	}


	public String getCompetativeExamNamesByIndex(int index){
		
		String examName = null;
		
		if(index < competativeExamNames.length){
			examName = competativeExamNames[index];
		}
		else{
			System.out.println("Enter valid index value: " + index);
		}
		
		return examName;
	}
	public int getIndexByCompetativeExamName(String competativeExamName){
    int index = 0;
    for (String exam : competativeExamNames){
        if (exam != null && exam.equals(competativeExamName)) {
            return index;
        }
        index++;
    }
    return -1;
}
}