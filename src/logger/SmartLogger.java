package logger;

import static java.time.LocalTime.now;

public class SmartLogger implements Logger {
    private int count = 1;

    @Override
    public void log(String msg) {
        String msgType = (
                msg.toLowerCase().contains("error")
             || msg.toLowerCase().contains("ошибка"))?
                "ERROR" : "INFO";

        System.out.println(
                msgType + "#" + (this.count++) +
                " [" + now() + "] <" + msg + ">"
        );
    }
}
