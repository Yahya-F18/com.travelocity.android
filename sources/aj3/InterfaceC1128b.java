package aj3;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JacksonInject.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.b */
/* loaded from: classes3.dex */
public @interface InterfaceC1128b {

    /* compiled from: JacksonInject.java */
    /* renamed from: aj3.b$a */
    public static class a implements Serializable {

        /* renamed from: f */
        public static final a f5842f = new a(null, null);
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Object f5843d;

        /* renamed from: e */
        public final Boolean f5844e;

        public a(Object obj, Boolean bool) {
            this.f5843d = obj;
            this.f5844e = bool;
        }

        /* renamed from: a */
        public static boolean m3622a(Object obj, Boolean bool) {
            return obj == null && bool == null;
        }

        /* renamed from: b */
        public static a m3623b(Object obj, Boolean bool) {
            if ("".equals(obj)) {
                obj = null;
            }
            return m3622a(obj, bool) ? f5842f : new a(obj, bool);
        }

        /* renamed from: c */
        public static a m3624c(Object obj) {
            return m3623b(obj, null);
        }

        /* renamed from: d */
        public static a m3625d(InterfaceC1128b interfaceC1128b) {
            return interfaceC1128b == null ? f5842f : m3623b(interfaceC1128b.value(), interfaceC1128b.useInput().m3695a());
        }

        /* renamed from: e */
        public Object m3626e() {
            return this.f5843d;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == getClass()) {
                a aVar = (a) obj;
                if (EnumC1157p0.m3694b(this.f5844e, aVar.f5844e)) {
                    Object obj2 = this.f5843d;
                    return obj2 == null ? aVar.f5843d == null : obj2.equals(aVar.f5843d);
                }
            }
            return false;
        }

        /* renamed from: f */
        public boolean m3627f() {
            return this.f5843d != null;
        }

        /* renamed from: g */
        public boolean m3628g(boolean z14) {
            Boolean bool = this.f5844e;
            return bool == null ? z14 : bool.booleanValue();
        }

        /* renamed from: h */
        public a m3629h(Object obj) {
            return (obj != null ? !obj.equals(this.f5843d) : this.f5843d != null) ? new a(obj, this.f5844e) : this;
        }

        public int hashCode() {
            Object obj = this.f5843d;
            int iHashCode = obj != null ? 1 + obj.hashCode() : 1;
            Boolean bool = this.f5844e;
            return bool != null ? iHashCode + bool.hashCode() : iHashCode;
        }

        public String toString() {
            return String.format("JacksonInject.Value(id=%s,useInput=%s)", this.f5843d, this.f5844e);
        }
    }

    EnumC1157p0 useInput() default EnumC1157p0.DEFAULT;

    String value() default "";
}
