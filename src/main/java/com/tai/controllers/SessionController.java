package com.tai.controllers;

import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import javax.inject.Inject;


@Named(value = "sessionController")
@SessionScoped
public class SessionController implements Serializable {
    
    String sessVariable = "Pobrane z kontrolera sesji!";
    private String nextViewAlias = "messagesAlias";
    
    @Inject
    ApplicationController applicationControllerReference;
    
    public SessionController() {
    }

    public String getSessVariable() {
        return sessVariable;
    }

    public void setSessVariable(String sessVariable) {
        this.sessVariable = sessVariable;
    }

    public ApplicationController getApplicationControllerReference() {
        return applicationControllerReference;
    }

    public void setApplicationControllerReference(ApplicationController applicationControllerReference) {
        this.applicationControllerReference = applicationControllerReference;
    }
    
    public String getDataFromReferenceComponent(){
        return applicationControllerReference.getApplicationVersion();
    }
    
    
    public String getNextViewAlias() {
        return nextViewAlias;
    }
    
    public String logout(){
        javax.faces.context.ExternalContext externalContext =
                javax.faces.context.FacesContext.getCurrentInstance().getExternalContext();
        externalContext.invalidateSession();
        return "/logoutWindow.xhtml?faces-redirect=true";
    }
    
}
