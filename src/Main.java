import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Main {
    static Main mainClass;
    //private Main() {    }
    static Main getInstance(){
        if (mainClass == null) {
            mainClass = new Main();
        }
        return  mainClass;
    }
    //Ex1 variables
    int getSomeInt(){ return new Random().nextInt(); }
    byte getSomeByte(){ return (byte)(new Random().nextInt(Byte.MIN_VALUE, Byte.MAX_VALUE)); }
    short getSomeShort(){ return (short)(new Random().nextInt(Short.MIN_VALUE, Short.MAX_VALUE)); }
    long getSomeLong(){ return new Random().nextLong(); }
    float getSomeFloat(){ return new Random().nextFloat(); }
    double getSomeDouble(){return new Random().nextDouble(); }
    //Ex2 variables
    float someFloat = 27.12f;
    long someLong = 987678965549L;
    float someNewFloat = 2.786f;
    short someShort = 569;
    short someNegativeShort = -159;
    int someInt = 27897;
    byte someByte = 67;
    //Ex3 variables
    short getPaperCount(){ return 480; }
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
        classes.add(new ScoolClass("Людмила Павловна", (byte)23));
        classes.add(new ScoolClass("Анна Сергеевна", (byte)27));
        classes.add(new ScoolClass("Екатерина Андреевна", (byte)30));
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
        byte classesCount = 20;
        byte whiteCanTotal = 40;
        byte brownCanTotal = 80;
        System.out.println(String.format("В школе, где %d классов, нужно %d банок белой краски и %d банок коричневой краски", classesCount, whiteCanTotal, brownCanTotal));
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
        System.out.println(String.format("Спортсмену понадобится %.2f дней для похудения на 7кг при похудении на 250г в день, %.2f дней при похудении по 500г в день и %.2f дней в среднем", (7*1000)/250f, (7*1000f)/500, ((((7*1000)/250f))+(((7*1000)/500)))/2));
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