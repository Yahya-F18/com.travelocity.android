package aj3;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonSetter.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.b0 */
/* loaded from: classes3.dex */
public @interface InterfaceC1129b0 {

    /* compiled from: JsonSetter.java */
    /* renamed from: aj3.b0$a */
    public static class a implements Serializable {

        /* renamed from: f */
        public static final a f5845f;
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final EnumC1145j0 f5846d;

        /* renamed from: e */
        public final EnumC1145j0 f5847e;

        static {
            EnumC1145j0 enumC1145j0 = EnumC1145j0.DEFAULT;
            f5845f = new a(enumC1145j0, enumC1145j0);
        }

        public a(EnumC1145j0 enumC1145j0, EnumC1145j0 enumC1145j02) {
            this.f5846d = enumC1145j0;
            this.f5847e = enumC1145j02;
        }

        /* renamed from: a */
        public static boolean m3630a(EnumC1145j0 enumC1145j0, EnumC1145j0 enumC1145j02) {
            EnumC1145j0 enumC1145j03 = EnumC1145j0.DEFAULT;
            return enumC1145j0 == enumC1145j03 && enumC1145j02 == enumC1145j03;
        }

        /* renamed from: b */
        public static a m3631b(EnumC1145j0 enumC1145j0, EnumC1145j0 enumC1145j02) {
            if (enumC1145j0 == null) {
                enumC1145j0 = EnumC1145j0.DEFAULT;
            }
            if (enumC1145j02 == null) {
                enumC1145j02 = EnumC1145j0.DEFAULT;
            }
            return m3630a(enumC1145j0, enumC1145j02) ? f5845f : new a(enumC1145j0, enumC1145j02);
        }

        /* renamed from: c */
        public static a m3632c() {
            return f5845f;
        }

        /* renamed from: d */
        public static a m3633d(InterfaceC1129b0 interfaceC1129b0) {
            return interfaceC1129b0 == null ? f5845f : m3631b(interfaceC1129b0.nulls(), interfaceC1129b0.contentNulls());
        }

        /* renamed from: e */
        public EnumC1145j0 m3634e() {
            return this.f5847e;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == getClass()) {
                a aVar = (a) obj;
                if (aVar.f5846d == this.f5846d && aVar.f5847e == this.f5847e) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public EnumC1145j0 m3635f() {
            EnumC1145j0 enumC1145j0 = this.f5847e;
            if (enumC1145j0 == EnumC1145j0.DEFAULT) {
                return null;
            }
            return enumC1145j0;
        }

        /* renamed from: g */
        public EnumC1145j0 m3636g() {
            EnumC1145j0 enumC1145j0 = this.f5846d;
            if (enumC1145j0 == EnumC1145j0.DEFAULT) {
                return null;
            }
            return enumC1145j0;
        }

        public int hashCode() {
            return this.f5846d.ordinal() + (this.f5847e.ordinal() << 2);
        }

        public Object readResolve() {
            return m3630a(this.f5846d, this.f5847e) ? f5845f : this;
        }

        public String toString() {
            return String.format("JsonSetter.Value(valueNulls=%s,contentNulls=%s)", this.f5846d, this.f5847e);
        }
    }

    EnumC1145j0 contentNulls() default EnumC1145j0.DEFAULT;

    EnumC1145j0 nulls() default EnumC1145j0.DEFAULT;

    String value() default "";
}
