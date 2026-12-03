/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.ExerciseAgenteA.db;

import co.edu.sena.ExerciseAgenteA.Utils.MessageUtils;
import static co.edu.sena.ExerciseAgenteA.db.DBConnection.connection;
import static co.edu.sena.ExerciseAgenteA.db.DBConnection.statment;
import co.edu.sena.ExerciseAgenteA.model.Fattening_lot;
import co.edu.sena.ExerciseAgenteA.model.Line;
import co.edu.sena.ExerciseAgenteA.model.Shed;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Aprendiz
 */
public class DBFattening_lot extends DBConnection {
    
    public void insert(Fattening_lot fattening_lot)
    {
        try {
            connect();            
            String sql = "insert into user values (null, ?,?,?,?,?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, fattening_lot.getLot_code());
            ps.setString(2, fattening_lot.getBirthdate());
            ps.setInt(3, fattening_lot.getDensity());
            ps.setInt(4, fattening_lot.getInitial_number());
            ps.setInt(5, fattening_lot.getFinal_number());
            ps.setDouble(6, fattening_lot.getInitial_weight());
            ps.setInt(7, fattening_lot.getLine().getId());
            ps.setInt(8, fattening_lot.getShed().getId());
            ps.executeUpdate();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al insertar el lote_engorde " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }  
    public void update(Fattening_lot fattening_lot)
    {
        try {
            connect();            
            String sql = "update fattening_lot set lot_code = ?, birthdate = ?, density = ?, initial_number = ?, " +
                                            "final_number = ?, initial_weight = ?, line_id = ?, shed_id = ?  where id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            int position = 0;
            ps.setString(++position, fattening_lot.getLot_code());
            ps.setString(++position, fattening_lot.getBirthdate());
            ps.setInt(++position, fattening_lot.getDensity());
            ps.setInt(++position, fattening_lot.getInitial_number());
            ps.setInt(++position, fattening_lot.getFinal_number());
            ps.setDouble(++position, fattening_lot.getInitial_weight());
            ps.setInt(++position, fattening_lot.getLine().getId());
            ps.setInt(++position, fattening_lot.getShed().getId());            
            ps.executeUpdate();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al modificar el lote engorde " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }
    
    public void delete(int id)
    {
        try {
            connect();            
            String sql = "delete from fattening_lot where id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);            
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al eliminar el lote engorde " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }
    
    public List<Fattening_lot> findAll()
    {
        List<Fattening_lot> result = new ArrayList<>();
        try {
            connect();
            String query = "select * from fattening_lot, line, shed where fattening_lot.line_id = line.id and shed.id = fattening_lot.shed_id;";
            statment = connection.createStatement();
            ResultSet resultSet = statment.executeQuery(query);
            
            while(resultSet.next())
            {
                //FK
                Line line = new Line(resultSet.getInt(10), resultSet.getString("name"));
                Shed shed = new Shed(resultSet.getInt(12), resultSet.getInt(13), resultSet.getString("status"));
                
                Fattening_lot fattening_lot = new Fattening_lot();
                fattening_lot.setId(resultSet.getInt("id"));
                fattening_lot.setBirthdate(resultSet.getString("birthdate"));
                fattening_lot.setLot_code(resultSet.getString("lot_code"));
                fattening_lot.setDensity(resultSet.getInt("density"));
                fattening_lot.setInitial_number(resultSet.getInt("initial_number"));
                fattening_lot.setFinal_number(resultSet.getInt("final_number"));
                fattening_lot.setInitial_weight(resultSet.getDouble("initial_weight"));
                fattening_lot.setLine(line);
                fattening_lot.setShed(shed);
                result.add(fattening_lot);
            }
            
            resultSet.close();
            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar los lotes de engorde " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
        
        return result;
    }
    
    public Fattening_lot find(int id)
    {
        
        Fattening_lot fattening_lot = null;
        try {
            connect();
            String query = "select * from fattening_lot, line, shed WHERE shed.id = fattening_lot.shed_id AND line.id = fattening_lot.line_id = ?";
            PreparedStatement ps = connection.prepareCall(query);
            ps.setInt(1, id);
            ResultSet resultSet = ps.executeQuery();
            
            if(resultSet.next())
            {
                //FK
                Line line = new Line(resultSet.getInt(8), resultSet.getString("name"));
                Shed shed = new Shed(resultSet.getInt(9), resultSet.getInt(12), resultSet.getString("status"));                 
                
                fattening_lot = new Fattening_lot();
                fattening_lot.setId(resultSet.getInt("id"));
                fattening_lot.setLot_code(resultSet.getString("lot_code"));
                fattening_lot.setBirthdate(resultSet.getString("birthdate"));
                fattening_lot.setDensity(resultSet.getInt("density"));
                fattening_lot.setInitial_number(resultSet.getInt("initial_number"));
                fattening_lot.setFinal_number(resultSet.getInt("final_number"));
                fattening_lot.setInitial_weight(resultSet.getDouble("initial_weight"));
                fattening_lot.setLine(line);
                fattening_lot.setShed(shed); 
            }
            
            resultSet.close();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar el lote " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
        
        return fattening_lot;
    }
        
}
