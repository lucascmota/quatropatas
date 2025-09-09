package com.lucasmota.cmvquatropatas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lucasmota.cmvquatropatas.model.Solicitacao
import com.lucasmota.cmvquatropatas.network.RetrofitClient
import kotlinx.coroutines.launch

class SolicitacaoViewModel : ViewModel() {

    fun enviarSolicitacao(solicitacao: Solicitacao) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.enviarSolicitacao(solicitacao)
                if (response.isSuccessful) {
                    // Lógica para tratar sucesso no envio
                } else {
                    // Lógica para tratar erro no envio
                }
            } catch (e: Exception) {
                // Lógica para tratar exceção de rede
            }
        }
    }
}
