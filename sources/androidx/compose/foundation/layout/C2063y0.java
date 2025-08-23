package androidx.compose.foundation.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: WindowInsets.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\u00020\u00038\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b \u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, m122960d2 = {"Landroidx/compose/foundation/layout/y0;", "Landroidx/compose/foundation/layout/y1;", "insets", "Landroidx/compose/foundation/layout/d2;", "sides", "<init>", "(Landroidx/compose/foundation/layout/y1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;Ll2/t;)I", "d", "(Ll2/d;)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/layout/y1;", "getInsets", "()Landroidx/compose/foundation/layout/y1;", "I", "getSides-JoeWqyM", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.y0 */
/* loaded from: classes.dex */
public final class C2063y0 implements InterfaceC2064y1 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2064y1 insets;

    /* renamed from: c, reason: from kotlin metadata */
    public final int sides;

    public /* synthetic */ C2063y0(InterfaceC2064y1 interfaceC2064y1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2064y1, i14);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: a */
    public int mo7241a(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        if (C1999d2.m7361i(this.sides, layoutDirection == EnumC42771t.Ltr ? C1999d2.INSTANCE.m7367a() : C1999d2.INSTANCE.m7368b())) {
            return this.insets.mo7241a(density, layoutDirection);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: b */
    public int mo7242b(@NotNull InterfaceC42755d density) {
        if (C1999d2.m7361i(this.sides, C1999d2.INSTANCE.m7371e())) {
            return this.insets.mo7242b(density);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: c */
    public int mo7243c(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection) {
        if (C1999d2.m7361i(this.sides, layoutDirection == EnumC42771t.Ltr ? C1999d2.INSTANCE.m7369c() : C1999d2.INSTANCE.m7370d())) {
            return this.insets.mo7243c(density, layoutDirection);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2064y1
    /* renamed from: d */
    public int mo7244d(@NotNull InterfaceC42755d density) {
        if (C1999d2.m7361i(this.sides, C1999d2.INSTANCE.m7372f())) {
            return this.insets.mo7244d(density);
        }
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2063y0)) {
            return false;
        }
        C2063y0 c2063y0 = (C2063y0) other;
        return Intrinsics.m123810e(this.insets, c2063y0.insets) && C1999d2.m7360h(this.sides, c2063y0.sides);
    }

    public int hashCode() {
        return (this.insets.hashCode() * 31) + C1999d2.m7362j(this.sides);
    }

    @NotNull
    public String toString() {
        return '(' + this.insets + " only " + ((Object) C1999d2.m7364l(this.sides)) + ')';
    }

    public C2063y0(InterfaceC2064y1 interfaceC2064y1, int i14) {
        this.insets = interfaceC2064y1;
        this.sides = i14;
    }
}
