package com.alessfd.todolist.ui.todo

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.alessfd.todolist.MainActivity

import com.alessfd.todolist.databinding.FragmentTodoBinding
import com.alessfd.todolist.R
import com.alessfd.todolist.ui.finished.FinishedViewModel

class TodoFragment : Fragment() {

    private var _binding: FragmentTodoBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private val finishedViewModel: FinishedViewModel by activityViewModels()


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
            // nanti bisa disimpan ke list atau RecyclerView
            binding.textDashboard.visibility = View.GONE

            binding.textTask.text = task
            binding.layoutTask.visibility = View.VISIBLE



        }

        binding.checkTask.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Log.d("debug", binding.textTask.text.toString())


                val finishedVM = ViewModelProvider(requireActivity()).get(FinishedViewModel::class.java)
                finishedVM.setFinishedTask(binding.textTask.text.toString())  // <-- update langsung


                binding.checkTask.isChecked = false
                binding.textTask.text = ""

                binding.layoutTask.visibility = View.GONE
                binding.textDashboard.visibility = View.VISIBLE
                // Navigasi ke fragment Finished
                arguments?.remove("TASK_KEY")

                (requireActivity() as MainActivity).switchToFinished()

            }
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}