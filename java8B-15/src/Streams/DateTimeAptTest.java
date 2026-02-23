package Streams;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Set;

public class DateTimeAptTest {
	public static void main(String[] args) {
		
		
		Date date=new Date();
		System.out.println(date);
		System.out.println("========================");
		SimpleDateFormat sdf=new SimpleDateFormat("MM-dd-yyyy");
		System.out.println(sdf.format(date));
		
		System.out.println("========================");
		LocalDate ld=LocalDate.now();
		System.out.println(ld);
		
		System.out.println("========================");
		LocalTime lt=LocalTime.now();
		System.out.println(lt);
		System.out.println("========================");
		
		LocalDateTime ldt=LocalDateTime.now();
		System.out.println(ldt);
		System.out.println("========================");
		
		Set<String> zones=ZoneId.getAvailableZoneIds();
		//System.out.println(zones);
		zones.stream().forEach(System.out::println);
		
		
		System.out.println("========================");
		
		LocalTime zonetime=LocalTime.now(ZoneId.of("Japan"));
		System.out.println(zonetime);

		
	}

}
