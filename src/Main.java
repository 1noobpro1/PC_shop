import java.util.List;
import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        int choice = 0;
        Scanner scanner = new Scanner(System.in);
        Computer computer = new Computer();

        while (true) {
            System.out.println("Выберите действие: ");
            System.out.println("1. Добавить компонент в корзину");
            System.out.println("2. Удалить компонент из корзины");
            System.out.println("3. Показать все компоненты");
            System.out.println("4. Посчитать общую стоимость");
            System.out.println("5. Отсортировать по цене");
            System.out.println("6. Найти компоненты по максимальной цене");
            System.out.println("7. Добавить элемент в сборку");
            System.out.println("8. Показать текущую сборку");
            System.out.println("9. Удалить элемент из сборки");
            System.out.println("10. Запись в файл");
            System.out.println("11. Чтение из файла");
            System.out.println("12. Выход");

            boolean validInput = false;
            while (!validInput) {
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                    validInput = true;
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: Неверный ввод. Попробуйте снова.");
                }
            }

            switch (choice) {
                case 1:
                    System.out.println("Введите тип компонента (Процессор, Видеокарта, Материнская плата, Оперативная память, Накопитель, Блок питания): ");
                    String type = scanner.nextLine();
                    System.out.println("Введите название компонента: ");
                    String name = scanner.nextLine();
                    System.out.println("Введите цену компонента: ");
                    double price = 0;
                    validInput = false;
                    while (!validInput) {
                        try {
                            price = Double.parseDouble(scanner.nextLine());
                            if (price < 0){
                                System.out.println("Цена не может быть отрицательной. Пожалуйста, введите корректную цену.");
                                }
                            else validInput = true;
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: Неверный ввод. Попробуйте снова.");
                        }
                    }
                    Components component;
                    try {
                        switch (type) {
                            case "Процессор":
                                component = new Processor(name, price);
                                break;
                            case "Видеокарта":
                                component = new GraphicCard(name, price);
                                break;
                            case "Материнская плата":
                                component = new Motherboard(name, price);
                                break;
                            case "Оперативная память":
                                component = new RAM(name, price);
                                break;
                            case "Накопитель":
                                component = new Storage(name, price);
                                break;
                            case "Блок питания":
                                component = new PowerSupply(name, price);
                                break;
                            default:
                                System.out.println("Неверное название компонента.");
                                continue;
                        }
                        computer.addComponent(component);
                        System.out.println("Компонент добавлен.");
                    } catch (InvalidComponentException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    System.out.println();
                    break;
                case 2:
                    List<Components> components = computer.getComponents();
                    if (components.isEmpty()) {
                        System.out.println("Корзина пуста.");
                        break;
                    }
                    for (int i = 0; i < components.size(); i++) {
                        System.out.println((i + 1) + ". " + components.get(i));
                    }
                    System.out.println("Введите номер элемента для удаления из корзины:");
                    System.out.println("Для выхода в меню введите 0");
                    int indexdel = 0;
                    validInput = false;
                    while (!validInput) {
                        try {
                            indexdel = Integer.parseInt(scanner.nextLine()) - 1;
                            if (indexdel >= 0 && indexdel < components.size()) {
                                computer.componentsDelete(indexdel);
                                validInput = true;
                            }
                            else if (indexdel == -1) {
                                System.out.println("Выход в меню");
                                break;
                            }
                            else System.out.println("Неверный выбор. Попробуйте снова.");
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: Неверный ввод. Попробуйте снова.");
                        }
                    }
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Все компоненты:");
                    computer.print();
                    System.out.println();
                    break;

                case 4:
                    System.out.println("Общая стоимость: " + computer.totalPrice());
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Выберите вариант сортировки:");
                    System.out.println("1. По убыванию цены");
                    System.out.println("2. По возрастанию цены");
                    int sortChoice = 0;
                    validInput = false;
                    while (!validInput) {
                        try {
                            sortChoice = Integer.parseInt(scanner.nextLine());
                            validInput = true;
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: Неверный ввод. Попробуйте снова.");
                        }
                    }
                    switch (sortChoice) {
                        case 1:
                            computer.sort1();
                            System.out.println("Компоненты отсортированы по убыванию цены.");
                            break;
                        case 2:
                            computer.sort2();
                            System.out.println("Компоненты отсортированы по возрастанию цены.");
                            break;
                        default:
                            System.out.println("Неверный выбор. Попробуйте снова.");
                    }
                    System.out.println();
                    break;

                case 6:
                    System.out.println("Введите максимальную цену: ");
                    double maxPrice = 0;
                    validInput = false;
                    while (!validInput) {
                        try {
                            maxPrice = Double.parseDouble(scanner.nextLine());
                            if (maxPrice < 0) {
                                System.out.println("Максимальная цена не может быть отрицательной. Пожалуйста, введите корректную цену.");
                            } else {
                                validInput = true;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: Неверный ввод. Попробуйте снова.");
                        }
                    }
                    List<Components> result = computer.maxPrice(maxPrice);
                    System.out.println("Найденные компоненты:");
                    for (Components comp : result) {
                        System.out.println(comp);
                    }
                    System.out.println();
                    break;

                case 7:
                    System.out.println("Выберите тип компонента для добавления в сборку:");
                    System.out.println("1. Процессор");
                    System.out.println("2. Видеокарта");
                    System.out.println("3. Материнская плата");
                    System.out.println("4. Оперативная память");
                    System.out.println("5. Накопитель");
                    System.out.println("6. Блок питания");
                    int choice1 = 0;
                    validInput = false;
                    while (!validInput) {
                        try {
                            choice1 = Integer.parseInt(scanner.nextLine());
                            validInput = true;
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: Неверный ввод. Попробуйте снова.");
                        }
                    }
                    String Type = "";
                    switch (choice1) {
                        case 1:
                            Type = "Processor";
                            break;
                        case 2:
                            Type = "Graphic Card";
                            break;
                        case 3:
                            Type = "Motherboard";
                            break;
                        case 4:
                            Type = "RAM";
                            break;
                        case 5:
                            Type = "Storage";
                            break;
                        case 6:
                            Type = "Power Supply";
                            break;
                        default:
                            System.out.println("Неверный выбор. Попробуйте снова.");
                            continue;
                    }
                    List<Components> select = computer.selection(Type);
                    if (select.isEmpty()) {
                        System.out.println("Выбранные компоненты отсутствуют в корзине");
                        System.out.println();
                        break;
                    }
                    for (int i = 0; i < select.size(); i++) {
                        System.out.println((i + 1) + ". " + select.get(i));
                    }
                    System.out.println("Выберите номер компонента для добавления в сборку:");
                    System.out.println("Для выхода в меню введите 0");
                    int index = 0;
                    validInput = false;
                    while (!validInput) {
                        try {
                            index = Integer.parseInt(scanner.nextLine()) - 1;
                            if (index >= 0 && index < select.size()) {
                                computer.addToSetup(select.get(index));
                                System.out.println("Компонент добавлен в сборку.");
                                validInput = true;
                            }
                            else if (index == -1) {
                                System.out.println("Выход в меню");
                                break;
                            }
                            else System.out.println("Неверный выбор. Попробуйте снова.");
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: Неверный ввод. Попробуйте снова.");
                        }
                    }
                    System.out.println();
                    break;

                case 8:
                    System.out.println("Текущая сборка:");
                    computer.printSetup();
                    System.out.println("Цена всей сборки: " + computer.totalPriceSetup());
                    System.out.println();
                    break;

                case 9:
                    List<Components> setup = computer.getSetup();
                    if (setup.isEmpty()) {
                        System.out.println("Сборка пуста.");
                        break;
                    }
                    for (int i = 0; i < setup.size(); i++) {
                        System.out.println((i + 1) + ". " + setup.get(i));
                    }
                    System.out.println("Введите номер элемента для удаления из сборки:");
                    System.out.println("Для выхода в меню введите 0");
                    int indexdel2 = 0;
                    validInput = false;
                    while (!validInput) {
                        try {
                            indexdel2 = Integer.parseInt(scanner.nextLine()) - 1;
                            if (indexdel2 >= 0 && indexdel2 < setup.size()) {
                                computer.setupDelete(indexdel2);
                                validInput = true;
                            }
                            else if (indexdel2 == -1) {
                                System.out.println("Выход в меню");
                                break;
                            }
                            else System.out.println("Неверный выбор. Попробуйте снова.");
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: Неверный ввод. Попробуйте снова.");
                        }
                    }
                    System.out.println();
                    break;
                case 10:
                    System.out.println("Введите имя файла для сохранения:");
                    String saveFileName = scanner.nextLine();
                    try {
                        computer.saveToFile(saveFileName);
                    } catch (IOException e) {
                        System.out.println("Ошибка при сохранении в файл: " + e.getMessage());
                    }
                    System.out.println();
                    break;

                case 11:
                    System.out.println("Введите имя файла для загрузки:");
                    String loadFileName = scanner.nextLine();
                    try {
                        computer = Computer.loadFromFile(loadFileName);
                    } catch (IOException | ClassNotFoundException e) {
                        System.out.println("Ошибка при загрузке из файла: " + e.getMessage());
                    }
                    System.out.println();
                    break;

                case 12:
                    System.out.println("Выход из программы.");
                    return;

                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
                    System.out.println();
            }
        }
    }
}