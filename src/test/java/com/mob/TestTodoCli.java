package com.mob;


import org.junit.Assert;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestTodoCli {

    @Test
    public void testInfo(){
        Assert.assertEquals(true, true);
    }
    @Test
    public void testFileExists() throws IOException {
        //List<String> todos = new ArrayList<>();
        //Assert.assertTrue(Files.exists(Path.of("todo.txt")));
    }
    @Test
    public void testAnotherFile() throws IOException {
        Assert.assertTrue(Files.exists(Path.of("todo.txt")));
    }

    @Test
    public void testMain() throws IOException {
        Main.main(new String[]{"add"});
        Assert.assertTrue(Files.exists(Path.of("todo.txt")));
    }
}
