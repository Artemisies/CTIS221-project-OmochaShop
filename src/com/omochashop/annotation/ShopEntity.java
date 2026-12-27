package com.omochashop.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom runtime annotation used to document domain model entities
 * in the OmochaShop application (CTIS 221 Custom Annotation requirement).
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface ShopEntity {
    String name();
    String version() default "1.0";
    String description() default "";
}
