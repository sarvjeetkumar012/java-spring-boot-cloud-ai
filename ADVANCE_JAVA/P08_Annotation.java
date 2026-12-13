package ADVANCE_JAVA;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

/**
 * 8. ANNOTATIONS IN JAVA (5 Examples: Easy to Hard)
 */

// Ex3 (Medium): Custom Marker Annotation
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ImportantClass {
}

// Ex4 (Medium): Custom Multi-Value Annotation with defaults
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface ApiRoute {
    String path();
    String method() default "GET";
}

// Ex5 (Hard): Custom Annotation for automated method runner
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface AutoRun {
    int times() default 1;
}

// Ex1 (Easy): @Override
class BasePrinter {
    void printMsg() {
        System.out.println("BasePrinter");
    }
}

@ImportantClass
class ModernPrinter extends BasePrinter {
    @Override
    void printMsg() {
        System.out.println("Ex1 (@Override): ModernPrinter active");
    }

    // Ex2 (Easy): @Deprecated
    @Deprecated(since = "2.0")
    void oldPrint() {
        System.out.println("Ex2 (@Deprecated): Legacy print method");
    }

    @ApiRoute(path = "/api/print", method = "POST")
    public void handlePrintApi() {
        System.out.println("Handling print API...");
    }

    @AutoRun(times = 2)
    public void warmUp() {
        System.out.println("Ex5 (@AutoRun): Warming up printer...");
    }
}

public class P08_Annotation {

    // Ex2: @SuppressWarnings
    @SuppressWarnings("deprecation")
    public static void main(String[] args) throws Exception {
        ModernPrinter printer = new ModernPrinter();

        // Ex1: @Override
        printer.printMsg();

        // Ex2: @Deprecated + @SuppressWarnings
        printer.oldPrint();

        // Ex3: Inspecting @ImportantClass at runtime via Reflection
        boolean isImportant = printer.getClass().isAnnotationPresent(ImportantClass.class);
        System.out.println("Ex3 (@ImportantClass present?): " + isImportant);

        // Ex4: Reading @ApiRoute metadata via Reflection
        Method apiMethod = printer.getClass().getMethod("handlePrintApi");
        ApiRoute route = apiMethod.getAnnotation(ApiRoute.class);
        System.out.println("Ex4 (@ApiRoute): " + route.method() + " " + route.path());

        // Ex5: Mini Annotation Processor executing @AutoRun methods
        for (Method m : printer.getClass().getDeclaredMethods()) {
            if (m.isAnnotationPresent(AutoRun.class)) {
                AutoRun auto = m.getAnnotation(AutoRun.class);
                for (int i = 0; i < auto.times(); i++) {
                    m.invoke(printer);
                }
            }
        }
    }
}
