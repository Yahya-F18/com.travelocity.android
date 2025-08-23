package jj3;

import ij3.C34835x;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonNaming.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: jj3.d */
/* loaded from: classes10.dex */
public @interface InterfaceC37008d {
    Class<? extends C34835x> value() default C34835x.class;
}
