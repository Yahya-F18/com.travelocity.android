package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\f\"\b\b\u0001\u0010\t*\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lv/p1;", "T", "Lv/i;", "animationSpec", "", "startDelayNanos", "<init>", "(Lv/i;J)V", "Lv/q;", "V", "Lv/z1;", "converter", "Lv/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/z1;)Lv/c2;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lv/i;", "getAnimationSpec", "()Lv/i;", "b", "J", "getStartDelayNanos", "()J", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.p1 */
/* loaded from: classes.dex */
public final class C76940p1<T> implements InterfaceC76910i<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76910i<T> animationSpec;

    /* renamed from: b, reason: from kotlin metadata */
    public final long startDelayNanos;

    public C76940p1(@NotNull InterfaceC76910i<T> interfaceC76910i, long j14) {
        this.animationSpec = interfaceC76910i;
        this.startDelayNanos = j14;
    }

    @Override // kotlin.InterfaceC76910i
    @NotNull
    /* renamed from: a */
    public <V extends AbstractC76942q> InterfaceC76889c2<V> mo240896a(@NotNull InterfaceC76972z1<T, V> converter) {
        return new C76944q1(this.animationSpec.mo240896a(converter), this.startDelayNanos);
    }

    public boolean equals(Object other) {
        if (!(other instanceof C76940p1)) {
            return false;
        }
        C76940p1 c76940p1 = (C76940p1) other;
        return c76940p1.startDelayNanos == this.startDelayNanos && Intrinsics.m123810e(c76940p1.animationSpec, this.animationSpec);
    }

    public int hashCode() {
        return (this.animationSpec.hashCode() * 31) + Long.hashCode(this.startDelayNanos);
    }
}
