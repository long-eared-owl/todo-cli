package com.mob;

import org.apache.commons.cli.CommandLine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class.getName());

    private static File theFile;
    public static void main(String[] args) throws IOException {
        System.out.println("Hello and welcome!");

        CommandLine commandLine = com.mob.CliUtils.parseCommandLineOptions(args);
        if (commandLine == null) {
            System.out.println("Please provide the missing parameters.");
            return;
        } if (args[0].equals("add"))  {
            System.out.println("We are in the add section!");
            if(!Files.exists(Path.of("todo.txt"))){
                System.out.println("The file doesn't exists.");
                theFile = Files.createFile(Path.of("todo.txt")).toFile();
            }


        } if (commandLine.hasOption("remove"))  {
            removeFile();
        }
            else {
            System.out.println("Command line parameters are: " + Arrays.toString(commandLine.getArgs()));
        }
        com.mob.TodoCli todoCli = new com.mob.TodoCli(commandLine);
        todoCli.run();



    }



    static void removeFile() throws IOException {
        Files.deleteIfExists(Path.of("todo.txt"));
    }

}