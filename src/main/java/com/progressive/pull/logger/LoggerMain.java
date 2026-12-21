package com.progressive.pull.logger;

import org.apache.log4j.Logger;
import org.apache.log4j.Level;

public class LoggerMain {
	
    // Create Logger
    private static final Logger logger =
            Logger.getLogger(LoggerMain.class);

	public static void main(String[] args) {

		
        // Set logging level
        logger.setLevel(Level.DEBUG);

        // Log messages
        logger.debug("This is a DEBUG message");
        logger.info("GreenField application started");
        logger.warn("This is a WARNING message");
        logger.error("This is an ERROR message");
        logger.fatal("This is a FATAL message");

        System.out.println("Application completed.");

	}

}
