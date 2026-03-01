package ru.nickolay.thirdandfourthtask.fourthTask.builder

class Car private constructor(
    val brand: String,
    val model: String,
    val engine: String,
    val color: String
) {
    class Builder {
        private var brand: String = ""
        private var model: String = ""
        private var engine: String = ""
        private var color: String = "Red"

        fun brand(brand: String) = apply {
            this.brand = brand
        }

        fun model(model: String) = apply {
            this.model = model
        }

        fun engine(engine: String) = apply {
            this.engine = engine
        }

        fun color(color: String) = apply {
            this.color = color
        }

        fun build(): Car {
            return Car(
                brand = brand,
                model = model,
                engine = engine,
                color = color
            )
        }
    }
}