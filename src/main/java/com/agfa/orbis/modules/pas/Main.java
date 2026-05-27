package com.agfa.orbis.modules.pas;

import org.apache.commons.cli.CommandLine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;

public class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class.getName());

    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        CommandLine commandLine = CliUtils.parseCommandLineOptions(args);
        if (commandLine == null) {
            System.out.println("Please provide the missing parameters.");
            return;
        } else {
            System.out.println("Command line parameters are: " + Arrays.toString(commandLine.getArgs()));
        }
        TodoCli todoCli = new TodoCli(commandLine);
        todoCli.run();

    }
}