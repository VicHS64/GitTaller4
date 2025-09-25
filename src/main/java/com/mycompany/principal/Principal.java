
package com.mycompany.principal;

import javax.swing.JOptionPane;

public class Principal {
    public static void main(String[] args) {
        Materia info = new Materia("INF1", "Informática", 3);

        GrupoMateria g1 = new GrupoMateria(1, "Profesor A", 4.0, 20, 15);
        GrupoMateria g2 = new GrupoMateria(2, "Profesor B", 3.5, 18, 10);
        GrupoMateria g3 = new GrupoMateria(3, "Profesor C", 4.8, 25, 23);

        info.agregarGrupo(g1);
        info.agregarGrupo(g2);
        info.agregarGrupo(g3);

        JOptionPane.showMessageDialog(null, "REPORTE COMPLETO \n" + info.toString());

        JOptionPane.showMessageDialog(null, info.buscarGrupo(2));

        JOptionPane.showMessageDialog(null, "Mayor promedio: " + info.mayorPromedioDeGrupo());

        info.modificarProfesor(1, "Profesor Z");
        JOptionPane.showMessageDialog(null, "Profesor modificado.\n" + info.toString());
    }
}

