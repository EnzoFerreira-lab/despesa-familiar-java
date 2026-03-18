// Guilherme de Paula Kuskowski RM:562471
// Guilherme Eduardo de Lima RM: 566045
// Enzo de Faria Ferreira RM: 562448

package br.com.fiap.bean;

public class DespesaFamiliar {

    public double rendaFamiliar;
    public int numeroDeMoradores;
    public double gastoComLuz;
    public double gastoComAgua;
    public double gastoComInternet;
    public double valorMensalidadeDaAcademia;

    public double calcularTotalDeDespesas() {
        double total = gastoComLuz + gastoComAgua + gastoComInternet
                + (numeroDeMoradores * valorMensalidadeDaAcademia);
        return total;
    }

    public double calcularRendaFamiliarLiquida() {
        return rendaFamiliar - calcularTotalDeDespesas();
    }
}