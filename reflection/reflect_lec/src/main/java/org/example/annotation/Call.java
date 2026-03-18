package org.example.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME) // to make the annotation available at runtime for reflection
@Target(ElementType.METHOD)
public @interface Call {
    int order();
}
