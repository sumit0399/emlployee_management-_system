public interface BonousCalculator {
    double calculateBonous(Employee e);

    default void printmessage()
    {
        System.out.println(" bonous calculated using deafualt method");
    }
    static void  compnyPolicy()
    {
        System.out.println( " bonous depend on salary slab");
    }
}
