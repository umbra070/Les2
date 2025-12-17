/*
Как и обещал, перешел на Java17

Задача 1
Объявите переменные типа int, byte, short, long, float, double.

Название переменных может быть любым, но если состоит из двух слов и более, должно соответствовать правилу camelCase.

Выведите в консоль значение каждой переменной в формате «Значение переменной … с типом … равно …».



Подсказка
Задача 2
Ниже дан список различных значений. Инициализируйте переменные, используйте изученные ранее типы переменных.

Значения:

27.12
987 678 965 549
2,786
569
-159
27897
67
Задача 3
Три школьных учителя, Людмила Павловна, Анна Сергеевна и Екатерина Андреевна, ведут три класса.

У Людмилы Павловны — 23 ученика , у Анны Сергеевны — 27 учеников, у Екатерины Андреевны — 30 учеников.

Три учительницы закупили все вместе 480 листов бумаги на все три класса. Посчитайте, сколько достанется листов каждому ученику.

Результат задачи выведите в консоль в формате: «На каждого ученика рассчитано … листов бумаги».

Для объявления переменных не используйте тип var.

Задача 4
Производительность машины для изготовления бутылок — 16 бутылок за 2 минуты. Какая производительность машины будет:

за 20 минут,
в сутки,
за 3 дня,
за 1 месяц?
Рассчитывайте производительность работы машины в том случае, если она работает без перерыва заданный промежуток времени.

Результаты подсчетов выведите в консоль в формате: «За … машина произвела … штук бутылок».

Для объявления переменных не используйте тип var.

Задача 5
На ремонт школы нужно 120 банок краски двух цветов: белой и коричневой. На один класс уходит 2 банки белой и 4 банки коричневой краски. Сколько банок каждой краски было куплено?

Выведите результат задачи в консоль в формате: «В школе, где … классов, нужно … банок белой краски и … банок коричневой краски».

Для объявления переменных не используйте тип var.

Задача 6
Спортсмены следят за своим весом и тщательно относятся к тому, что и сколько они съедают.

Вот один из рецептов, по которому спортсмен готовит себе завтрак:

 Бананы — 5 штук (1 банан — 80 грамм).
 Молоко — 200 мл (100 мл = 105 грамм).
 Мороженое-пломбир — 2 брикета по 100 грамм.
 Яйца сырые – 4 яйца (1 яйцо — 70 грамм).
Смешать всё в блендере — и готово.

Подсчитайте вес (количество граммов) такого спортзавтрака, а затем переведите его в килограммы.

Результат в граммах и килограммах напечатайте в консоль.

Важное условие: если в рецепт нужно добавить несколько единиц какого-то продукта (с определенным весом), то нужно умножать количество единиц на вес в граммах. Например, если в рецепте указано, что нужно добавить 5 бананов по 80 грамм, то нужно количество бананов (5) умножить на вес одного (80 грамм), а не считать самим общую сумму граммов.

Задача 7
Правила соревнований обновились, и спортсмену, чтобы оставаться в своей весовой категории, нужно сбросить 7 кг. Тренер скорректировал рацион так, чтобы спортсмен мог терять в весе от 250 до 500 грамм в день.

Посчитайте, сколько дней уйдет на похудение, если спортсмен будет терять каждый день по 250 грамм, а сколько — если каждый день будет худеть на 500 грамм.

Посчитайте, сколько может потребоваться дней в среднем, чтобы добиться результата похудения.

Результаты всех подсчетов выведите в консоль.

Задача 8
Представим, что мы работаем в большой компании, штат которой состоит из нескольких сотен сотрудников. В компании есть правило: чем дольше сотрудник работает в компании, тем ценнее он для бизнеса. Поэтому сотрудники, которые работают в компании дольше 3 лет, получают повышение зарплаты раз в год. Каждый год повышение составляет 10% от текущей зарплаты.

К вам пришел руководитель с задачей автоматизировать повышение зарплаты, а также провести расчет для следующих сотрудников:

Маша получает 67 760 рублей в месяц.
Денис получает 83 690 рублей в месяц.
Кристина получает 76 230 рублей в месяц.
Каждому нужно увеличить зарплату на 10% от текущей месячной. Дополнительно руководитель попросил посчитать разницу между годовым доходом с нынешней зарплатой и после повышения.

Посчитайте, сколько будет получать каждый из сотрудников, а также разницу между годовым доходом до и после повышения.

Выведите в консоль информацию по каждому сотруднику. Например: «Маша теперь получает ... рублей. Годовой доход вырос на ... рублей».
 */


