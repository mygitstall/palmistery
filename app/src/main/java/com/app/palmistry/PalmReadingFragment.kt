package com.app.palmistry


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class PalmReadingFragment : Fragment() {

    private var type: String = "present"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            type = it.getString(ARG_TYPE, "present")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_reading, container, false)

        val tvTitle = view.findViewById<TextView>(R.id.tv_title)
        val tvContent = view.findViewById<TextView>(R.id.tv_content)

        when (type) {
            "present" -> {
                tvTitle.text = "Текущее состояние"
                tvContent.text = "Пока здесь будет заглушка.\n\nАнализ твоей ладони загружается..."
            }
            "future" -> {
                tvTitle.text = "Что ожидает в будущем"
                tvContent.text = "Будущий прогноз появится после подключения ИИ..."
            }
            "tasks" -> {
                tvTitle.text = "Главные жизненные задачи"
                tvContent.text = "Задачи, которые важно закрыть в этой жизни..."
            }
        }

        return view
    }

    companion object {
        private const val ARG_TYPE = "type"

        fun newInstance(type: String): PalmReadingFragment {
            val fragment = PalmReadingFragment()
            val args = Bundle().apply {
                putString(ARG_TYPE, type)
            }
            fragment.arguments = args
            return fragment
        }
    }
}