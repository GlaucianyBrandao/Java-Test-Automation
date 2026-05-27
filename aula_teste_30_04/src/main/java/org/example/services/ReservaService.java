//package org.example.services;
//
//import org.example.exceptions.ReservaException;
//import org.example.models.Quarto;
//import org.example.models.Reserva;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//
//public class ReservaService {
//    private ArrayList<Reserva> reservas =  new ArrayList<>();
//
//    public Reserva criarReserva(
//            Quarto quarto,
//            String nomeHospede,
//            LocalDate dataInicio,
//            LocalDate dataFim
//    ){
//        validarDadosDaReserva(quarto, nomeHospede, dataInicio, dataFim);
//        validarDisponibilidade(quarto, dataInicio, dataFim);
//
//        Reserva reserva =  new Reserva(quarto, nomeHospede, dataInicio, dataFim);
//        reservas.add(reserva);
//
//        return reserva;
//    }
//
//    public Reserva bucarPorId(String id){
//        if(id == null || id.isBlank()){
//            throw new ReservaException("O id da reserva é obrigatorio");
//        }
//
//        return  reservas.stream()
//                .filter(r -> r.getId().equals(id))
//                .findFirst()
//                .orElseThrow(() -> new ReservaException("Reserva nao encontrada"));
//    }
//
//    public void cancelarReserva(String id){
//       Reserva reserva = bucarPorId(id);
//       reservas.remove(reserva);
//    }
//
//    private void validarDisponibilidade(
//            Quarto quarto,
//            LocalDate dataInicio,
//            LocalDate dataFim
//    ){
//
//      boolean existeConflito =  reservas.stream()
//              .filter(reserva -> reserva.pertenceAoQuarto(quarto))
//              .anyMatch(reserva -> reserva.conflitaCom(dataInicio, dataFim));
//
//      if(existeConflito){
//          throw new ReservaException(
//                  "O quarto "+quarto.getCategoria()+
//                  " ja possui reserva no periodo informado");
//      }
//
//    }
//
//    private void validarDadosDaReserva(
//            Quarto quarto,
//            String nomeHospede,
//            LocalDate inicio,
//            LocalDate fim
//    ){
//        if(quarto == null){
//            throw new ReservaException("O quarto é obrigatório.");
//        }
//        if(nomeHospede == null || nomeHospede.isBlank()){
//            throw new ReservaException("O nome do hospede é obrigatório.");
//        }
//
//        if(inicio == null ){
//            throw new ReservaException("A data de inicio é obrigatória.");
//        }
//
//        if(fim == null ){
//            throw new ReservaException("A data de fim é obrigatória.");
//        }
//
//        if(!inicio.isBefore(fim)){
//            throw new ReservaException("A date de inicio deve ser anterior à data de fim");
//        }
//
//    }
//    public boolean quartoDisponivel(
//            Quarto quarto,
//            LocalDate inicio,
//            LocalDate fim
//    ){
//        validarDadosDaReserva(quarto, "Consulta", inicio, fim);
//
//        return reservas.stream()
//                .filter(reserva -> reserva.pertenceAoQuarto(quarto))
//                .noneMatch(reserva -> reserva.conflitaCom(inicio, fim));
//    }
//}
