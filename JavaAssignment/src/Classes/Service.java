package Classes;

import java.io.Serializable;

public class Service implements Serializable {
	private int id;
	private double oilChange;
	private double wheelAlignment;
	private double brakeService;
	private double engineRepair;
	private double suspensionAdjustment;
	private double airConditioning;
	private DateTime dateTime;
	
	public final static int normalServiceHours = 1;
	public final static int majorServiceHours = 3;
	
	public Service(int id, double oilChange, double wheelAlignment, double brakeService,
			double engineRepair, double suspensionAdjustment, double airConditioning) {
		this.setId(id);
		this.setOilChange(oilChange);
		this.setWheelAlignment(wheelAlignment);
		this.setBrakeService(brakeService); //
		
		this.setengineRepair(engineRepair);
		this.setSuspensionAdjustment(suspensionAdjustment);
		this.setAirConditioning(airConditioning);
		this.setDateTime(new DateTime());
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getOilChange() {
		return oilChange;
	}

	public void setOilChange(double oilChange) {
		this.oilChange = oilChange;
	}

	public double getWheelAlignment() {
		return wheelAlignment;
	}

	public void setWheelAlignment(double wheelAlignment) {
		this.wheelAlignment = wheelAlignment;
	}

	public double getBrakeService() {
		return brakeService;
	}

	public void setBrakeService(double brakeService) {
		this.brakeService = brakeService;
	}

	public double getengineRepair() {
		return engineRepair;
	}

	public void setengineRepair(double engineRepair) {
		this.engineRepair = engineRepair;
	}

	public double getSuspensionAdjustment() {
		return suspensionAdjustment;
	}

	public void setSuspensionAdjustment(double suspensionAdjustment) {
		this.suspensionAdjustment = suspensionAdjustment;
	}

	public double getAirConditioning() {
		return airConditioning;
	}

	public void setAirConditioning(double airConditioning) {
		this.airConditioning = airConditioning;
	}
	
	public double getNormalServicePrice() {
		return oilChange + wheelAlignment + brakeService;
	}
	
	public double getMajorServicePrice() {
		return engineRepair + suspensionAdjustment + airConditioning;
	}

	public DateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(DateTime dateTime) {
		this.dateTime = dateTime;
	}
}
