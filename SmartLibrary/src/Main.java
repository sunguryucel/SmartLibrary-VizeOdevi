import db.Database;
import model.*;
import repository.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database.createTables();

        Scanner sc = new Scanner(System.in);
        BookRepository bookRepo = new BookRepository();
        StudentRepository studentRepo = new StudentRepository();
        LoanRepository loanRepo = new LoanRepository();

        while (true) {
            System.out.println("""
            1- Kitap Ekle
            2- Kitapları Listele
            3- Öğrenci Ekle
            4- Öğrencileri Listele
            5- Kitap Ödünç Ver
            6- Ödünçleri Listele
            7- Kitap Geri Al
            0- Çıkış
            """);

            int secim = sc.nextInt();
            sc.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("Başlık: ");
                    String t = sc.nextLine();
                    System.out.print("Yazar: ");
                    String a = sc.nextLine();
                    System.out.print("Yıl: ");
                    int y = sc.nextInt();
                    bookRepo.add(new Book(t, a, y));
                }
                case 2 -> bookRepo.getAll().forEach(System.out::println);
                case 3 -> {
                    System.out.print("Ad: ");
                    String n = sc.nextLine();
                    System.out.print("Bölüm: ");
                    String d = sc.nextLine();
                    studentRepo.add(new Student(n, d));
                }
                case 4 -> studentRepo.getAll().forEach(System.out::println);
                case 5 -> {
                    System.out.print("Kitap ID: ");
                    int b = sc.nextInt();
                    System.out.print("Öğrenci ID: ");
                    int s = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tarih: ");
                    String date = sc.nextLine();

                    if (!loanRepo.isBookBorrowed(b)) {
                        loanRepo.borrow(new Loan(b, s, date));
                    } else {
                        System.out.println("Kitap zaten ödünçte!");
                    }
                }
                case 6 -> loanRepo.getAll().forEach(System.out::println);
                case 7 -> {
                    System.out.print("Kitap ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Teslim Tarihi: ");
                    String date = sc.nextLine();
                    loanRepo.returnBook(id, date);
                }
                case 0 -> System.exit(0);
            }
        }
    }
}