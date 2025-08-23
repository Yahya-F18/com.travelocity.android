package aj3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonIdentityInfo.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.m */
/* loaded from: classes3.dex */
public @interface InterfaceC1150m {
    Class<? extends AbstractC1147k0<?>> generator();

    String property() default "@id";

    Class<? extends InterfaceC1155o0> resolver() default C1161r0.class;

    Class<?> scope() default Object.class;
}
