package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010!¨\u0006#"}, m122960d2 = {"Lv/q1;", "Lv/q;", "V", "Lv/c2;", "vectorizedAnimationSpec", "", "startDelayNanos", "<init>", "(Lv/c2;J)V", "initialValue", "targetValue", "initialVelocity", "b", "(Lv/q;Lv/q;Lv/q;)J", "playTimeNanos", "d", "(JLv/q;Lv/q;Lv/q;)Lv/q;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/c2;", "getVectorizedAnimationSpec", "()Lv/c2;", "J", "getStartDelayNanos", "()J", "()Z", "isInfinite", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.q1 */
/* loaded from: classes.dex */
public final class C76944q1<V extends AbstractC76942q> implements InterfaceC76889c2<V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76889c2<V> vectorizedAnimationSpec;

    /* renamed from: b, reason: from kotlin metadata */
    public final long startDelayNanos;

    public C76944q1(@NotNull InterfaceC76889c2<V> interfaceC76889c2, long j14) {
        this.vectorizedAnimationSpec = interfaceC76889c2;
        this.startDelayNanos = j14;
    }

    @Override // kotlin.InterfaceC76889c2
    /* renamed from: a */
    public boolean mo240904a() {
        return this.vectorizedAnimationSpec.mo240904a();
    }

    @Override // kotlin.InterfaceC76889c2
    /* renamed from: b */
    public long mo240905b(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return this.vectorizedAnimationSpec.mo240905b(initialValue, targetValue, initialVelocity) + this.startDelayNanos;
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: c */
    public V mo240906c(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        long j14 = this.startDelayNanos;
        return playTimeNanos < j14 ? initialValue : (V) this.vectorizedAnimationSpec.mo240906c(playTimeNanos - j14, initialValue, targetValue, initialVelocity);
    }

    @Override // kotlin.InterfaceC76889c2
    @NotNull
    /* renamed from: d */
    public V mo240907d(long playTimeNanos, @NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        long j14 = this.startDelayNanos;
        return playTimeNanos < j14 ? initialVelocity : (V) this.vectorizedAnimationSpec.mo240907d(playTimeNanos - j14, initialValue, targetValue, initialVelocity);
    }

    public boolean equals(Object other) {
        if (!(other instanceof C76944q1)) {
            return false;
        }
        C76944q1 c76944q1 = (C76944q1) other;
        return c76944q1.startDelayNanos == this.startDelayNanos && Intrinsics.m123810e(c76944q1.vectorizedAnimationSpec, this.vectorizedAnimationSpec);
    }

    public int hashCode() {
        return (this.vectorizedAnimationSpec.hashCode() * 31) + Long.hashCode(this.startDelayNanos);
    }
}
