//fun main() {
//    val naruto = Hero()
//    naruto.name = "Наруто Узумаки"
//    naruto.gender = "Мужской"
//    naruto.role = "Хокаге"
//    naruto.hp = 200
//    naruto.mp = 150
//    naruto.level = 50
//    naruto.element = "Ветер"
//
//    val sasuke = Hero()
//    sasuke.name = "Саске Учиха"
//    sasuke.gender = "Мужской"
//    sasuke.role = "Шиной-отступник"
//    sasuke.hp = 120
//    sasuke.mp = 180
//    sasuke.level = 45
//    sasuke.element = "Огонь"
//
//    val gojo = Hero()
//    gojo.name = "Годжо Сатору"
//    gojo.gender = "Мужской"
//    gojo.role = "Маг Проклятий"
//    gojo.hp = 160
//    gojo.mp = 300
//    gojo.level = 60
//    gojo.element = "Безграничность"
//
//    naruto.sayHello()
//    naruto.showStats()
//    naruto.meditate()
//    naruto.takeDamage(30)
//
//    repeat(10) { naruto.castSpell() }
//    naruto.heal()
//    naruto.heal()
//
//    naruto.greet("Саске")
//    naruto.greet(naruto.name)
//
//    val orochimaru = Enemy()
//    orochimaru.name = "Орочинару"
//    orochimaru.element = "Ветер"
//
//    naruto.showStats()
//    println("Наруто увидел врага ${orochimaru.name}! Его здоровье - ${orochimaru.hp}")
//    naruto.attack(orochimaru, 25)
//
//    naruto.castSpellOn(orochimaru, "Расенган", 30)
//
//    val kakashi = Hero()
//    kakashi.name = "Какаши"
//    kakashi.role = "Шиноби"
//    kakashi.element = "Молния"
//    kakashi.mp = 100
//
//    naruto.duel(kakashi)
//
//    val quest = Quest()
//    quest.init(
//        title = "Охота на тролля",
//        reward = 500,
//        duration = 3,
//        difficulty = "Средний"
//    )
//    quest.printInfo()
//
//    val quests = mutableListOf<Quest>()
//    for (i in 1..3) {
//        println("Добавим квест #$i")
//        val q = Quest()
//        print("Название: ")
//        val title = readln()
//        print("Время (ч): ")
//        val duration = readln().toInt()
//        print("Награда: ")
//        val reward = readln().toInt()
//        print("Сложность: ")
//        val difficulty = readln()
//
//        q.init(title, duration, reward, difficulty)
//        quests.add(q)
//        println()
//    }
//
//    println("Все доступные квесты:")
//    for (q in quests) {
//        q.printInfo()
//    }
//
//    val sword = Weapon()
//    sword.name = "Экскалибур"
//    sword.damage = 25
//    sword.type = "Легендарное"
//    sword.showInfo()
//    sword.use()
//    sword.upgrade(10)
//    sword.showInfo()
//
//    val guild = GuildHero()
//    guild.name = "Авантюристы"
//    guild.addMember(naruto)
//    guild.addMember(sasuke)
//    guild.addMember(gojo)
//    guild.showMembers()
//    println("Средний уровень гильдии: ${guild.averageLevel()}")
//}