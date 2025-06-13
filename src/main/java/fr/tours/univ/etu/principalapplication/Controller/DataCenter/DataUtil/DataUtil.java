package fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataManager.DataManager;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.FileManager.FileManager;
import javafx.scene.control.TableView;

import java.io.File;
import java.util.ArrayList;

/**
 * DataUtil, utility class used to <i>serialize</i> and <i>deserialize</i> data<br>
 * respectively in and from file.
 *
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class DataUtil {

    /**
     * Path to the settings serialized file.
     * */
    public static final String SETTING_PATH = "CompanyData" + File.separator + "settings.ser";

    /**
     * Path to the employee serialized file.
     * */
    public static final String EMPLOYEE_PATH = "CompanyData" + File.separator + "employee.ser";

    /**
     * Path to the employee UUID not send to Pointing Application file.
     * */
    public static final String UUID_EMPLOYEE_NOT_SEND_PATH = "CompanyData" + File.separator + "employeeUuidNotSend.ser";


    /**
     * Path to the delete employee UUID not send to Pointing Application file.
     * */
    public static final String DELETE_UUID_EMPLOYEE_NOT_SEND_PATH = "CompanyData" + File.separator + "deleteEmployeeUuidNotSend.ser";


    /**
     * Path to the update employee UUID not send to Pointing Application file.
     * */
    public static final String UPDATE_UUID_EMPLOYEE_NOT_SEND_PATH = "CompanyData" + File.separator + "updateEmployeeUuidNotSend.ser";

    /**
     * Path to the department serialized file.
     * */
    public static final String DEPARTMENT_PATH = "CompanyData" + File.separator + "Department" + File.separator + "department.ser";

    /**
     * Path to the hire info serialized file.
     * */
    public static final String HIRE_INFO_PATH = "CompanyData" + File.separator + "HireInfo" + File.separator + "hireInfo.ser";


    /**
     * Path to the payment slip info serialized file.
     * */
    public static final String PAYMENT_SLIP_INFO_PATH = "CompanyData" + File.separator + "HireInfo" + File.separator + "paymentSlip.ser";


    /**
     * Path to the check In/Out serialized file.
     * */
    public static final String CHECK_IN_OUT_PATH = "CompanyData" + File.separator + "CheckInOutData" + File.separator + "checkInOut.ser";


    /**
     * Path to the check In/Out issues serialized file.
     * */
    public static final String CHECK_IN_OUT_ISSUES_PATH = "CompanyData" + File.separator + "CheckInOutData" + File.separator + "checkInOutIssues.ser";


    /**
     * Path to the new employee or department issues serialized file.
     * */
    public static final String NEW_EMPLOYEE_OR_Department_ISSUES = "CompanyData" + File.separator + "IssuesData" + File.separator + "newEmployeeOrDepartmentIssues.ser";



    /**
     * Path to the reset checkInOut serialized file.
     * */
    public static final String PATH_TO_RESET = "CompanyData" + File.separator + "ResetData" + File.separator + "resetCheckInOut.csv";

    /**
     * Path to the reset checkInOutIssue serialized file.
     * */
    public static final String PATH_TO_RESET_CHECK_IN_OUT_ISSUE = "CompanyData" + File.separator + "ResetData" + File.separator + "resetCheckInOutIssue.csv";

    /**
     * Path to the delete employee serialized file.
     * */
    public static final String DELETE_EMPLOYEE = "CompanyData"+ File.separator + "DeleteEmployee" + File.separator + "deleteEmployee.ser";

    /**
     * Path to the initial employee serialized file.
     * */
    public static final String INITIAL_COMPANY_EMPLOYEE = "CompanyData"+ File.separator + "InitialCompanyData" + File.separator + "initialEmployee.ser";

    /**
     * Path to the initial department serialized file.
     * */
    public static final String INITIAL_COMPANY_DEPARTMENT = "CompanyData"+ File.separator + "InitialCompanyData" + File.separator + "initialDepartment.ser";

    /**
     * Path to all company department serialized file.
     * */
    public static final String ALL_COMPANY_DEPARTMENT = "CompanyData"+ File.separator + "RootData" + File.separator + "allCompanyDepartment.ser";

    /**
     * Path to all company employee serialized file.
     * */
    public static final String ALL_COMPANY_EMPLOYEE = "CompanyData"+ File.separator + "RootData" + File.separator + "allCompanyEmployee.ser";


    /**
     * Path to all company data serialized file.
     * */
    public static final String ALL_COMPANY_DATA = "CompanyData"+ File.separator + "RootData" + File.separator + "allCompanyData.ser";


    /**
     * Path to all company delete employee serialized file.
     * */
    public static final String COMPANY_DELETE_EMPLOYEE = "CompanyData"+ File.separator + "BackUpData" + File.separator + "companyDeleteEmployee.ser";

    /**
     * Path to all company delete department serialized file.
     * */
    public static final String COMPANY_DELETE_DEPARTMENT = "CompanyData"+ File.separator + "BackUpData" + File.separator + "companyDeleteDepartment.ser";

    /**
     * Path to all company employee checkInOut serialized file.
     * */
    public static final String COMPANY_EMPLOYEE_CHECK_IN_OUT_BACK_UP = "CompanyData"+ File.separator + "BackUpData" + File.separator + "companyEmployeeCheckInOutBackUp.ser";




    /**
     * Instance of DataManager.
     * */
    private static final DataManager dataManager = new DataManager(FileManager.getInstance());

    /**
     * Method used to <i>serialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param data : T.
     * @param path : String representing the path.
     * */
    public static <T> void serialize(T data,String path){
        dataManager.serialize(data,path);
    }

    /**
     * Method used to <i>deserialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @return ArrayList
     * */
    public static <T> ArrayList<T> deserialize(String path){
        return dataManager.deserialize(path);
    }


    /**
     * Method used to <i>deserialize and serialize</i> data in a specific file.
     * @param <T> : Generic type.
     * @param data : T.
     * @param path : String representing the path.
     * */
    public static <T> void loadAndSaveData(T data,String path){
        ArrayList<T> listToSerialize = new ArrayList<>();
        ArrayList<T> list = DataUtil.deserialize(path);

        if (list != null && !list.isEmpty()){
            listToSerialize.addAll(list);
        }

        listToSerialize.add(data);

        DataUtil.serialize(listToSerialize,path);

    }

    /**
     * Method used to <i>deserialize and serialize</i> collection data in a specific file.
     * @param <T> : Generic type.
     * @param data : ArrayList
     * @param path : String representing the path.
     * */
    public static <T> void loadAndSaveDataCollection(ArrayList<T> data,String path){
        ArrayList<T> listToSerialize = new ArrayList<>();
        ArrayList<T> list = DataUtil.deserialize(path);

        if (list != null && !list.isEmpty()){
            listToSerialize.addAll(list);
        }

        listToSerialize.addAll(data);

        DataUtil.serialize(listToSerialize,path);

    }

    /**
     * Method used to <i>export</i> data in a specific <code>csv</code> file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @param tableView : TableView
     * */
    public static <T> void exportDataInCsvFormat(String path, TableView<T> tableView){
        dataManager.exportInCsvFormat(path,tableView);
    }

    /**
     * Method used to <i>import</i> data from a specific <code>csv</code> file.
     * @param <T> : Generic type.
     * @param path : String representing the path.
     * @return ArrayList
     * */
    public static <T> ArrayList<T> readImportData(String path){
        return dataManager.readImportData(path);
    }

    /**
     * Close inputStream for serialisation.
     * */
    public static void closeInputStream(){
        dataManager.closeInputStream();
    }

    /**
     * Close outputStream for serialisation.
     * */
    public static void closeOutputStream(){
        dataManager.closeOutputStream();
    }

}
