package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorizedAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B!\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\fJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J0\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J0\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001f¨\u0006!"}, m122960d2 = {"Lv/o2;", "Lv/q;", "V", "Lv/g2;", "", "dampingRatio", "stiffness", "Lv/s;", "anims", "<init>", "(FFLv/s;)V", "visibilityThreshold", "(FFLv/q;)V", "initialValue", "targetValue", "initialVelocity", "", "b", "(Lv/q;Lv/q;Lv/q;)J", "e", "(Lv/q;Lv/q;Lv/q;)Lv/q;", "playTimeNanos", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLv/q;Lv/q;Lv/q;)Lv/q;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "getDampingRatio", "()F", "getStiffness", "", "()Z", "isInfinite", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.o2 */
/* loaded from: classes.dex */
public final class C76937o2<V extends AbstractC76942q> implements InterfaceC76905g2<V> {

    /* renamed from: a, reason: from kotlin metadata */
    public final float dampingRatio;

    /* renamed from: b, reason: from kotlin metadata */
    public final float stiffness;

    /* renamed from: c */
    public final /* synthetic */ C76909h2<V> f312290c;

    public C76937o2(float f14, float f15, InterfaceC76949s interfaceC76949s) {
        this.dampingRatio = f14;
        this.stiffness = f15;
        this.f312290c = new C76909h2<>(interfaceC76949s);
    }

    @Override // kotlin.InterfaceC76905g2, kotlin.InterfaceC76889c2
    /* renamed from: a */
    public boolean mo240904a() {
        return this.f312290c.mo240904a();
    }

    @Override // kotlin.InterfaceC76889c2
    /* renamed from: b */
    public long mo240905b(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return this.f312290c.mo240905b(initialValue, targetValue, initialVelocity);
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: c */
    public V mo240906c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (V) this.f312290c.mo240906c(playTimeNanos, initialValue, targetValue, initialVelocity);
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: d */
    public V mo240907d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (V) this.f312290c.mo240907d(playTimeNanos, initialValue, targetValue, initialVelocity);
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: e */
    public V mo240908e(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return (V) this.f312290c.mo240908e(initialValue, targetValue, initialVelocity);
    }

    public C76937o2(float f14, float f15, V v14) {
        this(f14, f15, C76893d2.m240919c(v14, f14, f15));
    }
}
