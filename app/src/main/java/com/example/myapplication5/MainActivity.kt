package com.example.myapplication5

import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentTransaction
import com.example.myapplication5.databinding.ActivityMainBinding

/*
1) Создать 4 фрагмента А->В->C->D. Каждый открывает следующий фрагмент

На фрагменте А отображается кнопка перехода на фрагмент В

На фрагменте В отображается кнопки перехода на фрагмент С, а так же кнопка Назад,
которая возвращает нас на фрагмент А. При переходе на фрагмент С, при нажатии кнопки, мы
так же должны передать строку с фразой "Hello Fragment C"

На фрагменте С отображается текстовое поле, в котором будет отображаться строка,
приходящая из фрагмента В. Так же отображается кнопки перехода на фрагмент D и на фрагмент A
(при этом должна сбрасываться вся цепочка вызовов)

На фрагменте D отображается кнопка перехода на фрагмент В(сброс всей цепочки до фрагмента В)
Использовать стандартные механизмы навигации для фрагментов
 */
class MainActivity : AppCompatActivity(), FragmentANavigationListener, FragmentBNavigationListener,
    FragmentCNavigationListener, FragmentDNavigationList {
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.placeHolder) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btn.setOnClickListener {
            supportFragmentManager
                .beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.place_holder, FragmentA.newInstance())
                .addToBackStack(FragmentA.FRAGMENT_A_TAG)
                .commit()
        }
    }

    override fun onFragmentBClick() {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.place_holder, FragmentB.newInstance())
            .addToBackStack(FragmentB.FRAGMENT_B_TAG)
            .commit()
    }

    override fun onFragmentCWithText(text: String) {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.place_holder, FragmentC.newInstance(text))
            .addToBackStack(FragmentC.FRAGMENT_С_TAG)
            .commit()
    }

    override fun onBackClick() {
        supportFragmentManager.popBackStack()
    }

    override fun onFragmentDClick() {
        supportFragmentManager.beginTransaction()
            .setReorderingAllowed(true)
            .replace(R.id.place_holder, FragmentD.newInstance())
            .addToBackStack(null)
            .commit()
    }

    override fun onFragmentAClick() {
        supportFragmentManager.popBackStack(FragmentA.FRAGMENT_A_TAG, 0)
    }

    override fun onFragmentBOnClick() {
        supportFragmentManager.popBackStack(FragmentB.FRAGMENT_B_TAG, 0)
    }
}