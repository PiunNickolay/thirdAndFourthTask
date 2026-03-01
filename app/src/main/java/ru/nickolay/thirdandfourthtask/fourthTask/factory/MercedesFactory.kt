package ru.nickolay.thirdandfourthtask.fourthTask.factory

import ru.nickolay.thirdandfourthtask.fourthTask.builder.Car

class MercedesFactory: CarFactory {
    override fun create(): Car {
        return Car.Builder()
            .brand("Mercedes")
            .model("S63")
            .engine("Petrol")
            .color("White")
            .build()
    }
}