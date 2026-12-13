package com.trainreservation;

import com.trainreservation.dao.UserDAO;

public class PasswordMigration {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        System.out.println("Starting Password Migration...");

        boolean success = userDAO.migrateExistingPasswords();

        if (success) {
            System.out.println("Password Migration Successful!");
        } else {
            System.out.println("Password Migration Failed!");
        }
    }
}
