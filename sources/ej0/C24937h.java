package ej0;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: ConfigSetting.java */
/* renamed from: ej0.h */
/* loaded from: classes17.dex */
public final class C24937h {

    /* renamed from: d */
    public static final Set<String> f89663d = new HashSet(Arrays.asList("DD_API_KEY", "dd.api-key", "dd.profiling.api-key", "dd.profiling.apikey"));

    /* renamed from: a */
    public final String f89664a;

    /* renamed from: b */
    public final Object f89665b;

    /* renamed from: c */
    public final EnumC24936g f89666c;

    public C24937h(String str, Object obj, EnumC24936g enumC24936g) {
        this.f89664a = str;
        this.f89665b = m74055a(str, obj);
        this.f89666c = enumC24936g;
    }

    /* renamed from: a */
    public static Object m74055a(String str, Object obj) {
        return f89663d.contains(str) ? "<hidden>" : obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C24937h.class == obj.getClass()) {
            C24937h c24937h = (C24937h) obj;
            if (this.f89664a.equals(c24937h.f89664a) && Objects.equals(this.f89665b, c24937h.f89665b) && this.f89666c == c24937h.f89666c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f89664a, this.f89665b, this.f89666c);
    }

    public String toString() {
        return "ConfigSetting{key='" + this.f89664a + "', value=" + this.f89665b + ", origin=" + this.f89666c + '}';
    }
}
