package androidx.compose.foundation;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OverscrollConfiguration.android.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/foundation/z0;", "", "Landroidx/compose/ui/graphics/Color;", "glowColor", "Landroidx/compose/foundation/layout/f1;", "drawPadding", "<init>", "(JLandroidx/compose/foundation/layout/f1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "b", "()J", "Landroidx/compose/foundation/layout/f1;", "()Landroidx/compose/foundation/layout/f1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.z0, reason: from toString */
/* loaded from: classes.dex */
public final class OverscrollConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long glowColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC2006f1 drawPadding;

    public /* synthetic */ OverscrollConfiguration(long j14, InterfaceC2006f1 interfaceC2006f1, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, interfaceC2006f1);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC2006f1 getDrawPadding() {
        return this.drawPadding;
    }

    /* renamed from: b, reason: from getter */
    public final long getGlowColor() {
        return this.glowColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(OverscrollConfiguration.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) other;
        return Color.m13122p(this.glowColor, overscrollConfiguration.glowColor) && Intrinsics.m123810e(this.drawPadding, overscrollConfiguration.drawPadding);
    }

    public int hashCode() {
        return (Color.m13128v(this.glowColor) * 31) + this.drawPadding.hashCode();
    }

    @NotNull
    public String toString() {
        return "OverscrollConfiguration(glowColor=" + ((Object) Color.m13129w(this.glowColor)) + ", drawPadding=" + this.drawPadding + ')';
    }

    public OverscrollConfiguration(long j14, InterfaceC2006f1 interfaceC2006f1) {
        this.glowColor = j14;
        this.drawPadding = interfaceC2006f1;
    }

    public /* synthetic */ OverscrollConfiguration(long j14, InterfaceC2006f1 interfaceC2006f1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? ColorKt.Color(4284900966L) : j14, (i14 & 2) != 0 ? C1998d1.m7340c(0.0f, 0.0f, 3, null) : interfaceC2006f1, null);
    }
}
