package aj3;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: JsonIgnoreProperties.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.p */
/* loaded from: classes3.dex */
public @interface InterfaceC1156p {

    /* compiled from: JsonIgnoreProperties.java */
    /* renamed from: aj3.p$a */
    public static class a implements Serializable {

        /* renamed from: i */
        public static final a f5927i = new a(Collections.EMPTY_SET, false, false, false, true);
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Set<String> f5928d;

        /* renamed from: e */
        public final boolean f5929e;

        /* renamed from: f */
        public final boolean f5930f;

        /* renamed from: g */
        public final boolean f5931g;

        /* renamed from: h */
        public final boolean f5932h;

        public a(Set<String> set, boolean z14, boolean z15, boolean z16, boolean z17) {
            if (set == null) {
                this.f5928d = Collections.EMPTY_SET;
            } else {
                this.f5928d = set;
            }
            this.f5929e = z14;
            this.f5930f = z15;
            this.f5931g = z16;
            this.f5932h = z17;
        }

        /* renamed from: a */
        public static Set<String> m3682a(String[] strArr) {
            if (strArr == null || strArr.length == 0) {
                return Collections.EMPTY_SET;
            }
            HashSet hashSet = new HashSet(strArr.length);
            for (String str : strArr) {
                hashSet.add(str);
            }
            return hashSet;
        }

        /* renamed from: b */
        public static boolean m3683b(Set<String> set, boolean z14, boolean z15, boolean z16, boolean z17) {
            a aVar = f5927i;
            if (z14 == aVar.f5929e && z15 == aVar.f5930f && z16 == aVar.f5931g && z17 == aVar.f5932h) {
                return set == null || set.size() == 0;
            }
            return false;
        }

        /* renamed from: c */
        public static boolean m3684c(a aVar, a aVar2) {
            return aVar.f5929e == aVar2.f5929e && aVar.f5932h == aVar2.f5932h && aVar.f5930f == aVar2.f5930f && aVar.f5931g == aVar2.f5931g && aVar.f5928d.equals(aVar2.f5928d);
        }

        /* renamed from: d */
        public static Set<String> m3685d(Set<String> set, Set<String> set2) {
            if (set.isEmpty()) {
                return set2;
            }
            if (set2.isEmpty()) {
                return set;
            }
            HashSet hashSet = new HashSet(set.size() + set2.size());
            hashSet.addAll(set);
            hashSet.addAll(set2);
            return hashSet;
        }

        /* renamed from: e */
        public static a m3686e(Set<String> set, boolean z14, boolean z15, boolean z16, boolean z17) {
            return m3683b(set, z14, z15, z16, z17) ? f5927i : new a(set, z14, z15, z16, z17);
        }

        /* renamed from: f */
        public static a m3687f() {
            return f5927i;
        }

        /* renamed from: i */
        public static a m3688i(InterfaceC1156p interfaceC1156p) {
            return interfaceC1156p == null ? f5927i : m3686e(m3682a(interfaceC1156p.value()), interfaceC1156p.ignoreUnknown(), interfaceC1156p.allowGetters(), interfaceC1156p.allowSetters(), false);
        }

        /* renamed from: l */
        public static a m3689l(a aVar, a aVar2) {
            return aVar == null ? aVar2 : aVar.m3693m(aVar2);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && m3684c(this, (a) obj);
        }

        /* renamed from: g */
        public Set<String> m3690g() {
            return this.f5931g ? Collections.EMPTY_SET : this.f5928d;
        }

        /* renamed from: h */
        public Set<String> m3691h() {
            return this.f5930f ? Collections.EMPTY_SET : this.f5928d;
        }

        public int hashCode() {
            return this.f5928d.size() + (this.f5929e ? 1 : -3) + (this.f5930f ? 3 : -7) + (this.f5931g ? 7 : -11) + (this.f5932h ? 11 : -13);
        }

        /* renamed from: j */
        public boolean m3692j() {
            return this.f5929e;
        }

        /* renamed from: m */
        public a m3693m(a aVar) {
            if (aVar == null || aVar == f5927i) {
                return this;
            }
            if (!aVar.f5932h) {
                return aVar;
            }
            if (m3684c(this, aVar)) {
                return this;
            }
            return m3686e(m3685d(this.f5928d, aVar.f5928d), this.f5929e || aVar.f5929e, this.f5930f || aVar.f5930f, this.f5931g || aVar.f5931g, true);
        }

        public Object readResolve() {
            return m3683b(this.f5928d, this.f5929e, this.f5930f, this.f5931g, this.f5932h) ? f5927i : this;
        }

        public String toString() {
            return String.format("JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)", this.f5928d, Boolean.valueOf(this.f5929e), Boolean.valueOf(this.f5930f), Boolean.valueOf(this.f5931g), Boolean.valueOf(this.f5932h));
        }
    }

    boolean allowGetters() default false;

    boolean allowSetters() default false;

    boolean ignoreUnknown() default false;

    String[] value() default {};
}
