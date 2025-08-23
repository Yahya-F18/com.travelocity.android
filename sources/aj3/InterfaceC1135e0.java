package aj3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonTypeInfo.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.e0 */
/* loaded from: classes3.dex */
public @interface InterfaceC1135e0 {

    /* compiled from: JsonTypeInfo.java */
    /* renamed from: aj3.e0$a */
    public enum a {
        PROPERTY,
        WRAPPER_OBJECT,
        WRAPPER_ARRAY,
        EXTERNAL_PROPERTY,
        EXISTING_PROPERTY
    }

    /* compiled from: JsonTypeInfo.java */
    /* renamed from: aj3.e0$b */
    public enum b {
        NONE(null),
        CLASS("@class"),
        MINIMAL_CLASS("@c"),
        NAME("@type"),
        DEDUCTION(null),
        CUSTOM(null);


        /* renamed from: d */
        public final String f5861d;

        b(String str) {
            this.f5861d = str;
        }

        /* renamed from: a */
        public String m3637a() {
            return this.f5861d;
        }
    }

    /* compiled from: JsonTypeInfo.java */
    @Deprecated
    /* renamed from: aj3.e0$c */
    public static abstract class c {
    }

    Class<?> defaultImpl() default InterfaceC1135e0.class;

    a include() default a.PROPERTY;

    String property() default "";

    b use();

    boolean visible() default false;
}
