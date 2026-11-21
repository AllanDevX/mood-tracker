package com.allan.moodtracker;

import com.allan.moodtracker.model.Mood;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class MoodTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Mood> moodList = new ArrayList<>();

        while (true) {
            exibirMenu();
            String entrada = scanner.nextLine().toLowerCase(); // Pede ao para ser digitado no teclado
            if(entrada.equalsIgnoreCase("Exit")){
                break;
            }
            switch (entrada) {
                case "a":
                    System.out.println("Adicionar um humor");
                    break;
                case "d":
                    System.out.println("Excluir um humor");
                    break;
                case "e":
                    System.out.println("Editar notas de humor");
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
}
