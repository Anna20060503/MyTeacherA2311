package com.example.myteachera

object TeacherScheduleRepository {

    // Пара типовых расписаний, чтобы не дублировать одно и то же
    private val scheduleTypeA = listOf(
        TeacherSchedule("Понедельник", "09:00–12:15"),
        TeacherSchedule("Среда",       "09:00–12:15"),
        TeacherSchedule("Пятница",     "10:00–12:00")
    )

    private val scheduleTypeB = listOf(
        TeacherSchedule("Вторник", "11:00–15:00"),
        TeacherSchedule("Четверг", "11:00–15:00")
    )

    private val scheduleTypeC = listOf(
        TeacherSchedule("Понедельник", "13:00–16:00"),
        TeacherSchedule("Среда",       "13:00–16:00")
    )

    private val scheduleTypeD = listOf(
        TeacherSchedule("Вторник", "08:30–11:30"),
        TeacherSchedule("Пятница", "08:30–11:30")
    )

    // Расписание по id преподавателя (из TeachersRepository)
    private val scheduleByTeacherId: Map<String, List<TeacherSchedule>> = mapOf(
        // 411ис: id 1–10
        "1"  to scheduleTypeA,
        "2"  to scheduleTypeB,
        "3"  to scheduleTypeA,
        "4"  to scheduleTypeB,
        "5"  to scheduleTypeC,
        "6"  to scheduleTypeD,
        "7"  to scheduleTypeA,
        "8"  to scheduleTypeB,
        "9"  to scheduleTypeC,
        "10" to scheduleTypeD,

        // 412ис: id 11–20
        "11" to scheduleTypeA,
        "12" to scheduleTypeC,
        "13" to scheduleTypeB,
        "14" to scheduleTypeA,
        "15" to scheduleTypeD,
        "16" to scheduleTypeB,
        "17" to scheduleTypeC,
        "18" to scheduleTypeA,
        "19" to scheduleTypeD,
        "20" to scheduleTypeB,

        // 413ис: id 21–30
        "21" to scheduleTypeA,
        "22" to scheduleTypeB,
        "23" to scheduleTypeC,
        "24" to scheduleTypeD,
        "25" to scheduleTypeA,
        "26" to scheduleTypeC,
        "27" to scheduleTypeB,
        "28" to scheduleTypeD,
        "29" to scheduleTypeA,
        "30" to scheduleTypeB,

        // 414ис: id 31–40
        "31" to scheduleTypeA,
        "32" to scheduleTypeC,
        "33" to scheduleTypeB,
        "34" to scheduleTypeD,
        "35" to scheduleTypeA,
        "36" to scheduleTypeB,
        "37" to scheduleTypeC,
        "38" to scheduleTypeD,
        "39" to scheduleTypeA,
        "40" to scheduleTypeB
    )

    fun getScheduleForTeacher(teacherId: String): List<TeacherSchedule> =
        scheduleByTeacherId[teacherId] ?: emptyList()

    fun getAllTeacherIds(): Set<String> = scheduleByTeacherId.keys
}