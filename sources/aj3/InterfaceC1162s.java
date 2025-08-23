package aj3;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: JsonIncludeProperties.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.s */
/* loaded from: classes3.dex */
public @interface InterfaceC1162s {

    /* compiled from: JsonIncludeProperties.java */
    /* renamed from: aj3.s$a */
    public static class a implements Serializable {

        /* renamed from: e */
        public static final a f5959e = new a(null);
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Set<String> f5960d;

        public a(Set<String> set) {
            this.f5960d = set;
        }

        /* renamed from: a */
        public static Set<String> m3710a(String[] strArr) {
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
        public static boolean m3711b(Set<String> set, Set<String> set2) {
            return set == null ? set2 == null : set.equals(set2);
        }

        /* renamed from: c */
        public static a m3712c() {
            return f5959e;
        }

        /* renamed from: d */
        public static a m3713d(InterfaceC1162s interfaceC1162s) {
            return interfaceC1162s == null ? f5959e : new a(m3710a(interfaceC1162s.value()));
        }

        /* renamed from: e */
        public Set<String> m3714e() {
            return this.f5960d;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return obj != null && obj.getClass() == getClass() && m3711b(this.f5960d, ((a) obj).f5960d);
        }

        public int hashCode() {
            Set<String> set = this.f5960d;
            if (set == null) {
                return 0;
            }
            return set.size();
        }

        public String toString() {
            return String.format("JsonIncludeProperties.Value(included=%s)", this.f5960d);
        }
    }

    String[] value() default {};
}
