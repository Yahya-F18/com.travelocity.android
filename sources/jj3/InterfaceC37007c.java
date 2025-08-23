package jj3;

import ak3.InterfaceC1265j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonDeserialize.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: jj3.c */
/* loaded from: classes10.dex */
public @interface InterfaceC37007c {
    /* renamed from: as */
    Class<?> m110570as() default Void.class;

    Class<?> builder() default Void.class;

    Class<?> contentAs() default Void.class;

    Class<? extends InterfaceC1265j> contentConverter() default InterfaceC1265j.a.class;

    Class<? extends AbstractC34822k> contentUsing() default AbstractC34822k.a.class;

    Class<? extends InterfaceC1265j> converter() default InterfaceC1265j.a.class;

    Class<?> keyAs() default Void.class;

    Class<? extends AbstractC34826o> keyUsing() default AbstractC34826o.a.class;

    Class<? extends AbstractC34822k> using() default AbstractC34822k.a.class;
}
