package hn3;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;

/* compiled from: Qualified.java */
/* renamed from: hn3.a0 */
/* loaded from: classes10.dex */
public final class C32499a0<T> {

    /* renamed from: a */
    public final Class<? extends Annotation> f122180a;

    /* renamed from: b */
    public final Class<T> f122181b;

    /* compiled from: Qualified.java */
    /* renamed from: hn3.a0$a */
    public @interface a {
    }

    public C32499a0(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f122180a = cls;
        this.f122181b = cls2;
    }

    @NonNull
    /* renamed from: a */
    public static <T> C32499a0<T> m96195a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new C32499a0<>(cls, cls2);
    }

    @NonNull
    /* renamed from: b */
    public static <T> C32499a0<T> m96196b(Class<T> cls) {
        return new C32499a0<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C32499a0.class != obj.getClass()) {
            return false;
        }
        C32499a0 c32499a0 = (C32499a0) obj;
        if (this.f122181b.equals(c32499a0.f122181b)) {
            return this.f122180a.equals(c32499a0.f122180a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f122181b.hashCode() * 31) + this.f122180a.hashCode();
    }

    public String toString() {
        if (this.f122180a == a.class) {
            return this.f122181b.getName();
        }
        return "@" + this.f122180a.getName() + " " + this.f122181b.getName();
    }
}
