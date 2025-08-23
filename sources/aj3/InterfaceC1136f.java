package aj3;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

/* compiled from: JsonAutoDetect.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.f */
/* loaded from: classes3.dex */
public @interface InterfaceC1136f {

    /* compiled from: JsonAutoDetect.java */
    /* renamed from: aj3.f$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5862a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f5863b;

        static {
            int[] iArr = new int[EnumC1159q0.values().length];
            f5863b = iArr;
            try {
                iArr[EnumC1159q0.CREATOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5863b[EnumC1159q0.FIELD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5863b[EnumC1159q0.GETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5863b[EnumC1159q0.IS_GETTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5863b[EnumC1159q0.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5863b[EnumC1159q0.SETTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5863b[EnumC1159q0.ALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[c.values().length];
            f5862a = iArr2;
            try {
                iArr2[c.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5862a[c.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5862a[c.NON_PRIVATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5862a[c.PROTECTED_AND_PUBLIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5862a[c.PUBLIC_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* compiled from: JsonAutoDetect.java */
    /* renamed from: aj3.f$b */
    public static class b implements Serializable {

        /* renamed from: i */
        public static final c f5864i;

        /* renamed from: j */
        public static final b f5865j;

        /* renamed from: k */
        public static final b f5866k;
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final c f5867d;

        /* renamed from: e */
        public final c f5868e;

        /* renamed from: f */
        public final c f5869f;

        /* renamed from: g */
        public final c f5870g;

        /* renamed from: h */
        public final c f5871h;

        static {
            c cVar = c.PUBLIC_ONLY;
            f5864i = cVar;
            f5865j = new b(cVar, cVar, cVar, c.ANY, cVar);
            c cVar2 = c.DEFAULT;
            f5866k = new b(cVar2, cVar2, cVar2, cVar2, cVar2);
        }

        public b(c cVar, c cVar2, c cVar3, c cVar4, c cVar5) {
            this.f5867d = cVar;
            this.f5868e = cVar2;
            this.f5869f = cVar3;
            this.f5870g = cVar4;
            this.f5871h = cVar5;
        }

        /* renamed from: a */
        public static boolean m3638a(b bVar, b bVar2) {
            return bVar.f5867d == bVar2.f5867d && bVar.f5868e == bVar2.f5868e && bVar.f5869f == bVar2.f5869f && bVar.f5870g == bVar2.f5870g && bVar.f5871h == bVar2.f5871h;
        }

        /* renamed from: b */
        public static b m3639b(c cVar, c cVar2, c cVar3, c cVar4, c cVar5) {
            if (cVar == f5864i) {
                b bVar = f5865j;
                if (cVar2 == bVar.f5868e && cVar3 == bVar.f5869f && cVar4 == bVar.f5870g && cVar5 == bVar.f5871h) {
                    return bVar;
                }
                return null;
            }
            c cVar6 = c.DEFAULT;
            if (cVar == cVar6 && cVar2 == cVar6 && cVar3 == cVar6 && cVar4 == cVar6 && cVar5 == cVar6) {
                return f5866k;
            }
            return null;
        }

        /* renamed from: c */
        public c m3640c() {
            return this.f5871h;
        }

        /* renamed from: d */
        public c m3641d() {
            return this.f5867d;
        }

        /* renamed from: e */
        public c m3642e() {
            return this.f5868e;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && m3638a(this, (b) obj);
        }

        /* renamed from: f */
        public c m3643f() {
            return this.f5869f;
        }

        /* renamed from: g */
        public c m3644g() {
            return this.f5870g;
        }

        public int hashCode() {
            return (this.f5871h.ordinal() * 13) ^ ((this.f5867d.ordinal() + 1) ^ (((this.f5868e.ordinal() * 3) - (this.f5869f.ordinal() * 7)) + (this.f5870g.ordinal() * 11)));
        }

        public Object readResolve() {
            b bVarM3639b = m3639b(this.f5867d, this.f5868e, this.f5869f, this.f5870g, this.f5871h);
            return bVarM3639b == null ? this : bVarM3639b;
        }

        public String toString() {
            return String.format("JsonAutoDetect.Value(fields=%s,getters=%s,isGetters=%s,setters=%s,creators=%s)", this.f5867d, this.f5868e, this.f5869f, this.f5870g, this.f5871h);
        }
    }

    /* compiled from: JsonAutoDetect.java */
    /* renamed from: aj3.f$c */
    public enum c {
        ANY,
        NON_PRIVATE,
        PROTECTED_AND_PUBLIC,
        PUBLIC_ONLY,
        NONE,
        DEFAULT;

        /* renamed from: a */
        public boolean m3645a(Member member) {
            int i14 = a.f5862a[ordinal()];
            if (i14 == 1) {
                return true;
            }
            if (i14 == 3) {
                return !Modifier.isPrivate(member.getModifiers());
            }
            if (i14 != 4) {
                if (i14 != 5) {
                    return false;
                }
            } else if (Modifier.isProtected(member.getModifiers())) {
                return true;
            }
            return Modifier.isPublic(member.getModifiers());
        }
    }

    c creatorVisibility() default c.DEFAULT;

    c fieldVisibility() default c.DEFAULT;

    c getterVisibility() default c.DEFAULT;

    c isGetterVisibility() default c.DEFAULT;

    c setterVisibility() default c.DEFAULT;
}
