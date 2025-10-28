package com.cs.inheritannce;

public class AbstractDemoImpl extends AbstractClassDemo {

	@Override
	public void startEnginee() {
		System.out.println("AbstractDemoImpl.startEnginee()");
	}

	@Override
	public void applyBrake() {
		System.out.println("AbstractDemoImpl.applyBrake()");
	}

	@Override
	public void playMusic() {
		System.out.println("AbstractDemoImpl.playMusic()");
	}

	@Override
	public void stopEnginee() {
		System.out.println("AbstractDemoImpl.stopEnginee()");
	}
	
	public static void main(String[] args) {
		
		
		AbstractClassDemo abstractClassDemo = new AbstractDemoImpl();
		abstractClassDemo.startEnginee();
		abstractClassDemo.applyBrake();
		abstractClassDemo.playMusic();
		abstractClassDemo.stopEnginee();
		
	}

}
