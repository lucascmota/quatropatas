package com.lucasmota.cmvquatropatas.network

import com.lucasmota.cmvquatropatas.model.Solicitacao
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("macros/s/SUA_URL_DO_APPS_SCRIPT_AQUI/exec")
    suspend fun enviarSolicitacao(@Body solicitacao: Solicitacao): Response<Void>
}
