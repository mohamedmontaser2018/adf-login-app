package oracle.hr.adf.beans;

import java.io.Serializable;

import oracle.adf.model.BindingContext;

import oracle.adf.share.ADFContext;

import oracle.binding.BindingContainer;

import oracle.binding.OperationBinding;

import oracle.hr.adf.model.bc.classes.User;

public class LoginBean implements Serializable {
    public LoginBean() {
    }

    private String userName = "";
    private String password = "";
    private User user = null;


    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public String validateLogin() {
        BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
      OperationBinding loginOperation = bindingContainer.getOperationBinding("checkLogin");
 
       loginOperation.getParamsMap().put("userName",userName);
       loginOperation.getParamsMap().put("password", password);

          Boolean checkLogin = (Boolean) loginOperation.execute();   

          
    if(loginOperation.getErrors().isEmpty())
          if(checkLogin){
         
              user = (User) ADFContext.getCurrent().getSessionScope().get("USER");
              System.out.println("User Data on Session Bean : User Name = "+user.getUserName());
               return "Home-BTF";
                      }
               return null;
    }
}
