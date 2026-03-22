package com.example.agent.tools;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;

public class Tools {
	 public static String calculator(String input) {
	        try {
	            ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
	            return engine.eval(input).toString();
	        } catch (Exception e) {
	            return "Error";
	        }
	    }

	    public static String saveNote(String note) {
	        return "Note saved: " + note;
	    }

		
}
