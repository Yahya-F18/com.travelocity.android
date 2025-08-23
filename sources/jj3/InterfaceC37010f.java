package jj3;

import ak3.InterfaceC1265j;
import ij3.AbstractC34825n;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonSerialize.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: jj3.f */
/* loaded from: classes10.dex */
public @interface InterfaceC37010f {

    /* compiled from: JsonSerialize.java */
    @Deprecated
    /* renamed from: jj3.f$a */
    public enum a {
        ALWAYS,
        NON_NULL,
        NON_DEFAULT,
        NON_EMPTY,
        DEFAULT_INCLUSION
    }

    /* compiled from: JsonSerialize.java */
    /* renamed from: jj3.f$b */
    public enum b {
        DYNAMIC,
        STATIC,
        DEFAULT_TYPING
    }

    /* renamed from: as */
    Class<?> m110571as() default Void.class;

    Class<?> contentAs() default Void.class;

    Class<? extends InterfaceC1265j> contentConverter() default InterfaceC1265j.a.class;

    Class<? extends AbstractC34825n> contentUsing() default AbstractC34825n.a.class;

    Class<? extends InterfaceC1265j> converter() default InterfaceC1265j.a.class;

    @Deprecated
    a include() default a.DEFAULT_INCLUSION;

    Class<?> keyAs() default Void.class;

    Class<? extends AbstractC34825n> keyUsing() default AbstractC34825n.a.class;

    Class<? extends AbstractC34825n> nullsUsing() default AbstractC34825n.a.class;

    b typing() default b.DEFAULT_TYPING;

    Class<? extends AbstractC34825n> using() default AbstractC34825n.a.class;
}
