package util;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

// Получаем данные с файла src/main/resources/config/.properties

public class ApplProps {
  private static final Map<String, String> props = new HashMap<>();

  public static synchronized String get(String key) {
    if (!props.containsKey(key)) {
      Verify.verify(false, "Не найдено property '" + key + "'");
      return "";
    }
    return props.get(key);
  }

  public static synchronized void printProps() {
    Verify.verify(true, "============ TestConfig =============");
    for (String k : props.keySet())
      Verify.verify(true,"   " + k + " = " + props.get(k));
    Verify.verify(true,"=====================================");
  }

  public static synchronized void getProps(String nameFile) {
    Properties prop = new Properties();

    try {
      InputStreamReader fileInput = new InputStreamReader(Files.newInputStream(Paths.get("src/main/resources/config/" + nameFile)), StandardCharsets.UTF_8);
      prop.load(fileInput);
    } catch (Exception e) {
      Verify.verify(false, "Не получилось загрузить файл 'src/main/resources/config/" + nameFile + "'");
      return;
    }

    Enumeration<Object> keyValues = prop.keys();
    while (keyValues.hasMoreElements()) {
      String key = (String) keyValues.nextElement();
      props.put(key.trim(), prop.getProperty(key).trim());
    }
  }
}
