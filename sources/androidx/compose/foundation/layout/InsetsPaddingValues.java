package androidx.compose.foundation.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: WindowInsets.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0010\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m122960d2 = {"Landroidx/compose/foundation/layout/o0;", "Landroidx/compose/foundation/layout/f1;", "Landroidx/compose/foundation/layout/y1;", "insets", "Ll2/d;", "density", "<init>", "(Landroidx/compose/foundation/layout/y1;Ll2/d;)V", "Ll2/t;", "layoutDirection", "Ll2/h;", "b", "(Ll2/t;)F", "d", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/layout/y1;", "getInsets", "()Landroidx/compose/foundation/layout/y1;", "Ll2/d;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.o0, reason: from toString */
/* loaded from: classes.dex */
public final class InsetsPaddingValues implements InterfaceC2006f1 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC2064y1 insets;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC42755d density;

    public InsetsPaddingValues(@NotNull InterfaceC2064y1 interfaceC2064y1, @NotNull InterfaceC42755d interfaceC42755d) {
        this.insets = interfaceC2064y1;
        this.density = interfaceC42755d;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2006f1
    /* renamed from: a */
    public float getBottom() {
        InterfaceC42755d interfaceC42755d = this.density;
        return interfaceC42755d.mo6764w(this.insets.mo7242b(interfaceC42755d));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2006f1
    /* renamed from: b */
    public float mo7410b(@NotNull EnumC42771t layoutDirection) {
        InterfaceC42755d interfaceC42755d = this.density;
        return interfaceC42755d.mo6764w(this.insets.mo7241a(interfaceC42755d, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2006f1
    /* renamed from: c */
    public float mo7411c(@NotNull EnumC42771t layoutDirection) {
        InterfaceC42755d interfaceC42755d = this.density;
        return interfaceC42755d.mo6764w(this.insets.mo7243c(interfaceC42755d, layoutDirection));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2006f1
    /* renamed from: d */
    public float getTop() {
        InterfaceC42755d interfaceC42755d = this.density;
        return interfaceC42755d.mo6764w(this.insets.mo7244d(interfaceC42755d));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsetsPaddingValues)) {
            return false;
        }
        InsetsPaddingValues insetsPaddingValues = (InsetsPaddingValues) other;
        return Intrinsics.m123810e(this.insets, insetsPaddingValues.insets) && Intrinsics.m123810e(this.density, insetsPaddingValues.density);
    }

    public int hashCode() {
        return (this.insets.hashCode() * 31) + this.density.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsetsPaddingValues(insets=" + this.insets + ", density=" + this.density + ')';
    }
}
