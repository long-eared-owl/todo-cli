package com.agfa.orbis.modules.pas;

import org.apache.commons.cli.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CliUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(CliUtils.class.getName());

    private CliUtils() {
        // left blank intentionally
    }

    public static CommandLine parseCommandLineOptions(String[] args) {
        CommandLineParser parser = new DefaultParser();
        Options options = CliUtils.generateOptions();
        try {
            return parser.parse(options, args);
        } catch (ParseException exp) {
            LOGGER.error("Something went wrong while parsing the command line arguments.");
        }
        return null;
    }

    public static Options generateOptions() {
        final Options options = new Options();
        Option help = new Option("h", "help", false, "print this message");
        options.addOption(help);
        Option verbose = new Option("v", "verbose", false, "be extra verbose");
        options.addOption(verbose);
        return options;
    }

}
