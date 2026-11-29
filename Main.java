import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calisan c1 = new Yazilimci("Esra", "Özekin", "Python");
        Calisan c2 = new Tasarimci("Eda", "Çelik", "Canva");
        Calisan c3 = new ProjeYöneticisi("Ece", "Özer", 10);

        System.out.println("-----------ÇALIŞAN YÖNETİM SİSTEMİ---------------");

        int secim = -1;

        while (secim != 0) {
            System.out.println("1. Tum calisanlari listele");
            System.out.println("2. Maas bilgilerini goster");
            System.out.println("3. Bonus bilgilerini goster");
            System.out.println("4. Calisan turunu kontrol et");
            System.out.println("0. Cikis");
            System.out.print("Seciminiz: ");
            secim = scanner.nextInt();
            switch (secim) {
                case 1:
                    c1.bilgileriGöster();
                    c2.bilgileriGöster();
                    c3.bilgileriGöster();
                    break;

                case 2:
                    System.out.println(c1.maasHesapla());
                    System.out.println(c2.maasHesapla());
                    System.out.println(c3.maasHesapla());
                    break;

                case 3:
                    if (c1 instanceof Yazilimci) {
                        Yazilimci y = (Yazilimci) c1;
                        System.out.println("Yazilimci bonusu: " + y.kodlamabonusu());
                    }

                    if (c2 instanceof Tasarimci) {
                        Tasarimci t = (Tasarimci) c2;
                        System.out.println("Tasarimci bonusu: " + t.ProjeBonusu());
                    }

                    if (c3 instanceof ProjeYöneticisi) {
                        ProjeYöneticisi p = (ProjeYöneticisi) c3;
                        System.out.println("Proje yoneticisi bonusu: " + p.ekipbonusu());
                    }
                    break;
                case 4:
                    if (c1 instanceof Yazilimci){
                        System.out.println("Esra yazılımcıdır");
                    }if (c2 instanceof Tasarimci){
                    System.out.println("Eda Tasarımcıdır");
                }if (c3 instanceof ProjeYöneticisi){
                    System.out.println("Ece proje yöneticisidir");
                }
                    break;

                case 0:
                    System.out.println("Programdan cikiliyor...");
                    break;

                default:
                    System.out.println("Gecersiz secim!");
            }
        }


        }
    }
