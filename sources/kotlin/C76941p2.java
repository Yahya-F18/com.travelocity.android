package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorizedAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lv/p2;", "Lv/q;", "V", "Lv/f2;", "", "durationMillis", "delayMillis", "Lv/d0;", "easing", "<init>", "(IILv/d0;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLv/q;Lv/q;Lv/q;)Lv/q;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "g", "()I", "b", PhoneLaunchActivity.TAG, "Lv/d0;", "getEasing", "()Lv/d0;", "Lv/h2;", "Lv/h2;", "anim", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.p2 */
/* loaded from: classes.dex */
public final class C76941p2<V extends AbstractC76942q> implements InterfaceC76901f2<V> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int durationMillis;

    /* renamed from: b, reason: from kotlin metadata */
    public final int delayMillis;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76891d0 easing;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C76909h2<V> anim;

    public C76941p2(int i14, int i15, @NotNull InterfaceC76891d0 interfaceC76891d0) {
        this.durationMillis = i14;
        this.delayMillis = i15;
        this.easing = interfaceC76891d0;
        this.anim = new C76909h2<>(new C76950s0(getDurationMillis(), getDelayMillis(), interfaceC76891d0));
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: c */
    public V mo240906c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (V) this.anim.mo240906c(playTimeNanos, initialValue, targetValue, initialVelocity);
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: d */
    public V mo240907d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (V) this.anim.mo240907d(playTimeNanos, initialValue, targetValue, initialVelocity);
    }

    @Override // kotlin.InterfaceC76901f2
    /* renamed from: f, reason: from getter */
    public int getDelayMillis() {
        return this.delayMillis;
    }

    @Override // kotlin.InterfaceC76901f2
    /* renamed from: g, reason: from getter */
    public int getDurationMillis() {
        return this.durationMillis;
    }
}
