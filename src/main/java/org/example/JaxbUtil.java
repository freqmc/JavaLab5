package org.example;

import jakarta.xml.bind.*;
import java.io.File;
import java.util.ArrayList;

public class JaxbUtil {
    public static void writeStudentsToXml(ArrayList<Student> students, String filePath) {
        try {
            JAXBContext context = JAXBContext.newInstance(StudentList.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true); // Красивое форматирование
            StudentList studentList = new StudentList();
            studentList.setStudents(students);
            marshaller.marshal(studentList, new File(filePath));
            System.out.println("Файл " + filePath + " создан");

        } catch (JAXBException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Student> readStudentsFromXml(String filePath) {
        ArrayList<Student> students = new ArrayList<>();
        try {
            JAXBContext context = JAXBContext.newInstance(StudentList.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            StudentList studentList = (StudentList) unmarshaller.unmarshal(new File(filePath));
            students = new ArrayList<>(studentList.getStudents());
            System.out.println("Файл " + filePath + " прочитан");

        } catch (JAXBException e) {
            e.printStackTrace();
        }
        return students;
    }
}
