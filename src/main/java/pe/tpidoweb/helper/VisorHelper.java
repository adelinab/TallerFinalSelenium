package pe.tpidoweb.helper;

public class VisorHelper {

	public static void pausar() {
		try {
			Thread.sleep(2000);
		} catch(InterruptedException exception) {
			throw new RuntimeException(exception);
		}
	}
}
