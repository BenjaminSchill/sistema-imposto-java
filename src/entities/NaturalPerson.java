package entities;

public class NaturalPerson extends Person {
	
	private Double healthcareExpenses; 
	
	public NaturalPerson() {
		super();
	}
	
	public NaturalPerson(String name, Double annualIncome, Double healthcareExpenses) {
		super(name, annualIncome);
		this.healthcareExpenses = healthcareExpenses;
	}

	public Double getHealthcareExpenses() {
		return healthcareExpenses;
	}

	public void setHealthcareExpenses(Double healthcareExpenses) {
		this.healthcareExpenses = healthcareExpenses;
	}

	@Override
	public Double taxPaid() {
		if (super.getAnnualIncome() < 20000) { 
			if (healthcareExpenses > 0) { 
				return (super.getAnnualIncome() * 0.15) - (healthcareExpenses / 2);
			}
			else { 
				return super.getAnnualIncome() * 0.15;
			}
		}
		else { 
			if (healthcareExpenses > 0) { 
				return (super.getAnnualIncome() * 0.25) - (healthcareExpenses / 2);
			}
			else { 
				return super.getAnnualIncome() * 0.25;
			}
		}
	}
	
	
}
