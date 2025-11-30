package course_work;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class CourseWork extends JFrame {
    private JTextArea outputArea;
    
    public CourseWork() {
        setupUI();
    }
    
    private void setupUI() {
        setTitle("Курсовая - ООП лабы");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Панель кнопок
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        
        JButton lab1Btn = new JButton("Лаб 1: Герой");
        JButton lab2Btn = new JButton("Лаб 2: Аннотации");
        JButton lab3Btn = new JButton("Лаб 3: Переводчик");
        JButton lab4Btn = new JButton("Лаб 4: Stream API");
        
        // Очищаем вывод при выборе задания
        lab1Btn.addActionListener(e -> {
            outputArea.setText("");
            runLab1();
        });
        lab2Btn.addActionListener(e -> {
            outputArea.setText("");
            runLab2();
        });
        lab3Btn.addActionListener(e -> {
            outputArea.setText("");
            runLab3();
        });
        lab4Btn.addActionListener(e -> {
            outputArea.setText("");
            runLab4();
        });
        
        buttonPanel.add(lab1Btn);
        buttonPanel.add(lab2Btn);
        buttonPanel.add(lab3Btn);
        buttonPanel.add(lab4Btn);
        
        // Область вывода
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        
        // Кнопка очистки
        JButton clearBtn = new JButton("Очистить вывод");
        clearBtn.addActionListener(e -> outputArea.setText(""));
        
        // Компоновка
        setLayout(new BorderLayout());
        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(clearBtn, BorderLayout.SOUTH);
    }
    
    private void runLab1() {
        outputArea.append("=== ЛАБ 1: ГЕРОЙ СО СТРАТЕГИЯМИ ===\n");
        
        // Создаем героя с начальной позицией
        lab1.Hero hero = new lab1.Hero(0, 0, new lab1.WalkStrategy());
        outputArea.append("Создан герой в позиции (0,0), стратегия: Пешком\n\n");
        
        while (true) {
            // Выбор действия
            String[] options = {"Выбрать стратегию", "Переместиться", "Завершить задание"};
            int choice = JOptionPane.showOptionDialog(this,
                "Текущее состояние героя:\n" +
                "Позиция: (" + hero.getXPos() + "," + hero.getYPos() + ")\n" +
                "Стратегия: " + hero.getMoveStrategy() + "\n\n" +
                "Выберите действие:",
                "Управление героем",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);
            
            if (choice == -1 || choice == 2) {
                // Завершение задания
                outputArea.append("Задание завершено. Финальная позиция: (" + 
                    hero.getXPos() + "," + hero.getYPos() + ")\n\n");
                break;
            }
            
            if (choice == 0) {
                // Выбор стратегии
                String[] strategies = {"Пешком", "На лошади", "На драконе"};
                String selectedStrategy = (String) JOptionPane.showInputDialog(this,
                    "Выберите способ перемещения:",
                    "Выбор стратегии",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    strategies,
                    strategies[0]);
                
                if (selectedStrategy != null) {
                    switch (selectedStrategy) {
                        case "Пешком":
                            hero.setMoveStrategy(new lab1.WalkStrategy());
                            break;
                        case "На лошади":
                            hero.setMoveStrategy(new lab1.HorseStrategy());
                            break;
                        case "На драконе":
                            hero.setMoveStrategy(new lab1.DragonStrategy());
                            break;
                    }
                    outputArea.append("Смена стратегии: " + selectedStrategy + "\n");
                }
            }
            
            if (choice == 1) {
                // Перемещение
                JPanel movePanel = new JPanel(new GridLayout(2, 2));
                movePanel.add(new JLabel("Координата X:"));
                JTextField xField = new JTextField("0");
                movePanel.add(xField);
                movePanel.add(new JLabel("Координата Y:"));
                JTextField yField = new JTextField("0");
                movePanel.add(yField);
                
                int result = JOptionPane.showConfirmDialog(this,
                    movePanel,
                    "Введите координаты для перемещения",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
                
                if (result == JOptionPane.OK_OPTION) {
                    try {
                        int x = Integer.parseInt(xField.getText());
                        int y = Integer.parseInt(yField.getText());
                        
                        hero.move(x, y);
                        outputArea.append("Перемещение в (" + x + "," + y + ") с помощью: " + 
                                         hero.getMoveStrategy() + "\n");
                        
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(this,
                            "Ошибка: введите корректные числовые координаты!",
                            "Ошибка",
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
    }
    
    private void runLab2() {
        outputArea.append("=== ЛАБ 2: АННОТАЦИИ И РЕФЛЕКСИЯ ===\n");
        
        try {
            lab2.TestClass testObj = new lab2.TestClass();
            java.lang.reflect.Method[] methods = testObj.getClass().getDeclaredMethods();
            
            for (java.lang.reflect.Method method : methods) {
                if (method.isAnnotationPresent(lab2.Repeat.class) && 
                    !java.lang.reflect.Modifier.isPublic(method.getModifiers())) {
                    
                    lab2.Repeat repeat = method.getAnnotation(lab2.Repeat.class);
                    int runs = repeat.runs();
                    
                    method.setAccessible(true);
                    
                    // Подготавливаем параметры
                    Class<?>[] paramTypes = method.getParameterTypes();
                    Object[] params = new Object[paramTypes.length];
                    for (int i = 0; i < paramTypes.length; i++) {
                        if (paramTypes[i] == String.class) params[i] = "test";
                        else if (paramTypes[i] == int.class) params[i] = 42;
                        else params[i] = null;
                    }
                    
                    outputArea.append("Метод: " + method.getName() + ", запусков: " + runs + "\n");
                    
                    for (int i = 0; i < runs; i++) {
                        method.invoke(testObj, params);
                        outputArea.append("  Запуск " + (i+1) + ": выполнено\n");
                    }
                }
            }
            outputArea.append("\n");
            
        } catch (Exception e) {
            outputArea.append("Ошибка: " + e.getMessage() + "\n\n");
        }
    }
    
    private void runLab3() {
        outputArea.append("=== ЛАБ 3: ПЕРЕВОДЧИК ===\n");
        
        try {
            // Выбор файла словаря
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Выберите файл словаря");
            fileChooser.setCurrentDirectory(new File("."));
            
            int result = fileChooser.showOpenDialog(this);
            if (result != JFileChooser.APPROVE_OPTION) {
                outputArea.append("Файл словаря не выбран\n\n");
                return;
            }
            
            File dictionaryFile = fileChooser.getSelectedFile();
            lab3.Dictionary dictionary = new lab3.Dictionary();
            dictionary.loadDictionary(dictionaryFile.getAbsolutePath());
            outputArea.append("Словарь загружен: " + dictionaryFile.getName() + "\n");
            
            lab3.Translator translator = new lab3.Translator(dictionary);
            
            // Ручной ввод текста
            String inputText = JOptionPane.showInputDialog(this, 
                "Введите текст для перевода:", 
                "Ввод текста", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (inputText == null || inputText.trim().isEmpty()) {
                outputArea.append("Текст не введен\n\n");
                return;
            }
            
            String translated = translator.translateText(inputText);
            
            outputArea.append("Исходный текст: " + inputText + "\n");
            outputArea.append("Перевод: " + translated + "\n\n");
            
        } catch (Exception e) {
            outputArea.append("Ошибка перевода: " + e.getMessage() + "\n\n");
        }
    }
    
    private void runLab4() {
        outputArea.append("=== ЛАБ 4: STREAM API ===\n");
        
        // Диалог выбора метода
        String[] methods = {
            "Среднее значение чисел",
            "Строки с префиксом", 
            "Квадраты уникальных чисел",
            "Последний элемент коллекции",
            "Сумма четных чисел",
            "Map из строк"
        };
        
        String choice = (String) JOptionPane.showInputDialog(this,
            "Выберите метод Stream API:",
            "Выбор метода",
            JOptionPane.QUESTION_MESSAGE,
            null,
            methods,
            methods[0]);
        
        if (choice == null) {
            outputArea.append("Метод не выбран\n\n");
            return;
        }
        
        try {
            switch (choice) {
                case "Среднее значение чисел":
                    runAverageMethod();
                    break;
                case "Строки с префиксом":
                    runStringsMethod();
                    break;
                case "Квадраты уникальных чисел":
                    runSquaresMethod();
                    break;
                case "Последний элемент коллекции":
                    runLastElementMethod();
                    break;
                case "Сумма четных чисел":
                    runEvenSumMethod();
                    break;
                case "Map из строк":
                    runMapMethod();
                    break;
            }
            outputArea.append("\n");
        } catch (Exception e) {
            outputArea.append("Ошибка: " + e.getMessage() + "\n\n");
        }
    }
    
    private void runAverageMethod() {
        String input = JOptionPane.showInputDialog(this,
            "Введите числа через запятую:\nПример: 7, 81, 347",
            "7, 81, 347");
        
        if (input == null) return;
        
        java.util.List<Integer> numbers = parseNumbers(input);
        double result = lab4.StreamClass.getAverage(numbers);
        outputArea.append("Среднее значение " + numbers + " = " + result + "\n");
    }
    
    private void runStringsMethod() {
        String input = JOptionPane.showInputDialog(this,
            "Введите строки через запятую:\nПример: how, are, you",
            "how, are, you");
        
        if (input == null) return;
        
        java.util.List<String> strings = parseStrings(input);
        java.util.List<String> result = lab4.StreamClass.strToUpperPrefix(strings);
        outputArea.append("Строки " + strings + " → " + result + "\n");
    }
    
    private void runSquaresMethod() {
        String input = JOptionPane.showInputDialog(this,
            "Введите числа через запятую:\nПример: 1, 1, 2, 3, 5, 6, 7, 7",
            "1, 1, 2, 3, 5, 6, 7, 7");
        
        if (input == null) return;
        
        java.util.List<Integer> numbers = parseNumbers(input);
        java.util.List<Integer> result = lab4.StreamClass.squareSingleNumber(numbers);
        outputArea.append("Квадраты уникальных " + numbers + " → " + result + "\n");
    }
    
    private void runLastElementMethod() {
        String input = JOptionPane.showInputDialog(this,
            "Введите элементы через запятую:\nПример: apple, banana, cherry",
            "apple, banana, cherry");
        
        if (input == null) return;
        
        java.util.List<String> elements = parseStrings(input);
        try {
            String result = lab4.StreamClass.getLastElement(elements);
            outputArea.append("Последний элемент " + elements + " = " + result + "\n");
        } catch (java.util.NoSuchElementException e) {
            outputArea.append("Ошибка: " + e.getMessage() + "\n");
        }
    }
    
    private void runEvenSumMethod() {
        String input = JOptionPane.showInputDialog(this,
            "Введите числа через запятую:\nПример: 1, 2, 3, 4, 5, 6, 7, 8",
            "1, 2, 3, 4, 5, 6, 7, 8");
        
        if (input == null) return;
        
        java.util.List<Integer> numbers = parseNumbers(input);
        int[] array = numbers.stream().mapToInt(i -> i).toArray();
        int result = lab4.StreamClass.getEvenSum(array);
        outputArea.append("Сумма четных " + numbers + " = " + result + "\n");
    }
    
    private void runMapMethod() {
        String input = JOptionPane.showInputDialog(this,
            "Введите строки через запятую:\nПример: apple, banana, cherry",
            "apple, banana, cherry");
        
        if (input == null) return;
        
        java.util.List<String> strings = parseStrings(input);
        java.util.Map<Character, String> result = lab4.StreamClass.getStringsMap(strings);
        outputArea.append("Map из строк " + strings + " → " + result + "\n");
    }
    
    // Вспомогательные методы для парсинга
    private java.util.List<Integer> parseNumbers(String input) {
        return java.util.Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .collect(java.util.stream.Collectors.toList());
    }
    
    private java.util.List<String> parseStrings(String input) {
        return java.util.Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(java.util.stream.Collectors.toList());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CourseWork().setVisible(true);
        });
    }
}