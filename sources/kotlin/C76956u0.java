package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f\"\b\b\u0001\u0010\f*\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\b\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, m122960d2 = {"Lv/u0;", "T", "Lv/i;", "Lv/c0;", DialogElement.JSON_PROPERTY_ANIMATION, "Lv/h1;", "repeatMode", "Lv/r1;", "initialStartOffset", "<init>", "(Lv/c0;Lv/h1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lv/q;", "V", "Lv/z1;", "converter", "Lv/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/z1;)Lv/c2;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lv/c0;", "getAnimation", "()Lv/c0;", "b", "Lv/h1;", "getRepeatMode", "()Lv/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "getInitialStartOffset-Rmkjzm4", "()J", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.u0 */
/* loaded from: classes.dex */
public final class C76956u0<T> implements InterfaceC76910i<T> {

    /* renamed from: d */
    public static final int f312377d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76887c0<T> animation;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC76908h1 repeatMode;

    /* renamed from: c, reason: from kotlin metadata */
    public final long initialStartOffset;

    public /* synthetic */ C76956u0(InterfaceC76887c0 interfaceC76887c0, EnumC76908h1 enumC76908h1, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC76887c0, enumC76908h1, j14);
    }

    @Override // kotlin.InterfaceC76910i
    @NotNull
    /* renamed from: a */
    public <V extends AbstractC76942q> InterfaceC76889c2<V> mo240896a(@NotNull InterfaceC76972z1<T, V> converter) {
        return new C76917j2(this.animation.mo240896a((InterfaceC76972z1) converter), this.repeatMode, this.initialStartOffset, null);
    }

    public boolean equals(Object other) {
        if (other instanceof C76956u0) {
            C76956u0 c76956u0 = (C76956u0) other;
            if (Intrinsics.m123810e(c76956u0.animation, this.animation) && c76956u0.repeatMode == this.repeatMode && C76948r1.m241091d(c76956u0.initialStartOffset, this.initialStartOffset)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.animation.hashCode() * 31) + this.repeatMode.hashCode()) * 31) + C76948r1.m241092e(this.initialStartOffset);
    }

    public C76956u0(InterfaceC76887c0<T> interfaceC76887c0, EnumC76908h1 enumC76908h1, long j14) {
        this.animation = interfaceC76887c0;
        this.repeatMode = enumC76908h1;
        this.initialStartOffset = j14;
    }
}
