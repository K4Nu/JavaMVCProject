package com.tai.controllers;

import java.util.List;
import com.tai.to.UserTO;
import com.tai.entity.TUzytkownik;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.annotation.PostConstruct;

import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;

import javax.annotation.Resource;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.UserTransaction;
import com.tai.dao.TUzytkownikJpaController;
import javax.faces.application.FacesMessage;


@Named(value = "newJSFManagedBeanSession")
@SessionScoped
public class NewJSFManagedBeanSession implements Serializable {

    @PersistenceContext(name="ProjektTAIKusztalWojciechPU")
    private EntityManager em;
    @Resource
    private UserTransaction utx;
    
    java.util.List<UserTO> userToList = new java.util.ArrayList();
    
    public NewJSFManagedBeanSession() {
//        userToList.add(new UserTO(11,"","",false));
//        userToList.add(new UserTO(21,"","",false));
//        userToList.add(new UserTO(31,"","",false));
    }
    
    @PostConstruct
    public void refreshData() {
        EntityManagerFactory emf=Persistence.createEntityManagerFactory("ProjektTAIKusztalWojciechPU");
        TUzytkownikJpaController daneDao = new TUzytkownikJpaController(utx,emf);
        java.util.List<TUzytkownik> uzytkownikToListLokal = daneDao.findTUzytkownikEntities();
        if (uzytkownikToListLokal != null) {
            userToList.clear();
            for (TUzytkownik tUzytkownik:uzytkownikToListLokal) {
                userToList.add(
                        new UserTO(tUzytkownik.getId(),tUzytkownik.getImie(),tUzytkownik.getNazwisko(),false));
            }
        }
    }
    
    public List<UserTO> getUserToList() {
        return this.userToList;
    }
    
    public void setUserToList(List<UserTO> uzytkownikToList) {
        this.userToList = uzytkownikToList;
    }
    
    public void visibleChange(UserTO userTO) {
        int indexObject = userToList.indexOf(userTO);
        userToList.set(indexObject,userTO);
    }
    
    public void deleteRow(UserTO userTO) {
        int indexObject = userToList.indexOf(userTO);
        userToList.remove(indexObject);
    }
    
    public void addRow(UserTO userTO) {
        int indexObject = userToList.indexOf(userTO);
        int listSize = userToList.size();
        UserTO newRow = new UserTO(listSize+1,"","",true);
        userToList.add(indexObject+1,newRow);
    }
    
    public void sortAsc() {
    java.util.Comparator<UserTO> comparator = new java.util.Comparator<UserTO>() {
        @Override
        public int compare(UserTO a, UserTO b) {
            return a.getNazwisko().compareTo(b.getNazwisko());
        }
    };
    java.util.Collections.sort(userToList, comparator);
}

    public void sortDesc() {
        java.util.Comparator<UserTO> comparator = new java.util.Comparator<UserTO>() {
            @Override
            public int compare(UserTO a, UserTO b) {
                return b.getNazwisko().compareTo(a.getNazwisko());
            }
        };
        java.util.Collections.sort(userToList, comparator);
    }

    public void sendJSFErrorMessage(Exception ex) {
            javax.faces.context.FacesContext facesContext = javax.faces.context.FacesContext.getCurrentInstance();
            javax.servlet.ServletContext servletContext = (javax.servlet.ServletContext) facesContext.getExternalContext().getContext();
            servletContext.log(servletContext.getContextPath() + ":" + ex.toString());

            facesContext.addMessage(null, new FacesMessage(ex.toString()));
        }
}


