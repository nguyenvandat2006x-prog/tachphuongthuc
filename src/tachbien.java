public class tachbien {
    public static String fizzBuzz(int number){
        boolean isFizz = number % 3 == 0;
        boolean inBuzz = number % 5 == 0;
        if(isFizz && inBuzz)
            return "FizzBuzz";
        if (isFizz)
            return "Fizz";
        if(inBuzz)
            return "Buzz";
        return number+"";
    }
}
