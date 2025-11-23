package com.example.myteachera

object TeachersRepository {

    private val allTeachers = listOf(
        Teacher("1", "Иванов Иван Иванович", "411ис", "Доцент", "Кафедра информатики",
            "ivanov@university.ru", "+7-900-123-45-67",
            listOf("https://scholar.google.com", "https://orcid.org/0000-0000-0000"),
            "Кандидат технических наук, автор более 50 научных работ",
            listOf("Программирование", "Базы данных", "Алгоритмы")),

        Teacher("2", "Петрова Мария Сергеевна", "411ис", "Профессор", "Кафедра математики",
            "petrova@university.ru", "+7-900-123-45-68",
            listOf("https://researchgate.net", "https://linkedin.com/in/petrova"),
            "Доктор физико-математических наук, заведующая кафедрой",
            listOf("Математический анализ", "Дифференциальные уравнения")),

        Teacher("3", "Сидоров Алексей Владимирович", "412ис", "Старший преподаватель", "Кафедра программной инженерии",
            "sidorov@university.ru", "+7-900-123-45-69",
            listOf("https://github.com/sidorov", "https://habr.com/ru/users/sidorov"),
            "Аспирант, специалист в области машинного обучения",
            listOf("Алгоритмы и структуры данных", "Машинное обучение")),

        Teacher("4", "Козлова Елена Викторовна", "412ис", "Доцент", "Кафедра информационных систем",
            "kozlova@university.ru", "+7-900-123-45-70",
            listOf("https://researchgate.net/kozlova", "https://orcid.org/0000-0000-0001"),
            "Кандидат экономических наук",
            listOf("Экономика информационных систем", "Управление проектами")),

        Teacher("5", "Николаев Дмитрий Петрович", "413ис", "Профессор", "Кафедра компьютерных наук",
            "nikolaev@university.ru", "+7-900-123-45-71",
            listOf("https://scholar.google.com/nikolaev", "https://scopus.com/nikolaev"),
            "Доктор технических наук, член-корреспондент РАН",
            listOf("Искусственный интеллект", "Нейронные сети", "Компьютерное зрение")),

        Teacher("6", "Федорова Ольга Игоревна", "413ис", "Доцент", "Кафедра программной инженерии",
            "fedorova@university.ru", "+7-900-123-45-72",
            listOf("https://linkedin.com/in/fedorova", "https://github.com/fedorova"),
            "Кандидат технических наук, специалист по тестированию ПО",
            listOf("Тестирование программного обеспечения", "Качество ПО"))
    )

    fun getTeachersForGroup(group: String): List<Teacher> {
        return allTeachers.filter { it.group == group }
    }

    fun getTeacherById(id: String): Teacher? {
        return allTeachers.find { it.id == id }
    }
}