//class Weapon {
//    var name: String = "Оружие"
//    var damage: Int = 10
//    var durability: Int = 100
//    var type: String = "Обычное"
//
//    fun showInfo() {
//        println("Оружие: $name | Урон: $damage | Прочность: $durability | Тип: $type")
//    }
//
//    fun use() {
//        if (durability > 0) {
//            durability -= 10
//            println("Оружие использовано. Прочность: $durability")
//            if (durability <= 0) {
//                println("Оружие сломано!")
//            }
//        } else {
//            println("Оружие сломано!")
//        }
//    }
//
//    fun upgrade(bonus: Int) {
//        damage += bonus
//        println("Оружие улучшено! Новый урон: $damage")
//    }
//}