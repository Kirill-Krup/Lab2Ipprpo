public class Exercises {

  public static void helloWorld() {
    System.out.println("Hello World");
  }

  public static String checkTemperature(int temperature, int type) {
    int result = 0;
    String temp = "";
    if(type == 0) {
      result = (temperature * 9 / 5) + 32;
      temp = result + " °C";
    }else{
      result = (temperature -32) * 5 / 9;
      temp = result + " °F";
    }
    return temp;
  }
}
