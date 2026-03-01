package ru.nickolay.thirdandfourthtask

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.nickolay.thirdandfourthtask.fourthTask.factory.BmwFactory
import ru.nickolay.thirdandfourthtask.fourthTask.factory.CarFactory

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val factory: CarFactory = BmwFactory()
        val car = factory.create()


    }
}