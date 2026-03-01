package ru.nickolay.thirdandfourthtask.fourthTask.factory

import ru.nickolay.thirdandfourthtask.fourthTask.builder.Car

class BmwFactory: CarFactory {
    override fun create(): Car {
        return Car.Builder()
            .brand("BMW")
            .model("X5")
            .engine("Diesel")
            .color("Black")
            .build()
    }
}