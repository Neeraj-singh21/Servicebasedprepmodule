package com.servicebasedprep.stream;

import java.util.Arrays;
import java.util.List;

public class Students {
	private String name;
	private int score;
	private String stream;

public Students(String name,int score, String stream) {
	this.name=name;
this.score=score;
this.stream=stream;
}

	public String getName() {
		return name;
	}

	public int getScore() {
		return score;
	}

	public String getStream() {
		return stream;
	}

	@Override
	public String toString() {
		return name = "(" + name + ","  + score + "," + stream + ")";
	}

	public static void main(String[] args) {
//		Students s1=new Students("Mukesh", 90,"Science");
//		Students s2=new Students("Sushila", 30,"Biology");
//		Students s3=new Students("Vejanti", 50,"Commerce");
//		Students s4=new Students("Gotya", 80,"Computer");
//		
		List<Students> Students=Arrays.asList(
				new Students("Mukesh", 90,"Science"),
				new Students("Sushila", 30,"Biology"),
				new Students("Vejanti", 50,"Commerce"),
				new Students("Gotya", 80,"Computer")
				);
		//firstdivision wale londelondiya nikalo
		System.out.println("first division wale students");
		Students.stream().filter(s->s.getScore()> 60 ).forEach(s -> System.out.println(s));
		//ab name nikalo
	
		System.out.println("names of students");
		System.out.println();
		List<String> names= Students.stream()
				.map(s->s.getName())
				.toList();
				
		names.forEach(s -> System.out.println(s));	
		
		System.out.println("top two students");
		System.out.println();
		
		List<Students> topTwo=Students.stream().sorted((s1,s2)->s2.getScore()-s1.getScore()).limit(2).toList();
		
		topTwo.forEach(s->System.out.println(s));
		
		double average = Students.stream()
				.mapToInt(s -> s.getScore())
				.average()
				.orElse(0.0);
				
	   System.out.printf("Average score of students: " +("%3f%n"), average);
	}

}
