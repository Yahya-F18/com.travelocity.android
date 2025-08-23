package hb3;

import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: EGDSToolTip.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Lhb3/k;", "Landroidx/compose/ui/graphics/f2;", "", "cornerRadius", "arrowHeightInPx", "Lhb3/h;", "alignment", "<init>", "(FFLhb3/h;)V", "Ld1/m;", "size", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Landroidx/compose/ui/graphics/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;Ll2/d;)Landroidx/compose/ui/graphics/h1;", "F", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lhb3/h;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: hb3.k */
/* loaded from: classes7.dex */
public final class C31814k implements InterfaceC3172f2 {

    /* renamed from: a, reason: from kotlin metadata */
    public final float cornerRadius;

    /* renamed from: b, reason: from kotlin metadata */
    public final float arrowHeightInPx;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC31811h alignment;

    public C31814k(float f14, float f15, @NotNull EnumC31811h alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.cornerRadius = f14;
        this.arrowHeightInPx = f15;
        this.alignment = alignment;
    }

    @Override // androidx.compose.p019ui.graphics.InterfaceC3172f2
    @NotNull
    /* renamed from: a */
    public AbstractC3179h1 mo8675a(long size, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        return new AbstractC3179h1.a(C31807d.m94397j(size, this.cornerRadius, this.arrowHeightInPx, this.alignment));
    }
}
