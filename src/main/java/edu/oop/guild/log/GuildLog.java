package edu.oop.guild.log;
import java.util.*;

public class GuildLog {
	//initializing varibles
	private static final GuildLog INSTANCE = new GuildLog();
    private final List<String> entries = new ArrayList<>();
    
    //no arg constructor
    private GuildLog() {
    }
    
    //Singleton access method (instead of GuildLog log = new GuildLog();)
    public static GuildLog getInstance() {
        return INSTANCE;
    }
    
    //other contructor methods
    public void record(String entry) {
    	entries.add(entry);
    }
    
    public List<String> entries(){
    	return entries;
    }
    public void clear() {
    	entries.clear();
    }
    
    public int size() {
    	return entries.size();
    }

    
	

}
