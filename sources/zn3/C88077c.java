package zn3;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FieldDescriptor.java */
/* renamed from: zn3.c */
/* loaded from: classes10.dex */
public final class C88077c {

    /* renamed from: a */
    public final String f364438a;

    /* renamed from: b */
    public final Map<Class<?>, Object> f364439b;

    /* compiled from: FieldDescriptor.java */
    /* renamed from: zn3.c$b */
    public static final class b {

        /* renamed from: a */
        public final String f364440a;

        /* renamed from: b */
        public Map<Class<?>, Object> f364441b = null;

        public b(String str) {
            this.f364440a = str;
        }

        @NonNull
        /* renamed from: a */
        public C88077c m277197a() {
            return new C88077c(this.f364440a, this.f364441b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f364441b)));
        }

        @NonNull
        /* renamed from: b */
        public <T extends Annotation> b m277198b(@NonNull T t14) {
            if (this.f364441b == null) {
                this.f364441b = new HashMap();
            }
            this.f364441b.put(t14.annotationType(), t14);
            return this;
        }
    }

    @NonNull
    /* renamed from: a */
    public static b m277193a(@NonNull String str) {
        return new b(str);
    }

    @NonNull
    /* renamed from: d */
    public static C88077c m277194d(@NonNull String str) {
        return new C88077c(str, Collections.EMPTY_MAP);
    }

    @NonNull
    /* renamed from: b */
    public String m277195b() {
        return this.f364438a;
    }

    /* renamed from: c */
    public <T extends Annotation> T m277196c(@NonNull Class<T> cls) {
        return (T) this.f364439b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C88077c)) {
            return false;
        }
        C88077c c88077c = (C88077c) obj;
        return this.f364438a.equals(c88077c.f364438a) && this.f364439b.equals(c88077c.f364439b);
    }

    public int hashCode() {
        return (this.f364438a.hashCode() * 31) + this.f364439b.hashCode();
    }

    @NonNull
    public String toString() {
        return "FieldDescriptor{name=" + this.f364438a + ", properties=" + this.f364439b.values() + "}";
    }

    public C88077c(String str, Map<Class<?>, Object> map) {
        this.f364438a = str;
        this.f364439b = map;
    }
}
