package androidx.compose.foundation.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: WindowInsets.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/foundation/layout/u1;", "Landroidx/compose/foundation/layout/y1;", "first", "second", "<init>", "(Landroidx/compose/foundation/layout/y1;Landroidx/compose/foundation/layout/y1;)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;Ll2/t;)I", "d", "(Ll2/d;)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/layout/y1;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.u1 */
/* loaded from: classes.dex */
public final class C2052u1 implements InterfaceC2064y1 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2064y1 first;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2064y1 second;

    public C2052u1(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC2064y1 interfaceC2064y12) {
        this.first = interfaceC2064y1;
        this.second = interfaceC2064y12;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: a */
    public int mo7241a(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        return Math.max(this.first.mo7241a(density, layoutDirection), this.second.mo7241a(density, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: b */
    public int mo7242b(@NotNull InterfaceC42755d density) {
        return Math.max(this.first.mo7242b(density), this.second.mo7242b(density));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: c */
    public int mo7243c(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        return Math.max(this.first.mo7243c(density, layoutDirection), this.second.mo7243c(density, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: d */
    public int mo7244d(@NotNull InterfaceC42755d density) {
        return Math.max(this.first.mo7244d(density), this.second.mo7244d(density));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2052u1)) {
            return false;
        }
        C2052u1 c2052u1 = (C2052u1) other;
        return Intrinsics.m123810e(c2052u1.first, this.first) && Intrinsics.m123810e(c2052u1.second, this.second);
    }

    public int hashCode() {
        return this.first.hashCode() + (this.second.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return '(' + this.first + " ∪ " + this.second + ')';
    }
}
