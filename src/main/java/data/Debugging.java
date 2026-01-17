package data;

import java.util.List;


//this is non-relevant class that was made just to check whether we are loading data properly and that everything in the datafolder wroks correctly
//it uses the print method from the dataset class




public class Debugging {

    private DataLoader loader;
    public Debugging(DataLoader loader) {
        this.loader = loader;
    }

    public static void main(String[] args) {
        try {
            String gradesPath = "src/main/resources/CurrentGrades.csv";
            String infoPath = "src/main/resources/StudentInfo.csv";

            DataLoader loader = new DataLoader(gradesPath, infoPath);
            loader.loadData();


            Debugging debugger = new Debugging(loader);
            debugger.debugWithRealData("Dark Energy"); // For example here

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void debugWithRealData(String targetSubject) {
        System.out.println("Generating dataset for target: " + targetSubject);
        List<student> allStudents = loader.getAllStudents();
        List<String> allCourses = loader.getCourseNames();
        DatasetConverter converter = new DatasetConverter();
        Dataset ds = converter.convertForSubject(allStudents, targetSubject, allCourses);
        ds.print();
    }
}