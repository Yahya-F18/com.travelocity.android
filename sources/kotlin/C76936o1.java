package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0001\u0010\n*\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lv/o1;", "T", "Lv/n0;", "", "dampingRatio", "stiffness", "visibilityThreshold", "<init>", "(FFLjava/lang/Object;)V", "Lv/q;", "V", "Lv/z1;", "converter", "Lv/o2;", "i", "(Lv/z1;)Lv/o2;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", PhoneLaunchActivity.TAG, "()F", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.o1 */
/* loaded from: classes.dex */
public final class C76936o1<T> implements InterfaceC76931n0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final float dampingRatio;

    /* renamed from: b, reason: from kotlin metadata */
    public final float stiffness;

    /* renamed from: c, reason: from kotlin metadata */
    public final T visibilityThreshold;

    public C76936o1() {
        this(0.0f, 0.0f, null, 7, null);
    }

    public boolean equals(Object other) {
        if (other instanceof C76936o1) {
            C76936o1 c76936o1 = (C76936o1) other;
            if (c76936o1.dampingRatio == this.dampingRatio && c76936o1.stiffness == this.stiffness && Intrinsics.m123810e(c76936o1.visibilityThreshold, this.visibilityThreshold)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f, reason: from getter */
    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    /* renamed from: g, reason: from getter */
    public final float getStiffness() {
        return this.stiffness;
    }

    /* renamed from: h */
    public final T m241066h() {
        return this.visibilityThreshold;
    }

    public int hashCode() {
        T t14 = this.visibilityThreshold;
        return ((((t14 != null ? t14.hashCode() : 0) * 31) + Float.hashCode(this.dampingRatio)) * 31) + Float.hashCode(this.stiffness);
    }

    @Override // kotlin.InterfaceC76910i
    @NotNull
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public <V extends AbstractC76942q> C76937o2<V> mo240896a(@NotNull InterfaceC76972z1<T, V> converter) {
        return new C76937o2<>(this.dampingRatio, this.stiffness, C76914j.m240962b(converter, this.visibilityThreshold));
    }

    public C76936o1(float f14, float f15, T t14) {
        this.dampingRatio = f14;
        this.stiffness = f15;
        this.visibilityThreshold = t14;
    }

    public /* synthetic */ C76936o1(float f14, float f15, Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 1.0f : f14, (i14 & 2) != 0 ? 1500.0f : f15, (i14 & 4) != 0 ? null : obj);
    }
}
