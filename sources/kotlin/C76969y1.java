package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\b\b\u0001\u0010\u000b*\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lv/y1;", "T", "Lv/c0;", "", "durationMillis", "delay", "Lv/d0;", "easing", "<init>", "(IILv/d0;)V", "Lv/q;", "V", "Lv/z1;", "converter", "Lv/p2;", PhoneLaunchActivity.TAG, "(Lv/z1;)Lv/p2;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getDurationMillis", "b", "getDelay", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/d0;", "getEasing", "()Lv/d0;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.y1 */
/* loaded from: classes.dex */
public final class C76969y1<T> implements InterfaceC76887c0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int durationMillis;

    /* renamed from: b, reason: from kotlin metadata */
    public final int delay;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76891d0 easing;

    public C76969y1() {
        this(0, 0, null, 7, null);
    }

    public boolean equals(Object other) {
        if (other instanceof C76969y1) {
            C76969y1 c76969y1 = (C76969y1) other;
            if (c76969y1.durationMillis == this.durationMillis && c76969y1.delay == this.delay && Intrinsics.m123810e(c76969y1.easing, this.easing)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.InterfaceC76887c0, kotlin.InterfaceC76910i
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public <V extends AbstractC76942q> C76941p2<V> mo240896a(@NotNull InterfaceC76972z1<T, V> converter) {
        return new C76941p2<>(this.durationMillis, this.delay, this.easing);
    }

    public int hashCode() {
        return (((this.durationMillis * 31) + this.easing.hashCode()) * 31) + this.delay;
    }

    public C76969y1(int i14, int i15, @NotNull InterfaceC76891d0 interfaceC76891d0) {
        this.durationMillis = i14;
        this.delay = i15;
        this.easing = interfaceC76891d0;
    }

    public /* synthetic */ C76969y1(int i14, int i15, InterfaceC76891d0 interfaceC76891d0, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 300 : i14, (i16 & 2) != 0 ? 0 : i15, (i16 & 4) != 0 ? C76927m0.m241042d() : interfaceC76891d0);
    }
}
