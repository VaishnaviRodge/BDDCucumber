package Common_Methods;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Utilities {
    public static File createFolder(String folderName) {
        String projectDir = System.getProperty("user.dir");
        System.out.println(projectDir);

        File folder = new File(projectDir + "\\APILogs\\" + folderName);

        if (folder.exists()) {
            System.out.println(folderName + " already exists in current project " + projectDir);
        } else {
            System.out.println(folderName + " doesnt exists in current project " + projectDir);
            folder.mkdir();
            System.out.println(folderName + " is created in current project " + projectDir);
        }

        return folder;

    }

    public static void createLogFile(String fileName, File fileLocation, int Statuscode, String endpoint,
                                     String requestBody, String responseHeader, String responseBody) throws IOException {

        File newTextFile = new File(fileLocation + "\\" + fileName + ".txt");
        System.out.println("File is created is :" + newTextFile.getName());

        FileWriter writeData = new FileWriter(newTextFile);

        writeData.write("Status code is : \n" + Statuscode + "\n\n");
        writeData.write("Endpoint is : \n" + endpoint + "\n\n");
        writeData.write("Request Body is : \n" + requestBody + "\n\n");
        writeData.write("Response Header is : \n" + responseHeader + "\n\n");
        writeData.write("Response Body is : \n" + responseBody);

        writeData.close();

    }
}
