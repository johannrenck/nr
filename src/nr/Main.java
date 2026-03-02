package nr;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class Main {
	private static Properties p = new Properties();
	static {
		try {
			try (InputStream is = new FileInputStream("src/settings.properties")) {
				p.load(is);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) throws Exception {
		double initial = 100;
		calc(initial, "icap", "ia3c", "ever", "ever", "pau4", "pau4", "pau4", "dtcs", "taiap");
		calc(initial, "icap", "ia3c", "pau4", "pau4", "pau4", "dtcs", "taiap");
	}

	public static void calc(double initial, String... effects) {
		System.out.println("-------------------------------");
		double total = initial;
		for (String effect : effects) {
			double value = Double.parseDouble(p.getProperty(effect));
			System.out.println("-> " + p.get(effect + ".info"));
			total *= value;
		}
		System.out.println("Total:" + (int) total);
	}
}
