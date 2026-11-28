# Проєкт “Консольна гра "Камінь, Ножиці, Папір”

## 1. Вимоги (Проста Імплементація)

### 1.1. Загальні правила

- **Мета:** Перемогти суперника в серії раундів (до 3 перемог), обравши камінь ножиці або папір, який б'є об'єкт опонента.
- **Гравці:** 1 гравець (Людина) проти 1 AI-алгоритма (Комп'ютера).
- **Перемога:** Гравець виграє, якщо він обрав камінь, а противник ножиці, або якщо він обрав ножиці, а противник папір, або ж якщо він обрав папір, а противник камінь.
- **Поразка:** Гравець програє, якщо він обрав ножиці, а противник камінь, або якщо він обрав папір, а противник ножиці, або ж якщо він обрав камінь, а противник папір.
- **Нічия:** В раунді нічия буде, коли обидва гравця обирають один і той самий об'єкт, раунд переграється, очки не змінюються. В серії раундів нічиї не буде, адже тут серія до трьох перемог, хто перший виграє 3 рази, той і буде переможцем.

### 1.2. Ігрові сутності

- **3 об'єкти:** Камінь, ножиці та папір.
- **Підрахунок стратегій:**
  - **Камінь:** перемагає ножиці, але програє папіру.
  - **Ножиці:** перемагають папір, але програють каменю.
  - **Папір:** перемагає камінь, але програє ножицям.

### 1.3. Ігровий процес

1. Гра починається. Йде лічилка-віршик "Камінь, ножиці, папір, раз, два, три!", виводиться в консолі.
2. **Хід гравця:**
   - Гравець обирає 1 з 3 варіантів: камінь, ножиці або папір.
   - Він вводить в консоль букву К (Камінь), Н (Ножиці), П (Папір), рахується і нижній регістр і латинські літери (кирилиця: "К/к", "Н/н", "П/п"), (латиниця: "K/k", "H/h", "P/p").
   - Якщо він вводить, щось інше в консолі виводиться повідомлення "Невірний вибір, введіть К (Камінь), Н (Ножиці) або П (Папір), введіть ще раз".
   - Раунд при цьому не зараховується, тобто гравець не втрачає набуті бали (кількість перемог).
   - Гравець може вийти з гри, написавши "стоп" або "stop", регістр не враховується, вихід під час гри означає поразку.
3. **Хід Комп'ютера:**
   - В цей час комп'ютер (ШІ-алгоритм) теж обирає свій варіант.
   - Комп'ютер використовує частотний алгоритм: дивиться, що гравець вибирав найчастіше, і ставить те, що це б'є. У першому раунді та коли кілька варіантів обрані однаково часто, комп'ютер обирає варіант об'єкта випадково.
4. **Визначення переможця:** по пункту 1.2. Ігрові сутності (Підрахунок стратегій).
5. **Додатково:** після кожного раунду показується рахунок.

### 1.4. Поза скоупом (Scope)

У цій простій імплементації ВІДСУТНІ:

  - GUI (Графічний інтерфейс), Бази даних, REST API та мережі.
  - Підключення нейромереж, тобто LLM на кшталт Claude або ChatGPT, як суперника.
  - Гра двох людей один проти одного або інші комбінації.
  - Збереження рахунку чи рекордів між запусками.
  - Вибір складності чи інших AI-стратегій (алгоритмів).
  - Реальний таймер на час лічилки.
  - Налаштування числа раундів (завжди до 3 перемог).

## 2. Дизайн Системи (Проєктування)

Система буде побудована на принципах SOLID та Інверсії Залежностей (DIP), щоб розділити відповідальності та забезпечити гнучкість.

### 2.1. Архітектурні принципи

1. **SRP (Принцип єдиної відповідальності):** кожен клас відповідає лише за одну річ.
   - Move визначає, який об'єкт який б'є.
   - GameRules визначає результат раунду та кінець гри (до 3 перемог).
   - Player обирає хід.
   - GameDisplay виводить повідомлення в консоль і зчитує введення.
   - GameController керує порядком раундів і рахує перемоги.
2. **DIP (Принцип інверсії залежностей):**
   - GameController залежить лише від інтерфейсів Player, GameRules та GameDisplay, а не від конкретних класів.
   - Усі залежності передаються в GameController через конструктор.
   - Конкретні об'єкти створює лише Main.

### 2.2. Компоненти (Інтерфейси та Класи)

1. **Моделі:**
   - Move (enum): ROCK, SCISSORS, PAPER, метод beats(Move other).
   - RoundResult (enum): HUMAN_WIN, COMPUTER_WIN, DRAW.
2. **Інтерфейс Player:**
   - chooseMove() повертає хід, або порожній результат, якщо гравець ввів "стоп".
   - rememberOpponentMove(Move move) повідомляє, що обрав суперник у минулому раунді.
   - HumanPlayer отримує хід через GameDisplay. Він приймає К, Н або П, а при невірному введенні просить ввести ще раз.
   - FrequencyComputerPlayer (ШІ) ставить те, що б'є найчастіший вибір гравця. Поки історії ходів немає, він обирає випадково.
3. **Інтерфейс GameRules:**
   - determineRoundResult(Move human, Move computer) визначає результат раунду.
   - isGameOver(int humanWins, int computerWins) перевіряє, чи хтось набрав 3 перемоги.
   - StandardGameRules реалізує правила з пункту 1.2.
4. **Інтерфейс GameDisplay:**
   - showCountdown() виводить лічилку.
   - askMove() зчитує введення гравця.
   - showInvalidInput() виводить повідомлення про невірний вибір.
   - showRound(Move human, Move computer, RoundResult result) показує ходи та результат раунду.
   - showScore(int humanWins, int computerWins) показує рахунок.
   - showFinalResult(boolean humanWon) показує переможця гри.
   - ConsoleGameDisplay реалізує вивід у консоль.
5. **GameController:**
   - Отримує Player гравця, Player комп'ютера, GameRules та GameDisplay через конструктор.
   - Якщо гравець ввів "стоп", не набравши 3 перемог, GameController фіксує його поразку.

### 2.3. UML-діаграма (спрощена)

```mermaid
classDiagram
    class Player {
        <<interface>>
        +chooseMove() Optional~Move~
        +rememberOpponentMove(Move)
    }
    class GameRules {
        <<interface>>
        +determineRoundResult(Move, Move) RoundResult
        +isGameOver(int, int) boolean
    }
    class GameDisplay {
        <<interface>>
        +showCountdown()
        +askMove() String
        +showInvalidInput()
        +showRound(Move, Move, RoundResult)
        +showScore(int, int)
        +showFinalResult(boolean)
    }
    class HumanPlayer {
        -GameDisplay display
        +chooseMove() Optional~Move~
        +rememberOpponentMove(Move)
    }
    class FrequencyComputerPlayer {
        -Map moveCounts
        -Random random
        +chooseMove() Optional~Move~
        +rememberOpponentMove(Move)
    }
    class StandardGameRules {
        +determineRoundResult(Move, Move) RoundResult
        +isGameOver(int, int) boolean
    }
    class ConsoleGameDisplay {
        -Scanner scanner
        +showCountdown()
        +askMove() String
        +showInvalidInput()
        +showRound(Move, Move, RoundResult)
        +showScore(int, int)
        +showFinalResult(boolean)
    }
    class GameController {
        -Player human
        -Player computer
        -GameRules rules
        -GameDisplay display
        +play()
    }
    class Main {
        +main()
    }

    Player <|.. HumanPlayer : implements
    Player <|.. FrequencyComputerPlayer : implements
    GameRules <|.. StandardGameRules : implements
    GameDisplay <|.. ConsoleGameDisplay : implements
    GameController --> Player : uses
    GameController --> GameRules : uses
    GameController --> GameDisplay : uses
    HumanPlayer --> GameDisplay : uses
    Main ..> GameController : creates
    Main ..> HumanPlayer : creates
    Main ..> FrequencyComputerPlayer : creates
    Main ..> StandardGameRules : creates
    Main ..> ConsoleGameDisplay : creates
```
