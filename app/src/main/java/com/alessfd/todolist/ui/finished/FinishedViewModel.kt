package com.alessfd.todolist.ui.finished

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class FinishedViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = null // biar awalnya kosong
    }
    val text: LiveData<String> = _text

    fun setFinishedTask(task: String) {
        Log.d("ViewModel", task)
        _text.value = task
    }

    fun getTextOrDefault(): String {
        return _text.value ?: "This is finished tasks Fragment"
    }
}