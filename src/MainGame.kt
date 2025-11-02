import kotlin.random.Random

fun main() {
    val characters = listOf<Character>(
        Character("BarGuy", "Алексей", "М", "\"К вам можно?\"\n" +
                "\"Я укрывался в пабе, но...\"\n" +
                "\"Меня просто выгнали.\"\n" +
                "\"За что? Хм. Не каждый выдерживает\nмой темперамент.\"\n" +
                "\"Но я не обижаю никого, не подумай.\nПросто... тошно иногда. Сам\nпонимаешь.\"\n" +
                "\"Что думаешь? Впустишь?\"", "Гостинная", false),
        Character("CashierGirl", "Анастасия", "Ж", "\"Здравствуйте!\"\n" +
                "\"Извините, что так поздно, днем как-\nто жарко, по телевизору говорили,\nчто лучше не выходить при солнце.\"\n" +
                "\"Не найдется ли у вас местечка для\nменя?\"", "Кладовка", true),
        Character("Phantom", "Грегорий", "М", "\"Здравствуйте. Мне нужно укрытие.\"\n" +
                "\"Я думаю, вы уже поняли, откуда я\nтакой взялся.\"\n" +
                "\"Обещаю, что не буду никому мешать.\"", "Кухня", false),
        Character("ParentlessTeen", "Саша", "Ж", "\"Здрасте. Ну... привет, наверно, если\nтак удобнее\"\n" +
                "\"Это твой, то есть, ваш дом?\"\n" +
                "\"Мне, короче, неловко, но... вы могли\nбы меня впустить, чтобы переждать\nследующий день?\"", "Кухня",
            Random.nextBoolean()),
        Character("TheWidow", "Эвелин", "Ж", "\"...\"\n" +
                "\"Я могу у тебя отдохнуть?\"\n" +
                "\"Я очень устала. Если не отдохну -\nпросто упаду под окнами.\"\n" +
                "\"Это? Это мой муж.\nОн мёртв.\"", "Ванна", false),
        Character("MedicGirl", "Мари", "Ж", "\"Хоть бы этот дом не был заброшен...\"\n" +
                "\"Ох, здравствуйте, простите что так\nпоздно, но, к сожалению, в утреннее\nвремя ходить по городу просто невозможно.\"\n" +
                "\"Хотелось бы отдохнуть у вас. Я не займу много места.\nЕсли вы ранены, я могу подлатать,\nаптечка у меня всегда при себе.\"", "Кухня",
            Random.nextBoolean()),
        Character("Wireface", "Лука", "М", "\"Пффыыв.\"\n" +
                "\"Пффыыыы.\"", "Кладовка", false),
        Character("LittleGirl", "Настя", "Ж", "\"З-зд-здрасте.\"\n" +
                "\"Пустите м-меня.\"\n" +
                "\"Мо-мо-моего па-па...\"\n" +
                "\"Убили па-па-пу.\"", "Кухня", false),
        Character("Firefighter", "Дмитрий", "М", "\"Привет, кх-кх.\"\n" +
                "\"Впустишь, приятель?\"\n" +
                "\"Я попал под дневной свет, кх-кх, пока\nтушил лесные пожары.\"\n" +
                "\"Я остался последним из бригады.\"\n" +
                "\"Остальные же, кх-кх... их просто не\nотпустило начальство.\"\n" +
                "\"И они остались на вечную смену.\"", "Гостинная", false)
    )
    val endings = listOf("Вы остались в доме одни. Бледный, худой мужчина выбил вашу дверь и сломал вам шею.",
        "В вашем доме остались гости! Они переубивали всех людей, а вас сделали одним из них.",
        "В вашем доме остались только люди. Вы в безопасности!")
    var nightIndex: Int = 1
    var dayIndex: Int = 1
    var repeatNight: Int = 3
    var repeatDay: Int = 3
    var characterIndex = 0
    val kitchen: MutableList<Character> = mutableListOf()
    val bathroom: MutableList<Character> = mutableListOf()
    val livingRoom: MutableList<Character> = mutableListOf()
    val closet: MutableList<Character> = mutableListOf()
    var repeatCycle: Int = 3

    while (repeatCycle > 0) {
        println("========== НОЧЬ $nightIndex ==========")
        while (repeatNight > 0) {
            val character = characters[characterIndex]
            val room = character.room
            println("Раздался стук в дверь. Подойдя к ней, вы присматриваетесь в глазок. Перед вами стоит ${character.name}.")
            println(character.dialogue)
            println("1. Впустить")
            println("2. Не впускать")
            print("Ваш выбор: ")
            val choiceInput = readln()
            if (choiceInput == "1") {
                println("${character.name} теперь живёт у вас.")
                character.isIn = true
                when (room) {
                    "Кухня" -> {
                        kitchen.add(character)
                    }

                    "Ванна" -> {
                        bathroom.add(character)
                    }

                    "Гостинная" -> {
                        livingRoom.add(character)
                    }

                    "Кладовка" -> {
                        closet.add(character)
                    }
                }
            } else if (choiceInput == "2") {
                print("${character.name} ")
                print(if (character.gender == "М") "ушёл." else "ушла.")
                println()
            } else {
                println("Некорректный ввод.")
            }
            repeatNight--
            characterIndex++
            println()
            if (repeatNight == 0) {
                println("Похоже сегодня больше никто не придёт.")
                break
            }
        }

        println()
        println("========== ДЕНЬ $dayIndex ==========")
        while (repeatDay > 0) {
            if (!checkHome(kitchen, bathroom, closet, livingRoom)) {
                println("Проснувшись рано утром и посмотрев новости, вы решаете\nобойти свой дом и проверить новопришедших постояльцев.")
            } else {
                println("Дома никого нет... Вам ничего не остаётся, кроме как пойти спать.")
                break
            }
            if (characters[5] in kitchen && characters[2] in kitchen) {
                kitchen.removeAt(kitchen.indexOf(characters[2]))
                closet.add(characters[2])
            }
            println("1. Гостинная")
            println("2. Кухня")
            println("3. Кладовка")
            println("4. Ванна")
            println("5. Пойти спать")
            print("Ваш выбор: ")
            val roomInput = readln()
            when (roomInput) {
                "1" -> {
                    if (livingRoom.isNotEmpty()) {
                        checkPeople(livingRoom)
                        checkDeath(livingRoom)
                    } else {
                        println("В этой комнате пусто.")
                    }
                }

                "2" -> {
                    if (kitchen.isNotEmpty()) {
                        checkPeople(kitchen)
                        checkDeath(kitchen)
                    } else {
                        println("В этой комнате пусто.")
                    }
                }

                "3" -> {
                    if (closet.isNotEmpty()) {
                        checkPeople(closet)
                        checkDeath(closet)
                    } else {
                        println("В этой комнате пусто.")
                    }
                }

                "4" -> {
                    if (bathroom.isNotEmpty()) {
                        checkPeople(bathroom)
                        checkDeath(bathroom)
                    } else {
                        println("В этой комнате пусто.")
                    }
                }
                "5" -> {
                    repeatDay--
                    println("Вы идёте в спальню и через пару минут вырубаетесь.")
                    break
                }
                else -> println("Некорректный ввод.")
            }
            repeatDay--
            println()
            if (repeatDay == 0) {
                println("У вас совсем не осталось сил, поэтому вы идёте в спальню и укладываетесь спать.")
            }
        }
        repeatCycle--
        nightIndex++
        dayIndex++
        repeatNight = 3
        repeatDay = 3
        println()
        if (repeatCycle == 0) {
            showStats(characters, endings)
        }
    }
}