import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Main {
    static Main mainClass;
    static Main getInstance(){
        if (mainClass == null) {
            mainClass = new Main();
        }
        return  mainClass;
    }
    //Ex1 variables
    int someInt = new Random().nextInt();
    byte someByte = (byte)(new Random().nextInt(Byte.MIN_VALUE, Byte.MAX_VALUE));
    short someShort = (short)(new Random().nextInt(Short.MIN_VALUE, Short.MAX_VALUE));
    long someLong = new Random().nextLong();
    float someFloat = new Random().nextFloat();
    double someDouble = new Random().nextDouble();
    int getSomeInt(){ return someInt; }
    byte getSomeByte(){ return someByte; }
    short getSomeShort(){ return someShort; }
    long getSomeLong(){ return someLong; }
    float getSomeFloat(){ return someFloat; }
    double getSomeDouble(){return someDouble; }
    //Ex2 variables
    float someNewFloat = 27.12f;
    long someNewLong = 987678965549L;
    float someNewNewFloat = 2.786f;
    short someNewShort = 569;
    short someNegativeShort = -159;
    int someNewInt = 27897;
    byte someNewByte = 67;
    //Ex3 variables
    short paperCount = 480;
    String lyudmila = "Людмила Павловна";
    String anna = "Анна Сергеевна";
    String ekaterina = "Екатерина Андреевна";
    byte lyudmilaChilds = 23;
    byte annaChilds = 27;
    byte ekaterinaChilds = 30;
    short getPaperCount(){ return paperCount; }
    //Ex5 variables
    byte totalCan = 120;
    byte whiteCanPerClass = 2;
    byte brownCanPerClass = 4;
    byte classesCount = (byte)(totalCan/(whiteCanPerClass + brownCanPerClass));
    byte whiteCanTotal = (byte)(classesCount * whiteCanPerClass);
    byte brownCanTotal = (byte)(classesCount * brownCanPerClass);
    //Ex7 variable
    short liteWeightLoss = 250;
    short hardWeightLoss = 500;
    short gramInKilogram = 1000;
    byte weightLossTarget = 7;
    byte daysForWeightLossHard = (byte)((weightLossTarget * gramInKilogram)/hardWeightLoss);
    byte daysForWeightLossLite = (byte)((weightLossTarget * gramInKilogram)/liteWeightLoss);
    byte middleDaysForWeightLoss = (byte)((daysForWeightLossLite + daysForWeightLossHard) / 2);
    public static void main(String[] args) {
        //Ex1
        System.out.println("\n\rEx1\n\r");
        Method[] thisMethods = getInstance().getClass().getDeclaredMethods();
        for(Method m:thisMethods){
            if(m.getName().contains("getSome")){
                try {
                    System.out.println(String.format("Зачение переменной %s c типом %s равно %s", m.getName(), m.getGenericReturnType().toString(), (m.invoke(getInstance())).toString()));
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        //Ex3
        System.out.println("\n\rEx3\n\r");
        List<ScoolClass> classes = new ArrayList<ScoolClass>();
        classes.add(new ScoolClass(getInstance().lyudmila, getInstance().lyudmilaChilds));
        classes.add(new ScoolClass(getInstance().anna, getInstance().annaChilds));
        classes.add(new ScoolClass(getInstance().ekaterina, getInstance().ekaterinaChilds));
        short summeryChilds = 0;
        for(ScoolClass s:classes){
            summeryChilds = (short) (summeryChilds + s.getChildrenPerClass());
        }
        System.out.println(String.format("На каждого ученика расчитано %d листов\n\r", getInstance().getPaperCount()/summeryChilds));
        //Ex4
        System.out.println("\n\rEx4\n\r");
        getInstance().calculateMachinePerformanceByTime((byte)20, TimeFormat.min);
        getInstance().calculateMachinePerformanceByTime((byte)1, TimeFormat.day);
        getInstance().calculateMachinePerformanceByTime((byte)3, TimeFormat.day);
        getInstance().calculateMachinePerformanceByTime((byte)1, TimeFormat.mon);
        //Ex5
        System.out.println("\n\rEx5\n\r");
        System.out.println(String.format("В школе, где %d классов, нужно %d банок белой краски и %d банок коричневой краски", getInstance().classesCount, getInstance().whiteCanTotal, getInstance().brownCanTotal));
        //Ex6
        System.out.println("\n\rEx6\n\r");
        List<Recipe> recipe = new ArrayList<Recipe>();
        float totalMass = 0f;
        recipe.add(new Recipe(80f, 5f, "Бананы"));
        recipe.add(new Recipe(1.05f, 200f, "Молоко"));
        recipe.add(new Recipe(100f, 2f, "Мороженое-пломбир"));
        recipe.add(new Recipe(70f, 4f, "Яйца сырые"));
        for(Recipe r:recipe){
            totalMass = totalMass + r.getTotalMass();
        }
        System.out.println(String.format("Общая масса порции по указанному рецепту составляет %.2f грамма(%.2f киллограмма)", totalMass, totalMass/1000));
        //Ex7
        System.out.println("\n\rEx7\n\r");
        System.out.println(String.format("Спортсмену понадобится %d дней для похудения на %dкг при похудении на %dг в день, %d дней при похудении по %dг в день и %d дней в среднем", getInstance().daysForWeightLossLite, getInstance().weightLossTarget, getInstance().liteWeightLoss,getInstance().hardWeightLoss, getInstance().daysForWeightLossHard, getInstance().middleDaysForWeightLoss));
        //Ex8
        System.out.println("\n\rEx8\n\r");
        List<Employe> employes = new ArrayList<Employe>();
        employes.add(new Employe("Маша", (byte)3, (byte)10, 67760));
        employes.add(new Employe("Денис", (byte)3, (byte)10, 83690));
        employes.add(new Employe("Денис", (byte)3, (byte)10, 76230));
        for(Employe e:employes){
            System.out.println(String.format("%s теперь получает %d рублей. Годовой доход вырос на %d рублей", e.name, e.getNewWage(), ((e.getNewWage()*12) - (e.getOldWage()*12))));
        }
    }
    public void calculateMachinePerformanceByTime(byte time, TimeFormat arg){
        final float power = 16f;
        final float powerPerTime = 120f;
        switch (arg){
            case sec:
                System.out.println(String.format("За %d секунд будет произведено %.2f бутылок", time, power*time/powerPerTime));
                break;
            case min:
                System.out.println(String.format("За %d минут будет произведено %.2f бутылок", time, power*time/(powerPerTime/60)));
                break;
            case hour:
                System.out.println(String.format("За %d часов будет произведено %.2f бутылок", time, power*time/(powerPerTime/(60*60))));
                break;
            case day:
                System.out.println(String.format("За %d дней будет произведено %.2f бутылок", time, power*time/(powerPerTime/(60*60*24))));
                break;
            case mon:
                System.out.println(String.format("За %d месяцев будет произведено %.2f бутылок", time, power*time/(powerPerTime/(60*60*24*30))));
                break;
            case year:
                System.out.println(String.format("За %d лет будет произведено %.2f бутылок", time, power*time/(powerPerTime/(60*60*24*30*12))));
                break;
            default:
                System.out.println("Не верный формат введенной единицы времени");
        }
    }

}

enum TimeFormat{
    sec(0),
    min(1),
    hour(2),
    day(3),
    mon(4),
    year(5);
    public final  int val;
    private TimeFormat(int val){
        this.val = val;
    }
}

class ScoolClass{
    private String classTeacher = "";
    private byte childrenPerClass = 0;
    public ScoolClass(String teacherName, byte childrenCount){
        classTeacher = teacherName;
        childrenPerClass = childrenCount;
    }
    public String getClassTeacher(){
        return classTeacher;
    }
    public byte getChildrenPerClass(){
        return childrenPerClass;
    }
}


class Recipe{
    private float mass = 0;
    private float count = 0;
    private String name = "";
    public float getTotalMass() { return (mass * count); }
    public float getCount() { return count; }
    public String getName() { return name; }
    public Recipe(float mass, float count, String name){
        this.mass = mass;
        this.count = count;
        this.name = name;
    }
}

class Employe{
    String name = "";
    byte workRecord = 0;
    byte wageIndexation = 0;
    int wage = 0;
    static byte indexationWagePeriod = 3;
    public Employe(String name, byte workRecord, byte wageIndexation, int wage){
        this.name = name;
        this.workRecord = workRecord;
        this.wageIndexation = wageIndexation;
        this.wage = wage;
    }
    public String getName(){ return name; }
    public byte getWorkRecord(){ return workRecord; }
    public byte getWageIndexation() {
        return wageIndexation;
    }
    public int getOldWage(){ return wage; }
    public int getNewWage(){
        int newWage;
        if(this.workRecord < indexationWagePeriod){
            newWage = wage;
        }else{
            newWage = wage + (wage/(wageIndexation * (workRecord/indexationWagePeriod)));
        }
        return newWage;
    }
}