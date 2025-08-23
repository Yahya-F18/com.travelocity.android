package jj3;

import aj3.InterfaceC1160r;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import wj3.AbstractC79591s;

/* compiled from: JsonAppend.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: jj3.b */
/* loaded from: classes10.dex */
public @interface InterfaceC37006b {

    /* compiled from: JsonAppend.java */
    /* renamed from: jj3.b$a */
    public @interface a {
        InterfaceC1160r.a include() default InterfaceC1160r.a.NON_NULL;

        String propName() default "";

        String propNamespace() default "";

        boolean required() default false;

        String value();
    }

    /* compiled from: JsonAppend.java */
    /* renamed from: jj3.b$b */
    public @interface b {
        InterfaceC1160r.a include() default InterfaceC1160r.a.NON_NULL;

        String name() default "";

        String namespace() default "";

        boolean required() default false;

        Class<?> type() default Object.class;

        Class<? extends AbstractC79591s> value();
    }

    a[] attrs() default {};

    boolean prepend() default false;

    b[] props() default {};
}
