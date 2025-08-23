package np3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonAdapter.java */
@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: np3.b */
/* loaded from: classes10.dex */
public @interface InterfaceC55850b {
    boolean nullSafe() default true;

    Class<?> value();
}
