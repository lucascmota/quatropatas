package com.lucasmota.cmvquatropatas.model

data class Solicitacao(
    val solicitante: String,
    val tutor: String,
    val paciente: String,
    val codigoPaciente: String,
    val raca: String,
    val sexo: String,
    val idade: String,
    val dataSolicitacao: String,
    val observacoes: String?,
    val exames: List<String>
)
