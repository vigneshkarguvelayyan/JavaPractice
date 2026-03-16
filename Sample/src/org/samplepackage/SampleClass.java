package org.samplepackage;

public class SampleClass {

	private void empName() {
		System.out.println("Hi");
	}
	
	private void empAge() {
		System.out.println("36");
	}
	public static void main(String[] args) {
		SampleClass s = new SampleClass();
		s.empName();
		s.empAge();
	}
}
