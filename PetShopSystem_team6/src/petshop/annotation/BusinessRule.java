package petshop.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom annotation. It is written on a method to state the business rule that
 * the method applies. It only gives information and is also shown in the Javadoc.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface BusinessRule {

    /**
     * The business rule in one sentence.
     *
     * @return the rule
     */
    String value();
}
