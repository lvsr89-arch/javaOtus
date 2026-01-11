package otus.task.data;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum Command {
    ADD, LIST, EDIT, EXIT;

    public static final List<String> NAMES = collectNames();

    private static List<String> collectNames() {
        List<String> result = new ArrayList<>();
        for (Command command : Command.values()) {
            result.add(command.toString());
        }
        return result;
    }

    public static boolean doesNotContain(String value) {
        if (value == null) return true;
        String upperValue = value.toUpperCase();
        return Arrays.stream(values())
                .noneMatch(cmd -> cmd.name().equals(upperValue));
    }

    public static Command fromString(String value) {
        return Command.valueOf(value.toUpperCase());
    }
}