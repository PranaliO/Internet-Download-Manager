package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.example.Models.FileInfo;
import org.example.config.AppConfig;

import java.io.File;

public class DownloadManager {
    @FXML
    private TableView<FileInfo> tableView;

    @FXML
    private TextField UrlTextField;

    public int  index = 0;

//    @FXML
//    void DownloaderClicked(ActionEvent event) {
//        String Url = UrlTextField.getText().trim();
//        String filename = Url.substring(Url.lastIndexOf("/")+1);
//        String status="STARTING";
//        String action = "OPEN";
//        String path = AppConfig.DOWNLOAD_PATH+ File.separator+filename;
//        FileInfo file=new FileInfo((index+1)+ "", filename, Url, status, action, path);
//        this.index=this.index+1;
//        DownloadThread thread = new DownloadThread(file, this);
//        this.tableView.getItems().add(Integer.parseInt(file.getIndex())-1, file);
//        thread.start();
//        this.UrlTextField.setText("");
//
//
//    }
@FXML
void DownloaderClicked(ActionEvent event) {

    String url = UrlTextField.getText().trim();

    // Auto-fix URL if protocol missing
    if (!url.startsWith("http://") && !url.startsWith("https://")) {
        url = "https://" + url;
    }

    String filename = url.substring(url.lastIndexOf("/") + 1);

    String status = "STARTING";
    String action = "OPEN";

    String path = AppConfig.DOWNLOAD_PATH + File.separator + filename;

    FileInfo file = new FileInfo(
            String.valueOf(index + 1),
            filename,
            url,
            status,
            action,
            path
    );

    index++;

    tableView.getItems().add(file);

    DownloadThread thread = new DownloadThread(file, this);
    thread.start();

    UrlTextField.clear();
}

    public void updateUI(FileInfo metaFile){
        System.out.println(metaFile);
        FileInfo fileInfo = this.tableView.getItems().get(Integer.parseInt(metaFile.getIndex())-1);
        fileInfo.setStatus(metaFile.getStatus());
        this.tableView.refresh();
        System.out.println("-----------------------------------");

    }
    @FXML
    public void initialize(){
        System.out.println("View initialized");

        TableColumn<FileInfo, String>  sn = (TableColumn<FileInfo, String>) this.tableView.getColumns().get(0);
        sn.setCellValueFactory(p->{
            return p.getValue().indexProperty();
        });

        TableColumn<FileInfo, String>  filename = (TableColumn<FileInfo, String>) this.tableView.getColumns().get(1);
        filename.setCellValueFactory(p->{
            return p.getValue().nameProperty();
        });

        TableColumn<FileInfo, String>  Url = (TableColumn<FileInfo, String>) this.tableView.getColumns().get(2);
        Url.setCellValueFactory(p->{
            return p.getValue().UrlProperty();
        });

        TableColumn<FileInfo, String>  status = (TableColumn<FileInfo, String>) this.tableView.getColumns().get(3);
        status.setCellValueFactory(p->{
            return p.getValue().statusProperty();
        });

        TableColumn<FileInfo, String>  action = (TableColumn<FileInfo, String>) this.tableView.getColumns().get(4);
        action.setCellValueFactory(p->{
            return p.getValue().actionProperty();
        });

    }


}
