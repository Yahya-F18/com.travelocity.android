package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CapturedTypeApproximation.kt */
/* loaded from: classes11.dex */
public final class ApproximationBounds<T> {

    /* renamed from: a */
    public final T f164060a;

    /* renamed from: b */
    public final T f164061b;

    public ApproximationBounds(T t14, T t15) {
        this.f164060a = t14;
        this.f164061b = t15;
    }

    /* renamed from: a */
    public final T m129954a() {
        return this.f164060a;
    }

    /* renamed from: b */
    public final T m129955b() {
        return this.f164061b;
    }

    /* renamed from: c */
    public final T m129956c() {
        return this.f164060a;
    }

    /* renamed from: d */
    public final T m129957d() {
        return this.f164061b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApproximationBounds)) {
            return false;
        }
        ApproximationBounds approximationBounds = (ApproximationBounds) obj;
        return Intrinsics.m123810e(this.f164060a, approximationBounds.f164060a) && Intrinsics.m123810e(this.f164061b, approximationBounds.f164061b);
    }

    public int hashCode() {
        T t14 = this.f164060a;
        int iHashCode = (t14 == null ? 0 : t14.hashCode()) * 31;
        T t15 = this.f164061b;
        return iHashCode + (t15 != null ? t15.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ApproximationBounds(lower=" + this.f164060a + ", upper=" + this.f164061b + ')';
    }
}
