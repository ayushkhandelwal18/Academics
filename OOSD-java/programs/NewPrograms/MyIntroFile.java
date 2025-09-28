// import java.io.*;

// public class MyIntroFile {
//     public static void main(String[] args) {
//         try {
//             // FileWriter object banaya, file ka naam diya
//             FileWriter fw = new FileWriter("myintro.txt");

//             // Intro write kiya file mein
//             fw.write("Hi, my name is Ayush.\n");
//             fw.write("I am a 2nd-year ECE student at IIIT Kota.\n");
//             fw.write("I am passionate about full-stack development and startups.\n");
//             fw.write("I love building scalable and user-centric solutions.\n");

//             // File close ki
//             fw.close();

//             System.out.println("Intro successfully written to myintro.txt ✅");
//         } catch (Exception e) {
//             System.out.println("An error occurred ❌");
//             e.printStackTrace();
//         }
//     }
// }


//---------------method 2--------using throw------------------------------

import java.io.*;

public class MyIntroFile {
    public static void main(String[] args) throws IOException {
        // FileWriter object banaya, file ka naam diya
        FileWriter fw = new FileWriter("myintro.txt");

        // Intro write kiya file mein
fw.write(
    "Hi, my name is Ayush.\n" +
    "I am a 2nd-year ECE student at IIIT Kota.\n" +
    "I am passionate about full-stack development and startups.\n" +
    "I love building scalable and user-centric solutions.\n"
);
        // File close ki
        fw.close();

        System.out.println("Intro successfully written to myintro.txt ✅");
    }
}

