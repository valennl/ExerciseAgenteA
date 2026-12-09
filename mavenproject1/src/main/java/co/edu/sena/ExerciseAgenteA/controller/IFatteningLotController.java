/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.sena.ExerciseAgenteA.controller;


import co.edu.sena.ExerciseAgenteA.model.FatteningLot;
import java.util.List;

/**
 *
 * @author Aprendiz
 */
public interface IFatteningLotController {
    public void insert(FatteningLot fatteningLot) throws Exception;
    public void update (FatteningLot fatteningLot) throws Exception;
    public void delete (int id) throws Exception;
    public FatteningLot find(int id) throws Exception;
    public List<FatteningLot> findAll() throws Exception;
}

