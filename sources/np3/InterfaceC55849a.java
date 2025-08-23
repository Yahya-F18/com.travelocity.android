package np3;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: Expose.java */
@Target({ElementType.FIELD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: np3.a */
/* loaded from: classes10.dex */
public @interface InterfaceC55849a {
    boolean deserialize() default true;

    boolean serialize() default true;
}
