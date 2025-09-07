package OOP_Interface;

public class FortisHospitalsBranches extends Medical implements USMedical , UKMedical , IndianMedical , BrazilMedical {

	//First Extend than Implement 
	static final int MIN_FEE =100;
	
	//INDIA
	@Override
	public void ENTservice() {
		System.out.println("FH---ENTServices");
		
	}

	@Override
	public void Cardioservice() {
		System.out.println("FH---CardioServices");		
	}

	//UK
	@Override
	public void orthoservice() {
		System.out.println("FH---OrthoServices");
		
	}

	@Override
	public void pediaservice() {
		System.out.println("FH---pediaServices");
		
	}

	@Override
	public void nueroservice() {
		System.out.println("FH---neuroServices");
		
	}

	//US
	@Override
	public void physioservice() {
		System.out.println("FH---physioservice");
		
	}

	@Override
	public void dentalservice() {
		System.out.println("FH---dentalservice");
		
	}

	@Override
	public void oncoservice() {
		System.out.println("FH---oncoservice");
		
	}

	//CommonMethod
	
	@Override
	public void emergencyservices() {
		System.out.println("FH---emergencyservices");
		
	}

	//IndividualMethod
	public void medicaltraining() {
		System.out.println("FH---medicaltraining");
		
	}
	
	public void optservices() {
		System.out.println("FH---optservices");
		
	}

	@Override
	public void medicalRnD() {
		System.out.println("medicalRnD");
	}

	//WHO
	@Override
	public void covidvaccine() {
		System.out.println("FH --- covid Vaccine");
		
	}

	@Override
	public void Gastroservices() {
		System.out.println("FH --- Gastroservices");
		
	}

	@Override
	public void neonatalservices() {
		System.out.println("FH --- neonatalservices");
		
	}
	
	//method hiding
	public static void printbiling () {       //Static methods not override and only can be overloaded 
		System.out.println("US -- MEDICAL BILLING ");		
	}

	
	//Default method can be overridden in child class via a Public keyword 
	@Override
	public void medicalRecords (){ 
    	System.out.println("FH -- medicalRecords");
	}
	
}
