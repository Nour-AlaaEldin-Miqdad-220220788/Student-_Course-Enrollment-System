
package controller;

import Models.Enrollment;
import dao.EnrollmentDAO;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

public class EnrollmentController implements Initializable {

    @FXML private TextField txtStudentId;
    @FXML private TextField txtCourseId;
    @FXML private DatePicker dpEnrollmentDate;
    @FXML private TableView<Enrollment> tvEnrollments;
    @FXML private TableColumn<Enrollment, String> colStudentId;
    @FXML private TableColumn<Enrollment, String> colCourseId;
    @FXML private TableColumn<Enrollment, LocalDate> colDate;

    private EnrollmentDAO dao;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        dao = new EnrollmentDAO();
        
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colCourseId.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("enrollmentDate"));
        loadData();
    }

    private void loadData() {
        tvEnrollments.setItems(FXCollections.observableArrayList(dao.getAllEnrollments()));
    }
@FXML
    private void handleAdd(ActionEvent event) {
        if (txtStudentId.getText().isEmpty() || txtCourseId.getText().isEmpty() || dpEnrollmentDate.getValue() == null) {
            showAlert("تنبيه", "يرجى تعبئة كافة الحقول!");
            return;
        }
   
        Enrollment en = new Enrollment();
        en.setStudentId(txtStudentId.getText().trim());
        en.setCourseId(txtCourseId.getText().trim());
        en.setEnrollmentDate(dpEnrollmentDate.getValue());

        if (dao.addEnrollment(en)) {
            loadData();
            clearFields();
        } else {
            showAlert("تنبيه", "الطالب مسجل بالفعل في هذا المساق.");
        }
    }

    @FXML
    private void handleUpdate(ActionEvent event) {
        Enrollment selected = tvEnrollments.getSelectionModel().getSelectedItem();
        if (selected != null && dpEnrollmentDate.getValue() != null) {
       
            selected.setEnrollmentDate(dpEnrollmentDate.getValue());
            if (dao.updateEnrollment(selected)) {
                loadData();
                clearFields();
            }
        } else {
            showAlert("تنبيه", "من الجدول لتعديله اختر سجلاً.");
        }
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        Enrollment selected = tvEnrollments.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "هل تريد حذف هذا التسجيل؟", ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().get() == ButtonType.YES) {
              
                if (dao.deleteEnrollment(selected)) {
                    loadData();
                    clearFields();
                }
            }
        }
    }
    @FXML private void handleClear(ActionEvent event) { clearFields(); }

    private void clearFields() {
        txtStudentId.clear(); txtCourseId.clear(); dpEnrollmentDate.setValue(null);
        txtStudentId.setEditable(true); txtCourseId.setEditable(true);
    }

    private void showAlert(String title, String content) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title); a.setHeaderText(null); a.setContentText(content);
        a.showAndWait();
    }
}