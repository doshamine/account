package logger;

import static java.time.LocalTime.now;

public class SimpleLogger implements Logger {
    @Override
    public void log(String msg) {
        System.out.println(
            "[" + now() + "] <" + msg + ">"
        );
    }
}
