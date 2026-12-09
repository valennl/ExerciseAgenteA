/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.ExerciseAgenteA.controller;

import co.edu.sena.ExerciseAgenteA.model.Line;
import java.util.List;
import co.edu.sena.ExerciseAgenteA.persistence.LineFacade;

/**
 * Fecha: 29/10/2026
 * @author: Nicolas Valencia
 * Objetivo: Controler linea
 */
public class LineController implements ILineController {
    private LineFacade lineFacade = new LineFacade();
   

    @Override
    public void insert(Line line) throws Exception {
        if (line == null)
        {
            throw new Exception("La linea esta vacia");
        }
        if("".equals(line.getName()))
        {
            throw new Exception("El estado es obligatorio");
        }
        
        lineFacade.create(line);
    }

    @Override
    public void update(Line line) throws Exception {
        if (line == null)
        {
            throw new Exception("La linea esta vacia");
        }
        if(line.getId() == 0)
        {
            throw new Exception("El numero es obligatorio");
        }
        if("".equals(line.getName()))
        {
            throw new Exception("El nombre es obligatorio");
        }
        
        //verificar existencia del galpon a actualizar 
        Line lineExist = find(line.getId());
        
        if(lineExist == null)
        {
            throw new Exception("No existe la linea a actualizar");
        }
        
        lineFacade.edit(line);
    }

    @Override
    public void delete(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El numero es obligatorio");
        }
        
        //verificar existencia del galpon a eliminar
        Line lineExist = find(id);
            if(lineExist == null)
            {
                throw new Exception("No existe el registro a actualizar");   
            }
        
            lineFacade.remove(lineExist);
     }
        
    

    @Override
    public Line find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El numero es obligatorio");
        }
        
        
        return lineFacade.find(id);
    }

    @Override
    public List<Line> findAll() throws Exception {
        return lineFacade.findAll();
    }
    
}

