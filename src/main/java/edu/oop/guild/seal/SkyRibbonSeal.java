package edu.oop.guild.seal;

public class SkyRibbonSeal implements PackageSeal {
	// Applies label to package
	@Override
	public String apply(String label) {
		if (label == null) {
			throw new NullPointerException();
		}
		return "☁ " + label + " ☁";
	}

	// Gets seal durability
	@Override
	public int durability() {
		return 7;
	}	
}
