package org.example.IOStream;


import java.io.*;

public class TestStream {
    public static void main(String[] args) throws IOException {
        /*low level classes
            InputStream
            OutputStream
            FileInputStream
            FileOutputStream


        High level classes

            BufferedReader
            BufferedWriter
            ObjectInputStream
            ObjectOutputStream
            PrintStream
            PrintWriter
            DataOutputStream --> Serializable
            DataInputStream  --> Serializable

         */

        // read data frm console
/*
        InputStreamReader reader = new InputStreamReader(System.in);
        BufferedReader dis = new BufferedReader(reader);

        String line = dis.readLine();

        System.out.println(line);
        */


    // BufferReader --> Reader --> FileInputStream /FileReader
        // BufferWriter --> Writer


//        try(Writer w = new FileWriter("test.txt",true);
//            BufferedWriter writer=new BufferedWriter(w);)
//        {
//            writer.write("x is equal = ");
//            writer.write(String.valueOf(10*100) );
//            writer.write("dhjw\n");
////            writer.flush();
////            writer.close();
//        }
//        catch (IOException e)
//        {
//            e.printStackTrace();
//        }






        Reader r = new FileReader("test.txt");
        BufferedReader reader=new BufferedReader(r);

        Integer x;
        String line;
        int i=0;
        while (( line=reader.readLine())!=null)
        {
            i++;
            System.out.println("line : "+line);
            if(i==5)
                break;
        }



    }
}
