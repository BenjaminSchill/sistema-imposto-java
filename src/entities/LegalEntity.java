package entities;

public class LegalEntity extends Person {
	
	private Integer employeesNumber; 
	
	public LegalEntity() {
		super();
	}

	public LegalEntity(String name, Double annualIncome, Integer employeesNumber) {
		super(name, annualIncome);
		this.employeesNumber = employeesNumber;
	}
	
	public Integer getEmployeesNumber() {
		return employeesNumber;
	}

	public void setEmployeesNumber(Integer employeesNumber) {
		this.employeesNumber = employeesNumber;
	}

	@Override
	public Double taxPaid() {
		if (employeesNumber <= 10) { 
			return super.getAnnualIncome() * 0.16;
		}
		else { 
			return super.getAnnualIncome() * 0.14;
		}
	}
	
	
}
