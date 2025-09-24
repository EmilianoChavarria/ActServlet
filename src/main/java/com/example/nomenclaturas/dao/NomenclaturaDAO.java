package com.example.nomenclaturas.dao;

import com.example.nomenclaturas.models.Nomenclatura;
import util.ConexionBD;
import java.sql.*;
import java.util.*;

public class NomenclaturaDAO {
    public List<Nomenclatura> listarPorGeneracion(int idGeneracion) {
        List<Nomenclatura> lista = new ArrayList<>();
        String sql = "SELECT * FROM Nomenclatura WHERE id_generacion=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idGeneracion);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Nomenclatura n = new Nomenclatura();
                n.setIdNomenclatura(rs.getInt("id_nomenclatura"));
                n.setNombre(rs.getString("nombre"));
                n.setCalificacion(rs.getDouble("calificacion"));
                n.setIdGeneracion(rs.getInt("id_generacion"));
                lista.add(n);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void agregar(Nomenclatura n) {
        String sql = "INSERT INTO Nomenclatura(nombre, calificacion, id_generacion) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, n.getNombre());
            ps.setDouble(2, n.getCalificacion());
            ps.setInt(3, n.getIdGeneracion());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actualizar(Nomenclatura n) {
        String sql = "UPDATE Nomenclatura SET nombre=?, calificacion=? WHERE id_nomenclatura=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, n.getNombre());
            ps.setDouble(2, n.getCalificacion());
            ps.setInt(3, n.getIdNomenclatura());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
