package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0001\u0010\u000e*\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\n\u001a\u00020\t8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, m122960d2 = {"Lv/i1;", "T", "Lv/n0;", "", "iterations", "Lv/c0;", DialogElement.JSON_PROPERTY_ANIMATION, "Lv/h1;", "repeatMode", "Lv/r1;", "initialStartOffset", "<init>", "(ILv/c0;Lv/h1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lv/q;", "V", "Lv/z1;", "converter", "Lv/g2;", PhoneLaunchActivity.TAG, "(Lv/z1;)Lv/g2;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIterations", "b", "Lv/c0;", "getAnimation", "()Lv/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/h1;", "getRepeatMode", "()Lv/h1;", "d", "J", "getInitialStartOffset-Rmkjzm4", "()J", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.i1 */
/* loaded from: classes.dex */
public final class C76912i1<T> implements InterfaceC76931n0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int iterations;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76887c0<T> animation;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC76908h1 repeatMode;

    /* renamed from: d, reason: from kotlin metadata */
    public final long initialStartOffset;

    public /* synthetic */ C76912i1(int i14, InterfaceC76887c0 interfaceC76887c0, EnumC76908h1 enumC76908h1, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, interfaceC76887c0, enumC76908h1, j14);
    }

    public boolean equals(Object other) {
        if (other instanceof C76912i1) {
            C76912i1 c76912i1 = (C76912i1) other;
            if (c76912i1.iterations == this.iterations && Intrinsics.m123810e(c76912i1.animation, this.animation) && c76912i1.repeatMode == this.repeatMode && C76948r1.m241091d(c76912i1.initialStartOffset, this.initialStartOffset)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.InterfaceC76910i
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public <V extends AbstractC76942q> InterfaceC76905g2<V> mo240896a(@NotNull InterfaceC76972z1<T, V> converter) {
        return new C76929m2(this.iterations, this.animation.mo240896a((InterfaceC76972z1) converter), this.repeatMode, this.initialStartOffset, null);
    }

    public int hashCode() {
        return (((((this.iterations * 31) + this.animation.hashCode()) * 31) + this.repeatMode.hashCode()) * 31) + C76948r1.m241092e(this.initialStartOffset);
    }

    public C76912i1(int i14, InterfaceC76887c0<T> interfaceC76887c0, EnumC76908h1 enumC76908h1, long j14) {
        this.iterations = i14;
        this.animation = interfaceC76887c0;
        this.repeatMode = enumC76908h1;
        this.initialStartOffset = j14;
    }
}