fun showStats(characters: List<Character>, endings: List<String>) {
    var visitorsCount = 0
    var humansCount = 0
    var deadVisitors = 0
    var deadHumans = 0

    for (character in characters) {
        if (character.isIn) {
            if (character.isVisitor) {
                visitorsCount++
                if (character.isDead) {
                    deadVisitors++
                }
            } else {
                humansCount++
                if (character.isDead) {
                    deadHumans++
                }
            }
        }
    }

    if (visitorsCount - deadVisitors > humansCount - deadHumans) {
        println(endings[1])
    } else if (humansCount != 0 && visitorsCount == 0) {
        println(endings[2])
    } else if (humansCount == 0 && visitorsCount == 0) {
        println(endings[0])
    }

    println()
    println("========== ИГРА ОКОНЧЕНА ==========")
    println()
    println("========== ВАШA CTATИСТИКА =========")
    println("Количество Гостей, которых вы впустили в дом: $visitorsCount")
    println("Количество людей, которых вы впустили в дом: $humansCount")
    println("Количество мертвых Гостей: $deadVisitors")
    println("Количество мертвых людей: $deadHumans")
    println("======================================")
}

fun checkDeath(room: MutableList<Character>) {
    val toRemove = mutableListOf<Character>()
    for (person in room) {
        if (person.isDead) {
            toRemove.add(person)
        }
    }
    room.removeAll(toRemove)
}

