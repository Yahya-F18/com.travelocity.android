package ba;

import p397l3.C42822e;

/* compiled from: MutablePair.java */
/* renamed from: ba.i */
/* loaded from: classes12.dex */
public class C6266i<T> {

    /* renamed from: a */
    public T f32570a;

    /* renamed from: b */
    public T f32571b;

    /* renamed from: a */
    public static boolean m27541a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: b */
    public void m27542b(T t14, T t15) {
        this.f32570a = t14;
        this.f32571b = t15;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C42822e)) {
            return false;
        }
        C42822e c42822e = (C42822e) obj;
        return m27541a(c42822e.f170659a, this.f32570a) && m27541a(c42822e.f170660b, this.f32571b);
    }

    public int hashCode() {
        T t14 = this.f32570a;
        int iHashCode = t14 == null ? 0 : t14.hashCode();
        T t15 = this.f32571b;
        return iHashCode ^ (t15 != null ? t15.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f32570a + " " + this.f32571b + "}";
    }
}
