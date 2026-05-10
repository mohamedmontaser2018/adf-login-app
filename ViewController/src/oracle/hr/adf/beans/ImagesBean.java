package oracle.hr.adf.beans;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import javax.faces.event.ValueChangeEvent;

import org.apache.myfaces.trinidad.model.UploadedFile;
import java.io.IOException;
import java.io.InputStream;

import java.io.OutputStream;

import java.sql.SQLException;

import javax.faces.application.FacesMessage;

import javax.faces.application.ViewHandler;
import javax.faces.component.UIViewRoot;
import javax.faces.context.FacesContext;

import oracle.adf.model.BindingContext;
import oracle.adf.model.binding.DCIteratorBinding;
import oracle.adf.view.rich.component.rich.input.RichInputFile;

import oracle.adf.view.rich.util.ResetUtils;

import oracle.binding.AttributeBinding;
import oracle.binding.BindingContainer;

import oracle.jbo.domain.BlobDomain;

import org.apache.myfaces.trinidad.model.UploadedFile;
public class ImagesBean {
    private UploadedFile myFile;

    public ImagesBean() {
    }

    public void setMyFile(UploadedFile myFile) {
        this.myFile = myFile;
    }

    public UploadedFile getMyFile() {
        return myFile;
    }

    public String uploadingImage() {
        if (myFile != null) {
              
                       if (myFile.getFilename().toUpperCase().endsWith(".JPG") ||
                           myFile.getFilename().toUpperCase().endsWith(".PNG")) {
                     
                           //Access Attribute for update
                           BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
                               AttributeBinding attributeName = (AttributeBinding) bindingContainer.get("EmployeeImage");
                                   attributeName.setInputValue(createBlobDomain(myFile));
                                            // Access Iterator Binding for Commit
                    //   BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
                       DCIteratorBinding employeesDCBinding =
                                   (DCIteratorBinding) bindingContainer.get("Employees3Iterator");
                                       
                                   employeesDCBinding.getDataControl().commitTransaction();
                                   this.refreshPage();
                       
                       } else {
                         FacesMessage mesg = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Error !", "Error while uploading image file !");
                             FacesContext.getCurrentInstance().addMessage(null, mesg);
                           
                             }
                   }
                   return null;    
               }
          
          
          private BlobDomain createBlobDomain(UploadedFile file) {

                InputStream in = null;
                BlobDomain blobDomain = null;
                OutputStream out = null;

                try {
                    in = file.getInputStream();

                    blobDomain = new BlobDomain();
                    out = blobDomain.getBinaryOutputStream();
                    byte[] buffer = new byte[8192];
                    int bytesRead = 0;

                    while ((bytesRead = in.read(buffer, 0, 8192)) != -1) {
                        out.write(buffer, 0, bytesRead);
                    }
                    in.close();
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (SQLException e) {
                    e.fillInStackTrace();
                }

                return blobDomain;
            }
          
          
          private void refreshPage() {

               FacesContext fctx = FacesContext.getCurrentInstance();
               String refreshpage = fctx.getViewRoot().getViewId();
               ViewHandler ViewH = fctx.getApplication().getViewHandler();
               UIViewRoot UIV = ViewH.createView(fctx, refreshpage);
               UIV.setViewId(refreshpage);
               fctx.setViewRoot(UIV);

           }

    public void cvUploadFile(ValueChangeEvent valueChangeEvent) {
        if (valueChangeEvent.getNewValue() != null) {
                   //Get File Object from VC Event
                   UploadedFile fileVal = (UploadedFile) valueChangeEvent.getNewValue();
                   //Upload File to path
                  uploadFile(fileVal);
                  
                   // Reset inputFile component after upload
                   ResetUtils.reset(valueChangeEvent.getComponent());
        
               }
        
        
    }
    
    
    

    private void uploadFile(UploadedFile file) {
        
    String path = null;
        
    if (file != null) {
            // All uploaded files will be stored in below path
            path = "D://MyServer//EMPLOYEES//" + file.getFilename();
            
            BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
            AttributeBinding employeeImagePathAttribute =
                                     (AttributeBinding) bindingContainer.get("EmployeecvPath");
            employeeImagePathAttribute.setInputValue(path);
            System.out.println("Set InputValue");
            DCIteratorBinding employeeDCBinding = (DCIteratorBinding) bindingContainer.get("Employees3Iterator");
            
            employeeDCBinding.getDataControl().commitTransaction();

            InputStream inputStream = null;
            try {
                FileOutputStream out = new FileOutputStream(path);
                inputStream = file.getInputStream();
                byte[] buffer = new byte[10124];
                int bytesRead = 0;
                while ((bytesRead = inputStream.read(buffer, 0, 10124)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
                out.flush();
                out.close();
            } catch (Exception ex) {
                // handle exception
                ex.printStackTrace();
            } finally {
                try {
                    inputStream.close();
                }catch (IOException e) {
                }
            }

        }
     
    }


    public void downloadCV(FacesContext facesContext, OutputStream outputStream) {
        BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();

                    AttributeBinding employeeCvPathAttribute =
                        (AttributeBinding) bindingContainer.get("EmployeecvPath");

                    String employeeCvPath = (String) employeeCvPathAttribute.getInputValue();
         System.out.println("path : "+employeeCvPath);
        
                    File file = new File(employeeCvPath); 
                    FileInputStream fis;
             
                    try {
                                       
                        fis = new FileInputStream(file);

                                   byte[] buffer = new byte[10124];
                                 int bytesRead = 0;
                                 while ((bytesRead = fis.read(buffer, 0, 10124)) != -1) {
                                     outputStream.write(buffer, 0, bytesRead);
                                 }
                                 outputStream.flush();
                        
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    // outputStream.flush();

    }
}
