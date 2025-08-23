package androidx.compose.foundation.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: WindowInsets.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/foundation/layout/w;", "Landroidx/compose/foundation/layout/y1;", "included", "excluded", "<init>", "(Landroidx/compose/foundation/layout/y1;Landroidx/compose/foundation/layout/y1;)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;Ll2/t;)I", "d", "(Ll2/d;)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/foundation/layout/y1;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.w */
/* loaded from: classes.dex */
public final class C2056w implements InterfaceC2064y1 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2064y1 included;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2064y1 excluded;

    public C2056w(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC2064y1 interfaceC2064y12) {
        this.included = interfaceC2064y1;
        this.excluded = interfaceC2064y12;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: a */
    public int mo7241a(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        return C41123b.m123969g(this.included.mo7241a(density, layoutDirection) - this.excluded.mo7241a(density, layoutDirection), 0);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: b */
    public int mo7242b(@NotNull InterfaceC42755d density) {
        return C41123b.m123969g(this.included.mo7242b(density) - this.excluded.mo7242b(density), 0);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: c */
    public int mo7243c(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        return C41123b.m123969g(this.included.mo7243c(density, layoutDirection) - this.excluded.mo7243c(density, layoutDirection), 0);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: d */
    public int mo7244d(@NotNull InterfaceC42755d density) {
        return C41123b.m123969g(this.included.mo7244d(density) - this.excluded.mo7244d(density), 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2056w)) {
            return false;
        }
        C2056w c2056w = (C2056w) other;
        return Intrinsics.m123810e(c2056w.included, this.included) && Intrinsics.m123810e(c2056w.excluded, this.excluded);
    }

    public int hashCode() {
        return (this.included.hashCode() * 31) + this.excluded.hashCode();
    }

    @NotNull
    public String toString() {
        return '(' + this.included + " - " + this.excluded + ')';
    }
}
