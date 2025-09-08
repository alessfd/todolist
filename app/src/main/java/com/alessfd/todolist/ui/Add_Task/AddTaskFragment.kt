package com.alessfd.todolist.ui.Add_Task

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.alessfd.todolist.R
import com.alessfd.todolist.databinding.FragmentAddTaskBinding

class AddTaskFragment : Fragment() {
    private lateinit var binding: FragmentAddTaskBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAddTaskBinding.inflate(inflater, container, false)
        //submit button
        binding.submitButton.setOnClickListener {
            val taskText = binding.taskField.text.toString()

            //cek apakah input kosong
            if (taskText.isNotBlank()) {
                val bundle = Bundle().apply {
                    putString("TASK_KEY", taskText)
                    Log.d("Debug",taskText)
                }

                findNavController().navigate(
                    R.id.navigation_todo,
                    bundle
                )
            }

        }
        return binding.root
    }
}