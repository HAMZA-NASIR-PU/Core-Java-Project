import java.util.HashMap;
import java.util.Map;

class SharedLibrary {

    private final String libraryName;
    private final String version;
    private final String libraryCode;

    public SharedLibrary(
            String libraryName,
            String version,
            String libraryCode) {

        this.libraryName = libraryName;
        this.version = version;
        this.libraryCode = libraryCode;
    }

    public void executeFunction(String functionName) {

        System.out.println(
            "Executing " + functionName +
            " from " + libraryName +
            " v" + version
        );
    }
}

class SharedLibraryFactory {

    private static final Map<String, SharedLibrary> libraries =
            new HashMap<>();

    public static SharedLibrary getLibrary(
            String libraryName,
            String version) {

        String key = libraryName + "-" + version;

        if (!libraries.containsKey(key)) {

            System.out.println(
                "Loading shared library: " + key
            );

            libraries.put(
                key,
                new SharedLibrary(
                    libraryName,
                    version,
                    "Machine code of " + libraryName
                )
            );

        } else {

            System.out.println(
                "Reusing shared library: " + key
            );
        }

        return libraries.get(key);
    }
}

class Process {

    private final int pid;
    private final String processName;

    private final SharedLibrary library;

    public Process(
            int pid,
            String processName,
            SharedLibrary library) {

        this.pid = pid;
        this.processName = processName;
        this.library = library;
    }

    public void performOperation(String functionName) {

        System.out.println("\nPID: " + pid);
        System.out.println("Process: " + processName);

        library.executeFunction(functionName);
    }

    public SharedLibrary getLibrary() {
        return library;
    }
}

public class Main {

    public static void main(String[] args) {

        // OS loads the shared library
        SharedLibrary mathLibrary =
                SharedLibraryFactory.getLibrary(
                    "libmath.so", "1.0"
                );

        // Three processes share the same library
        Process firefox =
                new Process(101, "Firefox", mathLibrary);

        Process chrome =
                new Process(102, "Chrome", mathLibrary);

        Process vscode =
                new Process(103, "VS Code", mathLibrary);

        // Each process uses the shared library
        firefox.performOperation("sqrt()");
        chrome.performOperation("pow()");
        vscode.performOperation("abs()");

        // Verify object sharing
        System.out.println(
            "\nDo Firefox and Chrome share the same library? "
            + (firefox.getLibrary() == chrome.getLibrary())
        );

        System.out.println(
            "Do Chrome and VS Code share the same library? "
            + (chrome.getLibrary() == vscode.getLibrary())
        );
    }
}