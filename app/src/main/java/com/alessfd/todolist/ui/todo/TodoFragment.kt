package com.alessfd.todolist.ui.todo

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.alessfd.todolist.databinding.FragmentTodoBinding

class TodoFragment : Fragment() {

    private var _binding: FragmentTodoBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val todoViewModel =
            ViewModelProvider(this).get(TodoViewModel::class.java)

        _binding = FragmentTodoBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textDashboard
        todoViewModel.text.observe(viewLifecycleOwner) {
            textView.text = it
        }

        // ambil data dari arguments
        val task = arguments?.getString("TASK_KEY")

        task?.let {
            binding.textDashboard.text = "Task baru: $it"
            // nanti bisa disimpan ke list atau RecyclerView
            Log.d("hahah","data diterima")
        }
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}