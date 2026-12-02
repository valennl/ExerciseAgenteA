/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.ExerciseAgenteA.controller;

import co.edu.sena.ExerciseAgenteA.model.Line;
import java.util.List;
import co.edu.sena.ExerciseAgenteA.Data.DataStore;
import co.edu.sena.ExerciseAgenteA.db.DBFattening_lot;
import co.edu.sena.ExerciseAgenteA.db.DBUser;
import co.edu.sena.ExerciseAgenteA.model.Fattening_lot;
import co.edu.sena.ExerciseAgenteA.model.User;

/**
 * Fecha: 29/10/2026
 * @author: Nicolas Valencia
 * Objetivo: Controler usuario
 */
public class Fattening_lotController implements IFattening_lotController {
    private DBFattening_lot dBFattening_lot = new DBFattening_lot();

    @Override
    public void insert(Fattening_lot fattening_lot) throws Exception {
        if (fattening_lot == null)
        {
            throw new Exception("El usuario esta vacio");
        }
        
        if("".equals(fattening_lot.getLot_code()))
        {
            throw new Exception("El documento es obligatorio");
        }
        
        if("".equals(fattening_lot.getBirthdate()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        if("".equals(fattening_lot.getDensity()))
        {
            throw new Exception("La densidad es obligatoria");
        }
        if("".equals(fattening_lot.getInitial_number()))
        {
            throw new Exception("La contraseña es obligatoria");
        }
        if("".equals(fattening_lot.getFinal_number()))
        {
            throw new Exception("La contraseña es obligatoria");
        }
        if("".equals(fattening_lot.getInitial_weight()))
        {
            throw new Exception("La contraseña es obligatoria");
        }
        if(fattening_lot.getLine() == null)
        {
            throw new Exception("La contraseña es obligatoria");
        }
        if(fattening_lot.getShed()== null)
        {
            throw new Exception("La contraseña es obligatoria");
        }
        
        
        dBFattening_lot.insert(fattening_lot);
    }

    @Override
    public void update(Fattening_lot fattening_lot) throws Exception {
        if (user == null)
        {
            throw new Exception("El usuario esta vacio");
        }
        
        if(user.getDocument() == 0)
        {
            throw new Exception("El documento es obligatorio");
        }
        
        if("".equals(user.getFullname()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        if("".equals(user.getEmail()))
        {
            throw new Exception("El correo es obligatorio");
        }
        if("".equals(user.getPassword()))
        {
            throw new Exception("La contraseña es obligatoria");
        }
        if(user.getRole() == null)
        {
            throw new Exception("El rol es obligatorio");
        }
        
        //verificar existencia del galpon a actualizar 
        User userExist = find(Fattening_lot.getId());
        if(userExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        dbuser.update(Fattening_lot);
    }

    @Override
    public void delete(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El numero es obligatorio");
        }
        
        //verificar existencia del galpon a eliminar
        Fattening_lot fattening_lotExist = find(id);
        if(fattening_lotExist == null)
        {
            throw new Exception("No existe el registro a actualizar");
        }
        
        dbuser.delete(id);
    }

    @Override
    public Fattening_lot find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El numero es obligatorio");
        }
        
        
        return dbuser.find(id);
    }

    @Override
    public List<Fattening_lot> findAll() throws Exception {
        return dbuser.findAll();
    }
    
}

