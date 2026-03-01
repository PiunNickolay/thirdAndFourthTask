package ru.nickolay.thirdandfourthtask.fourthTask.factory

import ru.nickolay.thirdandfourthtask.fourthTask.builder.Car

interface CarFactory {
    fun create(): Car
}