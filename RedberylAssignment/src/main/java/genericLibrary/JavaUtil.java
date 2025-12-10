package genericLibrary;

import java.time.LocalDateTime;
import java.util.Random;


public class JavaUtil {
	
	/**
	 * This method is used to generate a random number and return that number
	 * Which is an given boundary
	 * @param boundary [int]
	 * @return randomNumber[int]
	 */
	public static int getRandomNumber(int boundary)
	{
		Random random=new Random();
		return random.nextInt(boundary);
	}
	/**
	 * This method is used to get the timeStamp [Date+time(including mills)]
	 * @return timeStamp[String]
	 */
	
	public static String timeStamp() {
		LocalDateTime ldt=LocalDateTime.now();
		return ldt.toString().replace(":", "-");
	}

}
