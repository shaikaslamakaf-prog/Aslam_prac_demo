package Advanced;
import java.text.SimpleDateFormat;
import java.util.Date;

public class datedemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date d = new Date();
		System.out.println(d.toString()); //here the data is in Object and we need to change into text format by using toString()
		
		// to print format in our req format, we have one more class- simple
		SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy hh:mm:ss ");
		
		//but date is in 'd' object to combine both, we have method called "format"
		System.out.println(sdf.format(d));

	}

}
