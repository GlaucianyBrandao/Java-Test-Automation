package org.example.exemplo_consultorio_medioc;

public class MainConsulta {
    public static void main(String[] args) {
        Medico medico =  new Medico("Dtr Heinz Chucrute", "Cardiologista");
        Paciente paciente =  new Paciente("Heitor Heranca", 1.62,87, "o+", "heitor@gmail.com");

        Consulta consulta = new Consulta("17/04/2026", "Paciente reclama de dores abdominais","09:30", medico, paciente);
        System.out.println(consulta.getMedico().getNome());
        System.out.println(consulta.getPaciente().getNome());


    }
}
