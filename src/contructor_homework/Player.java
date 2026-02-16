package contructor_homework;

public class Player {
	int jersey_no;
	String p_name;
	int runs;
	int wicket;
	String t_name;
	
	Player(int J_no,String player_nme,int total_run,int total_wickets,String team_name){
		jersey_no=J_no;
		p_name=player_nme;
		runs=total_run;
		wicket=total_wickets;
		t_name=team_name;
		
		System.out.println("Jersey No: " + jersey_no + ", Name: " + p_name + ", Runs: " + runs + ", Wickets: " + wicket + ", Team: " + t_name);
	}
}
