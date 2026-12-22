package com.allan.moodtracker;

import com.allan.moodtracker.model.Mood;
import java.util.Scanner;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class MoodTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Mood> moodList = new ArrayList<>();

        while (true) {
            exibirMenu();
            String entrada = scanner.nextLine().toLowerCase(); // Pede ao para ser digitado no teclado
            if (entrada.equalsIgnoreCase("Exit")) {
                break;
            }
            switch (entrada) {
                case "a":
                    try {
                        adicionarHumor(scanner, moodList);
                    } catch (IllegalStateException e) {
                        System.err.println("Por favor quando for adicionar o humor use datas e horas diferentes!");
                    }
                    break;
                case "d":
                    System.out.println("Excluir um humor");
                    break;
                case "e":
                    editarNotas(scanner, moodList);
                    break;
                case "s":
                    System.out.println("Pesquisar por humor");
                    break;
                case "w":
                    System.out.println("Para escrever notas de humor");
                    break;
                default:
                    System.out.println("Essa opção não existe, tente novamente!");
                    break;
            }
        }
        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("a - Adicionar humor");
        System.out.println("d - Excluir humor");
        System.out.println("e - Editar notas de humor");
        System.out.println("s - Pesquisar por humor");
        System.out.println("w - para escrever em um arquivo");
        System.out.println("Exit - Para sair do menu");
    }

    public static void adicionarHumor(Scanner scanner, ArrayList<Mood> moodList) {
        System.out.println("Poderia me informar o seu humor? ");
        String nomeDoHumor = scanner.nextLine();
        System.out.println("Poderia me informar uma anotacao do humor? ");
        String anotacaoHumor = scanner.nextLine();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate date = null;

        while (date == null) {
            System.out.println("Poderia me informar a data do registro? (dd/MM/yyyy)");
            String dataRegistro = scanner.nextLine();
            try {
                date = LocalDate.parse(dataRegistro, formatador);

            } catch (DateTimeParseException e) {
                System.err.println("Entrada invalida! Tente novamente.");
            }
        }
        System.out.println("Sucesso! Data registrada: " + date.format(formatador));

        DateTimeFormatter formatadorDeHoras = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime hora = null;

        while (hora == null) {
            System.out.println("Poderia me informar a hora do registro?  (HH:mm)");
            String horaRegistro = scanner.nextLine();
            try {
                hora = LocalTime.parse(horaRegistro, formatadorDeHoras);
            } catch (DateTimeParseException e) {
                System.err.println("Horario invalido! Tente novamente (ex: 09:30 ou 14:30).");
            }
        }

        System.out.println("Sucesso! Horario registrado " + hora);

        for (Mood m : moodList) {
            if (m.getDate().equals(date) && m.getTime().equals(hora)) {
                throw new IllegalStateException(
                        "Nao e possivel adicionar dois humores com datas e horarios iguais. Tente novamente!");
            }
        }
        Mood mood = new Mood(nomeDoHumor, anotacaoHumor, date, hora);

        moodList.add(mood);
        System.out.println("Humor adicionado com sucesso");
    }

    public static void editarNotas(Scanner scanner, ArrayList<Mood> moodList) {
        System.out.println("Poderia me informar o humor que foi registrado?  ");
        String nomeDoHumor = scanner.nextLine();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate date = null;

        while (date == null) {
            System.out.println("Poderia me informar a data do registro? (dd/MM/yyyy)");
            String dataRegistro = scanner.nextLine();
            try {
                date = LocalDate.parse(dataRegistro, formatador);

            } catch (DateTimeParseException e) {
                System.err.println("Entrada invalida! Tente novamente.");
            }
        }
        System.out.println("Data de registro encontrada : " + date.format(formatador));

        DateTimeFormatter formatadorDeHoras = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime hora = null;

        while (hora == null) {
            System.out.println("Poderia me informar a hora do registro?  (HH:mm)");
            String horaRegistro = scanner.nextLine();
            try {
                hora = LocalTime.parse(horaRegistro, formatadorDeHoras);
            } catch (DateTimeParseException e) {
                System.err.println("Horario invalido! Tente novamente (ex: 09:30 ou 14:30).");
            }
        }
        boolean humorEncontrado = false;
        String anotacaoHumor;
        for (Mood m : moodList) {
            if (m.getName().equalsIgnoreCase(nomeDoHumor) && m.getDate().equals(date) && m.getTime().equals(hora)) {
                humorEncontrado = true;
                System.out.println("Achei");
                System.out.println("Qual é a nova anotacao do humor? ");
                anotacaoHumor = scanner.nextLine();
                m.setNotes(anotacaoHumor);
                System.out.println(m);
                break;
            }
        }

        if (!humorEncontrado) {
            System.out.println("Não achei");
        }
        
    }
}