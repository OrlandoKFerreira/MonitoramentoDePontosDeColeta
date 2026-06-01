package com.monitoramento_agua.model;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.LocalDate;


import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;



@Getter
@Setter
@NoArgsConstructor
@Entity

public class PontoColeta {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Enumerated(EnumType.STRING)
private TipoPonto tipoPonto;

private Double latitude;

private Double longitude;

private Integer srid;

private Double altitude;

private LocalDate dataColeta;

private String responsavelColeta;

private Double ph;

private Double turbidez;

private Double temperatura;

private String presencaResiduos;

private String condicoesEntorno;

private String observacoes;

public PontoColeta(TipoPonto tipoPonto, Double latitude, Double longitude, Integer srid, Double altitude, LocalDate dataColeta, String responsavelColeta, Double ph, Double turbidez, Double temperatura, String presencaResiduos, String condicoesEntorno, String observacoes) {
    this.tipoPonto = tipoPonto;
    this.latitude = latitude;
    this.longitude = longitude;
    this.srid = srid;
    this.altitude = altitude;
    this.dataColeta = dataColeta;
    this.responsavelColeta = responsavelColeta;
    this.ph = ph;
    this.turbidez = turbidez;
    this.temperatura = temperatura;
    this.presencaResiduos = presencaResiduos;
    this.condicoesEntorno = condicoesEntorno;
    this.observacoes = observacoes;
    }

    @Override
    public String toString() {
            return "ID: " + id +
                    "\nTipo do Ponto: " + tipoPonto +
                    "\nLatitude: " + latitude +
                    "\nLongitude: " + longitude +
                    "\nSRID: " + srid +
                    "\nAltitude: " + (altitude == null ? "Nao informada" : altitude + " m") +
                    "\nData da Coleta: " + dataColeta +
                    "\nResponsavel pela Coleta: " + responsavelColeta +
                    "\npH: " + ph +
                    "\nTurbidez: " + turbidez +
                    "\nTemperatura: " + temperatura + " C" +
                    "\nPresenca de Residuos: " + presencaResiduos +
                    "\nCondicoes do Entorno: " + condicoesEntorno +
                    "\nObservacoes: " + observacoes;
    }
}
