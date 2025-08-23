package aj3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonUnwrapped.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.g0 */
/* loaded from: classes3.dex */
public @interface InterfaceC1139g0 {
    boolean enabled() default true;

    String prefix() default "";

    String suffix() default "";
}
