//import java.io.File;
//import java.io.FileNotFoundException;
//import java.util.Scanner;
//
//public class OldCode {
//
//
//    //        long password = 0L;
////        int numEven = 0;
////        int numOdd = 0;
//
////        String[] originString = new String[29];
//
////        File myFile = new File("day2.txt");
////
////        try (Scanner myReader =  new Scanner(myFile)) {
////            while (myReader.hasNextLine()) {
////                String data = myReader.nextLine();
////                String[] originString = data.split(",");
////                System.out.println(Arrays.toString(originString));
////
////                System.out.println(originString.length);
//
////                for (int i = 0; i <= originString.length - 1; i++) {
////                    String range = originString[i];
////                    String[] split = range.split("-");
////                    String start = split[0];
////                    String end = split[1];
////                    long begin = Long.parseLong(start);
////                    long ending = Long.parseLong(end);
//
////                    System.out.println(begin);
//
////                    for (long j = begin; j <= ending; j++) {
////                        String stringJ = String.valueOf(j);
////
////                        int length = stringJ.length();
////
////                        if (length % 2 == 0) {
////                            String frontHalf = stringJ.substring(0, stringJ.length()/2);
////                            String backHalf = stringJ.substring(stringJ.length()/2);
////
////                            if (frontHalf.equals(backHalf)){
////                                System.out.println(stringJ);
//////                                System.out.println(frontHalf + " " + backHalf);
//////                                System.out.println(true);
////                                password+= Long.parseLong(stringJ);
////
////
////                            }
////
////                        }
////                        else {
////                            char firstChar = stringJ.charAt(0);
////                            for (int k = 1; k < stringJ.length(); k++) {
////                                if (stringJ.charAt(k) != firstChar){
////                                    break;
////                                }
////                                if (k == stringJ.length()-1){
////                                    System.out.println(stringJ);
////                                    password += Long.parseLong(stringJ);
////                                }
////
////                            }
////
////                        }
////                    }
////
////                }
//////                System.out.println(numEven);
////                System.out.println(password);
////            }
////        }catch (FileNotFoundException e) {
////            System.out.println("An error occured.");
////            e.printStackTrace();
////        }
//
////        int currentDialNum = 50;
////        int password = 0;
////        int passwordRotation = 0;
////
////
////        File myFile = new File("filename.txt");
////
////        try (Scanner myReader =  new Scanner(myFile)) {
////            while (myReader.hasNextLine()) {
////                String data = myReader.nextLine();
//////                System.out.println(data);
////                String rotation = data.substring(0, 1);
//////                System.out.println(rotation);
////                String rotateNumString = data.substring(1);
////                int rotationNumber = Integer.parseInt(rotateNumString);
//////                System.out.println(rotationNumber);
////
////                if (rotation.equals("L")) {
////                    if (rotationNumber > 100) {
////                        passwordRotation += rotationNumber/100;
////                        while (rotationNumber >= 100){
////                            rotationNumber-=100;
////                        }
////                    }
////                    currentDialNum -= rotationNumber;
////                    System.out.println("current after " +currentDialNum);
////                    while (currentDialNum < 0) {
////                        if (currentDialNum == -rotationNumber){
////                            passwordRotation--;
////                        }
////                        currentDialNum += 100;
////                        if (currentDialNum != 0) {
////                            passwordRotation++;
////                        }
////                    }
////                    if (currentDialNum == 0) {
////                        password++;
////                        System.out.println("After Lands on 0 " + password);
////                    }
//    ////                    System.out.println(currentDialNum);
////                }
////
////                if (rotation.equals("R")) {
////                    if (rotationNumber > 100) {
////                        passwordRotation += rotationNumber/100;
////                        while (rotationNumber >= 100){
////                            rotationNumber-=100;
////                        }
////                    }
////                    currentDialNum += rotationNumber;
////                    System.out.println("current after " +currentDialNum);
////                    while (currentDialNum > 99) {
////                        if (currentDialNum != 100) {
////                            passwordRotation++;
////                        }
////                        currentDialNum -= 100;
////                    }
////                    if (currentDialNum == 0) {
////                        password++;
////                    }
////                }
////
////            }
////        }catch (FileNotFoundException e) {
////            System.out.println("An error occured.");
////            e.printStackTrace();
////        }
////
////        System.out.println(password);
////        System.out.println(passwordRotation);
////        System.out.println(password + passwordRotation);
//
//    int voltageOne = 0;
//    int voltageTwo = 0;
//    int positionOne = 0;
//    int positionTwo = 0;
//    int finalVoltage = 0;
//
//    File newFile = new File("day3.txt");
//
//        try (
//    Scanner myReader = new Scanner(newFile)) {
//        while (myReader.hasNextLine()) {
//            String data = myReader.nextLine();
//            System.out.println(data);
//            voltageOne = 0;
//            voltageTwo = 0;
//            for (int i = 0; i < data.length(); i++) {
//                int i1 = Integer.parseInt(String.valueOf(data.charAt(i)));
//                if (i1 >= voltageOne) {
//                    voltageTwo = voltageOne;
//                    voltageOne = i1;
//                    positionOne = i;
//                }
//                while (i1 < voltageOne && i1 > voltageTwo){
//                    voltageTwo = i1;
//                    positionTwo = i;
//                }
//            }
//            if (positionOne < positionTwo){
//                voltageOne *= 10;
//                finalVoltage = voltageOne + voltageTwo;
//            }else {
//                voltageTwo *= 10;
//                finalVoltage = voltageTwo + voltageOne;
//            }
//            System.out.println("One " +voltageOne);
//            System.out.println("Position " +positionOne);
//            System.out.println("Two " +voltageTwo);
//            System.out.println("Position " +positionTwo);
//
//            System.out.println(finalVoltage);
//        }
//    }catch (FileNotFoundException e) {
//        System.out.println("An error occured.");
//        e.printStackTrace();
//    }
//
//    public OldCode() throws FileNotFoundException {
//    }
//}
//
