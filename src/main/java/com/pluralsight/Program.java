package com.pluralsight;

import java.io.*;
public class Program
{
    public static void main(String args[])
    {
        try
        {
// create a FileReader object connected to the File
            String employees;
            FileReader fileReader = new FileReader("Goldilocks.txt");
// create a BufferedReader to manage input stream
            BufferedReader bufReader = new BufferedReader(fileReader);
            String input;
// read until there is no more data
            while((input = bufReader.readLine()) != null) {
                System.out.println(input);
            }
// close the stream and release the resources
        }
        catch(IOException e) {
// display stack trace if there was an error
            e.printStackTrace();
        }
    }
}