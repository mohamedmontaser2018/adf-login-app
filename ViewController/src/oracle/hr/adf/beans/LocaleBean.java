package oracle.hr.adf.beans;

import java.io.Serializable;

import java.util.Locale;

import javax.faces.application.ViewHandler;
import javax.faces.component.UIViewRoot;
import javax.faces.context.FacesContext;

public class LocaleBean implements Serializable {
    public LocaleBean() {
    }

    private String locale = "en";

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getLocale() {
        return locale;
    }


    public String changeLocaleEnglish() {
        this.setLocale("en");
        FacesContext fc=FacesContext.getCurrentInstance();
        fc.getViewRoot().setLocale(new Locale(locale));
        refreshPage();
        return null;
    }

    public String changeLocaleArabic() {

        this.setLocale("ar");
        FacesContext fc=FacesContext.getCurrentInstance();
        fc.getViewRoot().setLocale(new Locale(locale));
        refreshPage();
        return null;
    }
    
    private void refreshPage() {

             FacesContext fctx = FacesContext.getCurrentInstance();
             String refreshpage = fctx.getViewRoot().getViewId();
             ViewHandler ViewH = fctx.getApplication().getViewHandler();
             UIViewRoot UIV = ViewH.createView(fctx, refreshpage);
             UIV.setViewId(refreshpage);
             fctx.setViewRoot(UIV); 

         }
    
}
