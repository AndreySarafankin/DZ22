public class Main {
    public static void main(String[] args) {
        //Задание1
        int a = 200000;
        System.out.println("Значение переменной 'a' с типом 'int' равно " + a);
        byte b = 100;
        System.out.println("Значение переменной 'b' с типом 'byte' равно " + b);
        short c = 300;
        System.out.println("Значение переменной 'c' с типом 'short' равно " + c);
        long d = 666666L;
        System.out.println("Значение переменной 'd' с типом 'long' равно " + d);
        float f = 4.75f;
        System.out.println("Значение переменной 'f' с типом 'float' равно " + f);
        double g = 6.894859;
        System.out.println("Значение переменной 'g' с типом 'double' равно " + g);
        //Задание2
        float bar = 27.12f;
        long rar = 987678965549L;
        float vag = 2.786f;
        short bir = 569;
        short yo = -159;
        short ie = 27897;
        byte up = 67;
        //Задание3
        byte children1 = 23;
        byte children2 = 27;
        byte children3 = 30;
        short sheets = 480;
        int fullChildren = children1 + children2 + children3;
        int sheetsChildren = sheets/fullChildren;
        System.out.println("На каждого ученика рассчитано " + sheetsChildren + " листов бумаги");
        //Задание4
        byte bottlesPerMinute = 8;
        int minute20 = bottlesPerMinute * 20;
        System.out.println("За 20 минут машина произвела " + minute20 +" штук бутылок");
        int day = bottlesPerMinute * 1440;
        System.out.println("За сутки машина произвела " + day +" штук бутылок");
        int day3 = day * 3;
        System.out.println("За 3 дня машина произвела " + day3 +" штук бутылок");
        int month = day * 31;
        System.out.println("За месяц машина произвела " + month +" штук бутылок");
        //Задание5
        byte cans = 120;
        byte cansClass = 6;
        int totalClasses = cans/cansClass;
        int white = totalClasses * 2;
        int brown = totalClasses * 4;
        System.out.println("В школе, где "+ totalClasses + " классов, нужно " + white + " банок белой краски и " + brown + " банок коричневой краски");
        //Задание6
        int weightBananas = 5 * 80;
        int weightMilk = 2 * 105;
        int weightIceCream = 2 * 100;
        int weightEgg = 4 * 70;
        int totalWeight = weightBananas+weightMilk+weightIceCream+weightEgg;
        System.out.println(totalWeight + " грамм");
        float totalWeightKG = totalWeight / 1000f;
        System.out.println(totalWeightKG + " килограмм");
        //Задание7
        int weightOut = 7 * 1000;
        int day1 = weightOut/250;
        System.out.println(day1 + " дней, если терять по 250 грамм в день");
        int day2 = weightOut/500;
        System.out.println(day2 + " дней, если терять по 500 грамм в день");
        int dayMid = (day1 + day2) / 2;
        System.out.println(dayMid + " день в среднем");
        //Задание8
        int newZpMasha = (67760 * 110)/100;
        int zpMashaUp = newZpMasha - 67760;
        System.out.println("Маша теперь получает " + newZpMasha + " рублей. Годовой доход вырос на " + zpMashaUp + " рублей");
        int newDenisZp = (83690 * 110)/100;
        int zpDenisUp = newDenisZp - 83690;
        System.out.println("Денис теперь получает " + newDenisZp + " рублей. Годовой доход вырос на " + zpDenisUp + " рублей");
        int newZpKristi = (76230 * 110)/100;
        int zpKristiUp = newZpKristi - 76230;
        System.out.println("Кристина теперь получает " + newZpKristi + " рублей. Годовой доход вырос на " + zpKristiUp + " рублей");
    }
}