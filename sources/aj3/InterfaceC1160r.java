package aj3;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: JsonInclude.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.r */
/* loaded from: classes3.dex */
public @interface InterfaceC1160r {

    /* compiled from: JsonInclude.java */
    /* renamed from: aj3.r$a */
    public enum a {
        ALWAYS,
        NON_NULL,
        NON_ABSENT,
        NON_EMPTY,
        NON_DEFAULT,
        CUSTOM,
        USE_DEFAULTS
    }

    /* compiled from: JsonInclude.java */
    /* renamed from: aj3.r$b */
    public static class b implements Serializable {

        /* renamed from: h */
        public static final b f5953h;
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final a f5954d;

        /* renamed from: e */
        public final a f5955e;

        /* renamed from: f */
        public final Class<?> f5956f;

        /* renamed from: g */
        public final Class<?> f5957g;

        static {
            a aVar = a.USE_DEFAULTS;
            f5953h = new b(aVar, aVar, null, null);
        }

        public b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            this.f5954d = aVar == null ? a.USE_DEFAULTS : aVar;
            this.f5955e = aVar2 == null ? a.USE_DEFAULTS : aVar2;
            this.f5956f = cls == Void.class ? null : cls;
            this.f5957g = cls2 == Void.class ? null : cls2;
        }

        /* renamed from: a */
        public static b m3696a(a aVar, a aVar2) {
            a aVar3 = a.USE_DEFAULTS;
            return ((aVar == aVar3 || aVar == null) && (aVar2 == aVar3 || aVar2 == null)) ? f5953h : new b(aVar, aVar2, null, null);
        }

        /* renamed from: b */
        public static b m3697b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            if (cls == Void.class) {
                cls = null;
            }
            if (cls2 == Void.class) {
                cls2 = null;
            }
            a aVar3 = a.USE_DEFAULTS;
            return ((aVar == aVar3 || aVar == null) && (aVar2 == aVar3 || aVar2 == null) && cls == null && cls2 == null) ? f5953h : new b(aVar, aVar2, cls, cls2);
        }

        /* renamed from: c */
        public static b m3698c() {
            return f5953h;
        }

        /* renamed from: d */
        public static b m3699d(InterfaceC1160r interfaceC1160r) {
            if (interfaceC1160r == null) {
                return f5953h;
            }
            a aVarValue = interfaceC1160r.value();
            a aVarContent = interfaceC1160r.content();
            a aVar = a.USE_DEFAULTS;
            if (aVarValue == aVar && aVarContent == aVar) {
                return f5953h;
            }
            Class<?> clsValueFilter = interfaceC1160r.valueFilter();
            if (clsValueFilter == Void.class) {
                clsValueFilter = null;
            }
            Class<?> clsContentFilter = interfaceC1160r.contentFilter();
            return new b(aVarValue, aVarContent, clsValueFilter, clsContentFilter != Void.class ? clsContentFilter : null);
        }

        /* renamed from: i */
        public static b m3700i(b bVar, b bVar2) {
            return bVar == null ? bVar2 : bVar.m3708n(bVar2);
        }

        /* renamed from: j */
        public static b m3701j(b... bVarArr) {
            b bVar = null;
            for (b bVarM3708n : bVarArr) {
                if (bVarM3708n != null) {
                    if (bVar != null) {
                        bVarM3708n = bVar.m3708n(bVarM3708n);
                    }
                    bVar = bVarM3708n;
                }
            }
            return bVar;
        }

        /* renamed from: e */
        public Class<?> m3702e() {
            return this.f5957g;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f5954d == this.f5954d && bVar.f5955e == this.f5955e && bVar.f5956f == this.f5956f && bVar.f5957g == this.f5957g;
        }

        /* renamed from: f */
        public a m3703f() {
            return this.f5955e;
        }

        /* renamed from: g */
        public Class<?> m3704g() {
            return this.f5956f;
        }

        /* renamed from: h */
        public a m3705h() {
            return this.f5954d;
        }

        public int hashCode() {
            return (this.f5954d.hashCode() << 2) + this.f5955e.hashCode();
        }

        /* renamed from: l */
        public b m3706l(Class<?> cls) {
            a aVar;
            if (cls == null || cls == Void.class) {
                aVar = a.USE_DEFAULTS;
                cls = null;
            } else {
                aVar = a.CUSTOM;
            }
            return m3697b(this.f5954d, aVar, this.f5956f, cls);
        }

        /* renamed from: m */
        public b m3707m(a aVar) {
            return aVar == this.f5955e ? this : new b(this.f5954d, aVar, this.f5956f, this.f5957g);
        }

        /* renamed from: n */
        public b m3708n(b bVar) {
            if (bVar == null || bVar == f5953h) {
                return this;
            }
            a aVar = bVar.f5954d;
            a aVar2 = bVar.f5955e;
            Class<?> cls = bVar.f5956f;
            Class<?> cls2 = bVar.f5957g;
            a aVar3 = this.f5954d;
            boolean z14 = (aVar == aVar3 || aVar == a.USE_DEFAULTS) ? false : true;
            a aVar4 = this.f5955e;
            boolean z15 = (aVar2 == aVar4 || aVar2 == a.USE_DEFAULTS) ? false : true;
            Class<?> cls3 = this.f5956f;
            return z14 ? z15 ? new b(aVar, aVar2, cls, cls2) : new b(aVar, aVar4, cls, cls2) : z15 ? new b(aVar3, aVar2, cls, cls2) : (cls == cls3 && cls2 == cls3) ? false : true ? new b(aVar3, aVar4, cls, cls2) : this;
        }

        /* renamed from: o */
        public b m3709o(a aVar) {
            return aVar == this.f5954d ? this : new b(aVar, this.f5955e, this.f5956f, this.f5957g);
        }

        public Object readResolve() {
            a aVar = this.f5954d;
            a aVar2 = a.USE_DEFAULTS;
            return (aVar == aVar2 && this.f5955e == aVar2 && this.f5956f == null && this.f5957g == null) ? f5953h : this;
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder(80);
            sb4.append("JsonInclude.Value(value=");
            sb4.append(this.f5954d);
            sb4.append(",content=");
            sb4.append(this.f5955e);
            if (this.f5956f != null) {
                sb4.append(",valueFilter=");
                sb4.append(this.f5956f.getName());
                sb4.append(".class");
            }
            if (this.f5957g != null) {
                sb4.append(",contentFilter=");
                sb4.append(this.f5957g.getName());
                sb4.append(".class");
            }
            sb4.append(')');
            return sb4.toString();
        }
    }

    a content() default a.ALWAYS;

    Class<?> contentFilter() default Void.class;

    a value() default a.ALWAYS;

    Class<?> valueFilter() default Void.class;
}
