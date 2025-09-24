package com.example.nomenclaturas.dao;

import com.example.nomenclaturas.models.Generacion;
import util.ConexionBD;
import java.sql.*;
import java.util.*;

public class GeneracionDAO {
    public List<Generacion> listar() {
        List<Generacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM Generacion";
        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Generacion g = new Generacion();
                g.setIdGeneracion(rs.getInt("id_generacion"));
                g.setNombreGeneracion(rs.getString("nombre_generacion"));
                g.setMes(rs.getString("mes"));
                g.setAnio(rs.getInt("anio"));
                lista.add(g);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
