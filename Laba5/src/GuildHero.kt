//class GuildHero {
//    var name: String = "Гильдия"
//    var members = mutableListOf<Hero>()
//
//    fun addMember(hero: Hero) {
//        members.add(hero)
//        println("Герой ${hero.name} добавлен в гильдию $name")
//    }
//
//    fun showMembers() {
//        println("Члены гильдии $name:")
//        for (hero in members) {
//            hero.showStats()
//        }
//    }
//
//    fun averageLevel(): Double {
//        if (members.isEmpty()) return 0.0
//        val totalLevel = members.sumOf { it.level }
//        return totalLevel.toDouble() / members.size
//    }
//}