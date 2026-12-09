/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.ExerciseAgenteA.controller;

import java.util.List;
import co.edu.sena.ExerciseAgenteA.model.FatteningLot;
import co.edu.sena.ExerciseAgenteA.persistence.FatteningLotFacade;
import java.math.BigDecimal;


/**
 * Fecha: 29/10/2026
 * @author: Nicolas Valencia
 * Objetivo: Controler usuario
 */
public class FatteningLotController implements IFatteningLotController {
    
    private FatteningLotFacade fatteningLotFacade = new FatteningLotFacade();

    @Override
    public void insert(FatteningLot fatteningLot) throws Exception {
        if (fatteningLot == null)
        {
            throw new Exception("El lote de engorde esta vacio");
        }
        
        if("".equals(fatteningLot.getLotCode()))
        {
            throw new Exception("El codigo del lote es obligiatorio");
        }
        
        if(fatteningLot.getBirthdate() == null)
        {
            throw new Exception("La fecha de nacimiento es obligatoria");
        }
        if(fatteningLot.getDensity() == 0)
        {
            throw new Exception("La densidad es obligatoria");
        }
        if(fatteningLot.getInitialNumber() == 0)
        {
            throw new Exception("El numero inicial es obligatorio");
        }
        if(fatteningLot.getFinalNumber() > fatteningLot.getInitialNumber())
        {
            throw new Exception("El numero final no puede ser mayor al numero inicial");
        }
        if(fatteningLot.getInitialWeight() == BigDecimal.ZERO)
        {
            throw new Exception("El peso inicial es obligatorio");
        }
        if(fatteningLot.getLineId() == null)
        {
            throw new Exception("El id de la linea es obligatorio");
        }
        if(fatteningLot.getShedId()== null)
        {
            throw new Exception("El id del galpon es obligatorio");
        }
        
        
        fatteningLotFacade.create(fatteningLot);
    }

    @Override
    public void update(FatteningLot fatteningLot) throws Exception {
        if (fatteningLot == null)
        {
            throw new Exception("El lote de engorde esta vacio");
        }
        
        if("".equals(fatteningLot.getLotCode()))
        {
            throw new Exception("El codigo del lote es obligiatorio");
        }
        
        if(fatteningLot.getBirthdate() == null)
        {
            throw new Exception("La fecha de nacimiento es obligatoria");
        }
        if(fatteningLot.getDensity() == 0)
        {
            throw new Exception("La densidad es obligatoria");
        }
        if(fatteningLot.getInitialNumber() == 0)
        {
            throw new Exception("El numero inicial es obligatorio");
        }
        if(fatteningLot.getFinalNumber() > fatteningLot.getInitialNumber())
        {
            throw new Exception("El numero final no puede ser mayor al numero inicial");
        }
        if(fatteningLot.getInitialWeight() == BigDecimal.ZERO)
        {
            throw new Exception("El peso inicial es obligatorio");
        }
        if(fatteningLot.getLineId() == null)
        {
            throw new Exception("El id de la linea es obligatorio");
        }
        if(fatteningLot.getShedId()== null)
        {
            throw new Exception("El id del galpon es obligatorio");
        }
        
        //verificar existencia del galpon a actualizar 
        FatteningLot fatteningLotExist = find(fatteningLot.getId());
        if(fatteningLotExist == null)
        {
            throw new Exception("No existe el lote a actualizar");
        }
        
        fatteningLotFacade.edit(fatteningLot);
    }

    @Override
    public void delete(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El numero es obligatorio");
        }
        
        //verificar existencia del galpon a eliminar
        FatteningLot fatteningLotExist = find(id);
        if(fatteningLotExist == null)
        {
            throw new Exception("No existe el lote a eliminar");
        }
        
        fatteningLotFacade.remove(fatteningLotExist);
    }

    @Override
    public FatteningLot find(int id) throws Exception {
        if(id == 0)
        {
            throw new Exception("El numero es obligatorio");
        }
        
        
        return fatteningLotFacade.find(id);
    }

    @Override
    public List<FatteningLot> findAll() throws Exception {
        return fatteningLotFacade.findAll();
    }
    
}

