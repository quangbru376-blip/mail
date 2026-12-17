package com.murach.DAO;

import com.murach.business.User;
import jakarta.persistence.*;

import java.security.cert.TrustAnchor;

public class UserDB {
    public static void insert(User user) {
        EntityManager em = DBUtils.getEntityManagerFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        trans.begin();
        try{
            em.persist(user);
            trans.commit();
        } catch (Exception e){
            System.err.println(e);
        } finally {
            em.close();
        }
    }

    public static void update(User user) {
        EntityManager em = DBUtils.getEntityManagerFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        trans.begin();
        try{
            em.merge(user);
            trans.commit();
        }  catch (Exception e){
            System.err.println(e);
        } finally {
            em.close();
        }
    }

    public static void delete(User user) {
        EntityManager em = DBUtils.getEntityManagerFactory().createEntityManager();
        EntityTransaction trans = em.getTransaction();
        trans.begin();
        try{
            em.remove(user);
            trans.commit();
        } catch (Exception e){
            System.err.println(e);
        } finally {
            em.close();
        }
    }

    public static User selectUser(String email) {
        EntityManager em = DBUtils.getEntityManagerFactory().createEntityManager();
        String qString = "SELECT u FROM User u where u.email = :email";
        TypedQuery<User> query = em.createQuery(qString, User.class);
        query.setParameter("email", email);
        try {
            User user = query.getSingleResult();
            return user;
        }  catch (NoResultException e) {
            System.err.println("No User found with email " + email);
            return null;
        }
    }

    public static boolean checkEmail(String email) {
        if (selectUser(email) == null)
            return false;
        return true;
    }
}
