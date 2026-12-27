package petshop.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import petshop.event.EventType;

// Custom annotation. It is written on the methods of PetShopSystem and shows
// which event the method sends to the listeners.
// It only gives information (it is also shown in the generated Javadoc pages).
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface FiresEvent {

    // The type of the event that the method fires.
    EventType value();
}
