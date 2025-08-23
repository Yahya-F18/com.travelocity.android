package ut3;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* compiled from: Timed.java */
/* renamed from: ut3.b */
/* loaded from: classes11.dex */
public final class C76444b<T> {

    /* renamed from: a */
    public final T f310014a;

    /* renamed from: b */
    public final long f310015b;

    /* renamed from: c */
    public final TimeUnit f310016c;

    public C76444b(T t14, long j14, TimeUnit timeUnit) {
        Objects.requireNonNull(t14, "value is null");
        this.f310014a = t14;
        this.f310015b = j14;
        Objects.requireNonNull(timeUnit, "unit is null");
        this.f310016c = timeUnit;
    }

    /* renamed from: a */
    public long m239507a() {
        return this.f310015b;
    }

    /* renamed from: b */
    public T m239508b() {
        return this.f310014a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C76444b) {
            C76444b c76444b = (C76444b) obj;
            if (Objects.equals(this.f310014a, c76444b.f310014a) && this.f310015b == c76444b.f310015b && Objects.equals(this.f310016c, c76444b.f310016c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f310014a.hashCode() * 31;
        long j14 = this.f310015b;
        return ((iHashCode + ((int) (j14 ^ (j14 >>> 31)))) * 31) + this.f310016c.hashCode();
    }

    public String toString() {
        return "Timed[time=" + this.f310015b + ", unit=" + this.f310016c + ", value=" + this.f310014a + "]";
    }
}
