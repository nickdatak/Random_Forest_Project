package data;

import java.io.IOException;
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

//loads data, we took it from phase 1, but a lot of methods were adjusted so javadoc we wrote back that is no longer relevant

//everything you need is written in the comments below



public class DataLoader {

    private List<student> students;
    private List<String> courseNames;
    private String gradesFilePath;
    private String studentInfoFilePath;

    public DataLoader(String gradesFilePath, String studentInfoFilePath) {
        this.gradesFilePath = gradesFilePath;
        this.studentInfoFilePath = studentInfoFilePath;
        this.students = new ArrayList<>();
        this.courseNames = new ArrayList<>();
    }

    public void loadData() throws IOException {
        try {
            loadGradesFromCsv();
            loadStudentInfoFromCsv();
        } catch (IOException e) {
            System.err.println("Error loading data: " + e.getMessage());
            throw e;
        }
    }

    private void loadGradesFromCsv() throws FileNotFoundException {
        File file = new File(gradesFilePath);
        Scanner scanner = new Scanner(file);
        int lineNumber = 0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            lineNumber++;
            String[] parts = line.split(",");
            //COURSES HERE
            if (lineNumber == 1) {
                for (int i = 1; i < parts.length; i++) {
                    courseNames.add(parts[i].trim());
                }
            } else {

                //so simply how this thing works: we loop through each student (we create an object) and then we loop thorugh each grade of the mentioned student; after everything we add student to the list

                //GRADES FOR STUDNETS THAT WE PUT INTO STUDENT OBJECTS HERE
                String studentId = parts[0].trim();
                student student = new student(studentId);

                // Parse grades for each course
                for (int i = 1; i < parts.length; i++) {
                    String gradeStr = parts[i].trim();
                    Double grade = null;

                    // Handle NGs: IMPORTANT examiners told us not to use -1, so we are not using it anymore because we are not smarter than examiners
                    if (!gradeStr.equals("NG") && !gradeStr.isEmpty()) {
                        try {
                            grade = Double.parseDouble(gradeStr);
                        } catch (NumberFormatException e) {
                            System.err.println("Warning: Invalid grade '" + gradeStr +
                                    "' for student " + studentId);
                        }
                    }
                    if (i - 1 < courseNames.size()) {
                        student.addGrade(courseNames.get(i - 1), grade);
                    }}
                students.add(student);
            }}}


    private void loadStudentInfoFromCsv() throws FileNotFoundException {
        File file = new File(studentInfoFilePath);
        Scanner scanner = new Scanner(file);
        int lineNumber = 0;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            lineNumber++;

            if (lineNumber == 1) {
                continue;
            }
            //an array that is split by comma like everywhere else pretty much
            String[] parts = line.split(",");
            String studentId = parts[0].trim();
            student student = findStudentById(studentId);

            if (student != null && parts.length >= 6) {
                student.setQuantumCoherenceThreshold(parts[1].trim());
                student.setSymbioticNetworkCompatibility(parts[2].trim());
                student.setAstroTemporalDriftResistance(parts[3].trim());

                // Parse psionic interference (it's double unfortunately)
                try {
                    Double psionicValue = Double.parseDouble(parts[4].trim());
                    student.setPsionicInterferenceTolerance(psionicValue);
                } catch (NumberFormatException e) {
                    System.err.println("Something does not work");
                }
                student.setBioLuminalTransmission(parts[5].trim());
            }}
    }

    private student findStudentById(String studentId) {
        //this is probably the most ineffective thing I have written , buuut we are not here for efficiency right
        for (student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    public List<student> getAllStudents() {
        return new ArrayList<>(students);  // Return copy not to damage the list (we covered why in the lecture)
    }

    public List<String> getCourseNames() {
        return new ArrayList<>(courseNames);  // Return copy for the same reaso
    }


    public int getTotalStudents() {
        return students.size();
    }

    public int getTotalCourses() {
        return courseNames.size();
    }

}
