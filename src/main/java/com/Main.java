package com;

import com.server.enums.Operation;
import com.server.network.Request;
import com.server.network.Response;
import com.server.network.ServerClient;
import com.server.exceptions.NoConnectionException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ServerClient client;

        try {
            client = ServerClient.getInstance();
        } catch (NoConnectionException e) {
            System.out.println("Ошибка подключения: " + e.getMessage());
            return;
        }

        boolean running = true;

        while (running) {

            System.out.println("\n=== Клиент: Склад продукции ===");
            System.out.println("1. Войти");
            System.out.println("2. Получить все товары");
            System.out.println("3. Получить всех сотрудников");
            System.out.println("4. Получить всех поставщиков");
            System.out.println("5. Получить все отделы");
            System.out.println("6. Добавить товар");
            System.out.println("7. Удалить товар");
            System.out.println("8. Обновить товар");
            System.out.println("9. Найти товар");
            System.out.println("10. Отключиться");
            System.out.print("Выбор: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1" -> {
                    System.out.print("Логин: ");
                    String login = scanner.nextLine();
                    System.out.print("Пароль: ");
                    String pass = scanner.nextLine();

                    Request req = new Request(Operation.LOGIN, login + ";" + pass);
                    printResponse(client.sendRequest(req));
                }

                case "2" -> {
                    printResponse(client.sendRequest(new Request(Operation.GET_ALL_PRODUCTS, null)));
                }

                case "3" -> {
                    printResponse(client.sendRequest(new Request(Operation.GET_ALL_EMPLOYEES, null)));
                }

                case "4" -> {
                    printResponse(client.sendRequest(new Request(Operation.GET_ALL_SUPPLIERS, null)));
                }

                case "5" -> {
                    printResponse(client.sendRequest(new Request(Operation.GET_ALL_DEPARTMENTS, null)));
                }

                case "6" -> {
                    System.out.print("Название товара: ");
                    String name = scanner.nextLine();
                    System.out.print("Количество: ");
                    String amount = scanner.nextLine();

                    Request req = new Request(Operation.CREATE_PRODUCT, name + ";" + amount);
                    printResponse(client.sendRequest(req));
                }

                case "7" -> {
                    System.out.print("Название товара: ");
                    String name = scanner.nextLine();

                    Request req = new Request(Operation.DELETE_PRODUCT, name);
                    printResponse(client.sendRequest(req));
                }

                case "8" -> {
                    System.out.print("Название товара: ");
                    String name = scanner.nextLine();
                    System.out.print("Новое количество: ");
                    String amount = scanner.nextLine();

                    Request req = new Request(Operation.UPDATE_PRODUCT, name + ";" + amount);
                    printResponse(client.sendRequest(req));
                }

                case "9" -> {
                    System.out.print("Название товара: ");
                    String name = scanner.nextLine();

                    Request req = new Request(Operation.READ_PRODUCT, name);
                    printResponse(client.sendRequest(req));
                }

                case "10" -> {
                    client.sendRequest(new Request(Operation.DISCONNECT, null));
                    client.disconnect();
                    running = false;
                }

                default -> System.out.println("Неверный пункт.");
            }
        }
    }

    private static void printResponse(Response response) {
        if (response == null) {
            System.out.println("Ответ от сервера не получен.");
            return;
        }

        System.out.println("\n=== Ответ сервера ===");
        System.out.println("Успех: " + response.isSuccess());
        System.out.println("Сообщение: " + response.getMessage());
        System.out.println("Данные: " + response.getData());
    }
}
