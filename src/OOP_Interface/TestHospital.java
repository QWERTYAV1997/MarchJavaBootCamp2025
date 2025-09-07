package OOP_Interface;

public class TestHospital {

	public static void main(String[] args) {
		
		
	FortisHospitalsBranches fh = new FortisHospitalsBranches();
	
	fh.Cardioservice();
	fh.dentalservice();
	fh.emergencyservices();
	fh.ENTservice();
	fh.orthoservice();
	fh.pediaservice();
	fh.nueroservice();
	fh.physioservice();
	fh.optservices();
	
	System.out.println("------------------------");
	fh.medicalRnD();
	Medical.medicalnews();
	System.out.println("------------------------");
	
	fh.covidvaccine();
	fh.Gastroservices();
	fh.neonatalservices();
	
	fh.medicalRecords();
	
	System.out.println("------------------------");
	
	//Top-casting
	USMedical us = new FortisHospitalsBranches();
	//Can not create object of interface
	
	//Interface to interface method access - using 
	//Interface to interface casting : US CAST TO UK	
	UKMedical ukm = (UKMedical) us ;
	ukm.orthoservice();
	ukm.pediaservice();
	ukm.nueroservice();
	ukm.emergencyservices();
	
	//UKMedical u = new FortisHospitalsBranches(); 
	//(WHY NOT MAKING UKMedical u reference variable : Because it will create another Object FortisHospitalsBranches())
	
	System.out.println("------------------------");
	
	IndianMedical ind = (IndianMedical) us ;
	ind.ENTservice();
	ind.Cardioservice();
	ind.emergencyservices();
	
	System.out.println("------------------------");
	
	
	us.physioservice();
	us.oncoservice();
	us.dentalservice();
	us.emergencyservices();  //Only those having reference type checks same are passed
	
	System.out.println("------------------------");
	
	UKMedical uk = new FortisHospitalsBranches();
	//Can not create object of interface
	
	uk.covidvaccine();
	uk.orthoservice();
	uk.nueroservice();
	uk.emergencyservices();
	
	IndianMedical in = new FortisHospitalsBranches();
	
	System.out.println("------------------------");
	
	in.Cardioservice();
	in.covidvaccine();
	in.emergencyservices();
	in.ENTservice();
	
	System.out.println("------------------------");
	
	System.out.println(USMedical.MIN_FEE);
	System.out.println(FortisHospitalsBranches.MIN_FEE);
	
	USMedical.printbiling();
	FortisHospitalsBranches.printbiling();
	//FortisHospitalsBranches.printbiling();   ---STATIC METHOD NOT ACCESSED BY CHILD CLASS and called via Interface name 
	
    //-> US
	//-> Medical US = New US Medical();  
	//-> CAN NOT CREATE OBJECT AS THESE ARE JUST SERVICES OF FORTIS
	//class to class - extends 
	//class to interface - implements 
	//Interface to interface - extends 
	//Interface  can not have any parent as a class
	//Class can not extends Interface
	//Class to Interface connections is - Multiple Interface
	
	//down-casting at compile time is not allowed 
	
	
	}

}
