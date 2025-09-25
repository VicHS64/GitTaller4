
package com.mycompany.principal;

import javax.swing.JOptionPane;

class GrupoMateria {
    private int codGrupo;
    private String profesor;
    private double promGrupo;
    private int numEstudiantes;
    private int ganaron;

    public GrupoMateria(int codGrupo, String profesor, double promGrupo, int numEstudiantes, int ganaron) {
        this.codGrupo = codGrupo;
        this.profesor = profesor;
        this.promGrupo = promGrupo;
        this.numEstudiantes = numEstudiantes;
        this.ganaron = ganaron;
    }

    public int getCodGrupo() { return codGrupo; }
    public String getProfesor() { return profesor; }
    public double getPromGrupo() { return promGrupo; }
    public int getNumEstudiantes() { return numEstudiantes; }
    public int getGanaron() { return ganaron; }

    public void setProfesor(String profesor) { this.profesor = profesor; }
    public void setPromGrupo(double promGrupo) { this.promGrupo = promGrupo; }
    public void setNumEstudiantes(int numEstudiantes) { this.numEstudiantes = numEstudiantes; }
    public void setGanaron(int ganaron) { this.ganaron = ganaron; }

    public double porcentajeQuePerdio() {
        return (numEstudiantes - ganaron) * 100.0 / numEstudiantes;
    }

    public String toString() {
        return "Grupo " + codGrupo + " | Profesor: " + profesor +
               " | Prom: " + promGrupo +
               " | Est: " + numEstudiantes +
               " | Ganaron: " + ganaron +
               " | Perdieron: " + String.format("%.2f", porcentajeQuePerdio()) + "%";
    }
}

class Materia {
    private String codMat;
    private String nomMat;
    private int numGrupos;
    private GrupoMateria[] grupos;

    public Materia(String codMat, String nomMat, int numGrupos) {
        this.codMat = codMat;
        this.nomMat = nomMat;
        this.numGrupos = numGrupos;
        this.grupos = new GrupoMateria[numGrupos];
    }

    public void agregarGrupo(GrupoMateria g) {
        for (int i = 0; i < grupos.length; i++) {
            if (grupos[i] == null) {
                grupos[i] = g;
                break;
            }
        }
    }

    public String getCodMat() { return codMat; }
    public String getNomMat() { return nomMat; }
    public int getNumGrupos() { return numGrupos; }

    public void setCodMat(String codMat) { this.codMat = codMat; }
    public void setNomMat(String nomMat) { this.nomMat = nomMat; }

    public String toString() {
        String rep = "Materia " + codMat + " - " + nomMat + "\n";
        for (GrupoMateria g : grupos) {
            if (g != null) rep += g.toString() + "\n";
        }
        return rep;
    }

    public String buscarGrupo(int codGrupo) {
        for (GrupoMateria g : grupos) {
            if (g != null && g.getCodGrupo() == codGrupo) {
                return g.toString();
            }
        }
        return "No existe un grupo con este código de grupo";
    }

    public double mayorPromedioDeGrupo() {
        double max = -1;
        for (GrupoMateria g : grupos) {
            if (g != null && g.getPromGrupo() > max) {
                max = g.getPromGrupo();
            }
        }
        return max;
    }

    public void modificarProfesor(int codGrupo, String otroProfesor) {
        for (GrupoMateria g : grupos) {
            if (g != null && g.getCodGrupo() == codGrupo) {
                g.setProfesor(otroProfesor);
            }
        }
    }
}

