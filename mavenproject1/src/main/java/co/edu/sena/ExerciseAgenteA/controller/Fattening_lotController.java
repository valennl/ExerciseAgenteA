/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.ExerciseAgenteA.controller;

import co.edu.sena.ExerciseAgenteA.model.Line;
import java.util.List;
import co.edu.sena.ExerciseAgenteA.Data.DataStore;
import co.edu.sena.ExerciseAgenteA.db.DBFattening_lot;
import co.edu.sena.ExerciseAgenteA.model.Fattening_lot;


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
            throw new Exception("El lote de engorde esta vacio");
        }
        
        if("".equals(fattening_lot.getLot_code()))
        {
            throw new Exception("El codigo del lote es obligiatorio");
        }
        
        if("".equals(fattening_lot.getBirthdate()))
        {
            throw new Exception("La fecha de nacimiento es obligatoria");
        }
        if("".equals(fattening_lot.getDensity()))
        {
            throw new Exception("La densidad es obligatoria");
        }
        if("".equals(fattening_lot.getInitial_number()))
        {
            throw new Exception("El numero inicial es obligatorio");
        }
        if("".equals(fattening_lot.getFinal_number()))
        {
            throw new Exception("El numero final es obligatorio");
        }
        if("".equals(fattening_lot.getInitial_weight()))
        {
            throw new Exception("El peso inicial es obligatorio");
        }
        if(fattening_lot.getLine() == null)
        {
            throw new Exception("El id de la linea es obligatorio");
        }
        if(fattening_lot.getShed()== null)
        {
            throw new Exception("El id del galpon es obligatorio");
        }
        
        
        dBFattening_lot.insert(fattening_lot);
    }

    @Override
    public void update(Fattening_lot fattening_lot) throws Exception {
        if (fattening_lot == null)
        {
            throw new Exception("El lote de engorde esta vacio");
        }
        
        if("".equals(fattening_lot.getLot_code()))
        {
            throw new Exception("El codigo del lote es obligiatorio");
        }
        
        if("".equals(fattening_lot.getBirthdate()))
        {
            throw new Exception("La fecha de nacimiento es obligatoria");
        }
        if("".equals(fattening_lot.getDensity()))
        {
            throw new Exception("La densidad es obligatoria");
        }
        if("".equals(fattening_lot.getInitial_number()))
        {
            throw new Exception("El numero inicial es obligatorio");
        }
        if("".equals(fattening_lot.getFinal_number()))
        {
            throw new Exception("El numero final es obligatorio");
        }
        if("".equals(fattening_lot.getInitial_weight()))
        {
            throw new Exception("El peso inicial es obligatorio");
        }
        if(fattening_lot.getLine() == null)
        {
            throw new Exception("El id de la linea es obligatorio");
        }
        if(fattening_lot.getShed()== null)
        {
            throw new Exception("El id del galpon es obligatorio");
        }
        
        //verificar existencia del galpon a actualizar 
        Fattening_lot fattening_lotExist = find(fattening_lot.getId());
        if(fattening_lotExist == null)
        {
            throw new Exception("No existe el lote a actualizar");
        }
        
        dBFattening_lot.update(fattening_lot);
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
            throw new Exception("No existe el lote a eliminar");
        }
        
        dBFattening_lot.delete(id);
    }

    @Override
    public Fattening_lot find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El numero es obligatorio");
        }
        
        
        return dBFattening_lot.find(id);
    }

    @Override
    public List<Fattening_lot> findAll() throws Exception {
        return dBFattening_lot.findAll();
    }
    
}

