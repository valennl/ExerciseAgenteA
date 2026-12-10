/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.ExerciseAgenteA.controller;

import co.edu.sena.ExerciseAgenteA.model.User;
import co.edu.sena.ExerciseAgenteA.persistence.UserFacade;

/**
 *
 * @author Aprendiz
 */
public class LoginController {
    private final UserFacade userFacade;

    public LoginController() {
        this.userFacade = new UserFacade();
    }

    public User login(long document, String password) {
        return userFacade.login(document, password);
    }
}
