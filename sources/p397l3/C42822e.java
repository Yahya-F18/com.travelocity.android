package p397l3;

import androidx.annotation.NonNull;

/* compiled from: Pair.java */
/* renamed from: l3.e */
/* loaded from: classes.dex */
public class C42822e<F, S> {

    /* renamed from: a */
    public final F f170659a;

    /* renamed from: b */
    public final S f170660b;

    public C42822e(F f14, S s14) {
        this.f170659a = f14;
        this.f170660b = s14;
    }

    @NonNull
    /* renamed from: a */
    public static <A, B> C42822e<A, B> m135050a(A a14, B b14) {
        return new C42822e<>(a14, b14);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C42822e)) {
            return false;
        }
        C42822e c42822e = (C42822e) obj;
        return C42821d.m135045a(c42822e.f170659a, this.f170659a) && C42821d.m135045a(c42822e.f170660b, this.f170660b);
    }

    public int hashCode() {
        F f14 = this.f170659a;
        int iHashCode = f14 == null ? 0 : f14.hashCode();
        S s14 = this.f170660b;
        return iHashCode ^ (s14 != null ? s14.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        return "Pair{" + this.f170659a + " " + this.f170660b + "}";
    }
}