fun checkHome(room1: MutableList<Character>,
              room2: MutableList<Character>,
              room3: MutableList<Character>,
              room4: MutableList<Character>,): Boolean {
    return (room1.isEmpty() && room2.isEmpty() && room3.isEmpty() && room4.isEmpty())
}

fun checkPeople(room: MutableList<Character>) {
    println("Кого вы хотите проверить?")
    room.forEachIndexed { index, person ->
        println("${index + 1}. ${person.name}")
    }
    print("Ваш выбор: ")
    val personInput = readln().toInt()
    room.forEachIndexed { index, person ->
        if (personInput - 1 == index) {
            checkPerson(person)
            println("Что будете делать?")
            println("1. Выстрелить")
            println("2. Оставить в покое")
            print("Ваш выбор: ")
            val choiceInput = readln()
            if (choiceInput == "1") {
                println("Вы убили ${person.name}")
                person.isDead = true
            } else if (choiceInput == "2") {
                println("Вы решили оставить ${person.name} в покое.")
            } else {
                println("Некорректный ввод.")
            }
        } else {
            println("Некорректный ввод.")
        }
    }
}

fun checkPerson(character: Character) {
    if (character.id != "Wireface") {
        println("\"Что ты хочешь проверить?\"")
    } else {
        println("Xnj ns ajxtim ghjdthbnm?")
    }
    println("1. Зубы")
    println("2. Руки")
    println("3. Глаза")
    print("Ваш выбор: ")
    val checkInput = readln()
    when (character.id) {
        "BarGuy" -> {
            when (checkInput) {
                "1" -> {
                    println("Жёлтые.")
                }
                "2" -> {
                    println("Чистые ногти.")
                }
                "3" -> {
                    println("Не красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
        "CashierGirl" -> {
            when (checkInput) {
                "1" -> {
                    println("Белые, ровные.")
                }
                "2" -> {
                    println("Грязные ногти.")
                }
                "3" -> {
                    println("Красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
        "Phantom" -> {
            when (checkInput) {
                "1" -> {
                    println("Жёлтые, кривые.")
                }
                "2" -> {
                    println("Грязные ногти.")
                }
                "3" -> {
                    println("Красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
        "ParentlessTeen" -> {
            when (checkInput) {
                "1" -> {
                    println("Кривые.")
                }
                "2" -> {
                    if (character.isVisitor) {
                        println("Чистые ногти, сыпь на руках.")
                    } else {
                        println("Чистые ногти.")
                    }
                }
                "3" -> {
                    println("Не красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
        "TheWidow" -> {
            when (checkInput) {
                "1" -> {
                    println("Белые, дырка между зубами.")
                }
                "2" -> {
                    println("Чистые ногти.")
                }
                "3" -> {
                    println("Красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
        "MedicGirl" -> {
            when (checkInput) {
                "1" -> {
                    if (character.isVisitor) {
                        println("Белые, ровные.")
                    } else {
                        println("Жёлтые.")
                    }
                }
                "2" -> {
                    println("Чистые ногти.")
                }
                "3" -> {
                    println("Не красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
        "Wireface" -> {
            when (checkInput) {
                "1" -> {
                    println("Жёлтые.")
                }
                "2" -> {
                    println("Чистые ногти, следы крови")
                }
                "3" -> {
                    println("Не красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
        "LittleGirl" -> {
            when (checkInput) {
                "1" -> {
                    println("Белые, не хватает зубов.")
                }
                "2" -> {
                    println("Чистые ногти.")
                }
                "3" -> {
                    println("Не красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
        "Firefighter" -> {
            when (checkInput) {
                "1" -> {
                    println("Жёлтые.")
                }
                "2" -> {
                    println("Чистые ногти, обгоревшие руки.")
                }
                "3" -> {
                    println("Красные.")
                }
                else -> println("Некорректный ввод.")
            }
        }
    }
}