package com.example.k2_latihanapi.auth;

import android.util.Log
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.k2_latihanapi.api.ApiService;
import com.example.k2_latihanapi.model.LoginBody
import com.example.k2_latihanapi.session.SessionManager;
import kotlinx.coroutines.launch

class AuthViewModel (

    private val apiService: ApiService,
    private val sessionManager: SessionManager
): ViewModel(){
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading:LiveData<Boolean> = _isLoading

    private val _message = MutableLiveData<String>()
    val message:LiveData<String> = _message

    private val _loginSuccess = MutableLiveData<Boolean>()
    val loginSuccess:LiveData<Boolean> = _loginSuccess

    fun login(email: String, password: String){
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val loginBody = LoginBody(email, password)
                val response = apiService.login(loginBody)
                if (response.isSuccessful && response.body() != null){
                    val loginResponse = response.body()!!
                    sessionManager.saveAuthToken(loginResponse.access_token)
                    sessionManager.saveUser(loginResponse.user.name, loginResponse.user.email)
                    _loginSuccess.value = true
                    _message.value = "Login berhasil"
                } else {
                    _message.value = "Login Gagal: Email atau Password Salah"
                }
            } catch (e: Exception){
                Log.d("UKRIM", e.message.toString())
                _message.value = "Gagal mengambil data: ${e.message}"
             } finally {
                _isLoading.value = false
            }
        }
    }

}
