package homeautomationassignment;

import java.util.Scanner;

interface Controllable{
	void turnOn();
	void turnOff();
}
abstract class SmartDevice implements Controllable{
	private int deviceID;
	String deviceName;
	boolean powerStatus = false;
	public SmartDevice(int deviceID, String deviceName) {
		super();
		this.deviceID = deviceID;
		this.deviceName = deviceName;
	}
	@Override
	public void turnOff() {
		powerStatus = false;
		
	}
	@Override
	public void turnOn() {
		powerStatus = true;
		
	}
	
	abstract void operate();
	public int getDeviceID() {
		return deviceID;
	}
	public void setDeviceID(int deviceID) {
		this.deviceID = deviceID;
	}
	
}
class SmartLight extends SmartDevice  {
	String color = "white";
	public SmartLight(int deviceID, String deviceName) {
		super(deviceID, deviceName);
	}
	@Override
	void operate() {
		if(powerStatus == false) {
			turnOn();
			System.out.println("light are on");
		} else {
			turnOff();
			System.out.println("light are off");
		}
		
	}
}
class SmartFan extends SmartDevice{

	public SmartFan(int deviceID, String deviceName) {
		super(deviceID, deviceName);
	}
	@Override
	void operate() {
		if(powerStatus == false) {
			turnOn();
			System.out.println("fan is on");
		} else {
			turnOff();
			System.out.println("fan is off");
		}
		
	}
	
}
class SmartAC extends SmartDevice{

	public SmartAC(int deviceID, String deviceName) {
		super(deviceID, deviceName);
	}
	@Override
	void operate() {
		if(powerStatus == false) {
			turnOn();
			System.out.println("Ac is on");
		} else {
			turnOff();
			System.out.println("ac is off");
		}
	}
	
}

public class HomeAutomationEx {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		SmartLight light = new SmartLight(1, "my light");
		SmartFan fan = new SmartFan(2, "my fan");
		SmartAC ac = new SmartAC(3, "my ac");
		SmartDevice[] devices = {light, fan, ac};
		while(true) {
			System.out.println("enter device id 1:light 2:fan 3:ac");
			int choice = s.nextInt();
			for(SmartDevice n : devices) {
				if(n.getDeviceID() == choice) {
					n.operate();
				}
			}
		}
		

	}

}
