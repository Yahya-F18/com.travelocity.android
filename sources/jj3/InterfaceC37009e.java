package jj3;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonPOJOBuilder.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: jj3.e */
/* loaded from: classes10.dex */
public @interface InterfaceC37009e {

    /* compiled from: JsonPOJOBuilder.java */
    /* renamed from: jj3.e$a */
    public static class a {

        /* renamed from: a */
        public final String f142001a;

        /* renamed from: b */
        public final String f142002b;

        public a(InterfaceC37009e interfaceC37009e) {
            this(interfaceC37009e.buildMethodName(), interfaceC37009e.withPrefix());
        }

        public a(String str, String str2) {
            this.f142001a = str;
            this.f142002b = str2;
        }
    }

    String buildMethodName() default "build";

    String withPrefix() default "with";
}
