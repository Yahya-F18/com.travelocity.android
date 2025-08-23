package com.expedia.bookings.sdui.dialog;

import android.content.res.Resources;
import android.graphics.Rect;
import com.expediagroup.egds.tokens.C18515R;
import j23.EnumC36065g;
import j23.InterfaceC36064f;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDialogSpacer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsDialogSpacer;", "Lj23/f;", "Landroid/content/res/Resources;", "resources", "<init>", "(Landroid/content/res/Resources;)V", "Landroid/graphics/Rect;", "outRect", "Lj23/g;", "componentViewType", "", "position", "itemCount", "previousViewType", "", "getItemOffsets", "(Landroid/graphics/Rect;Lj23/g;IILj23/g;)V", "spacingFour", "I", "spacingSix", "", "typesWithNoTopSpacing", "Ljava/util/Set;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsDialogSpacer implements InterfaceC36064f {
    public static final int $stable = 8;
    private final int spacingFour;
    private final int spacingSix;

    @NotNull
    private final Set<EnumC36065g> typesWithNoTopSpacing;

    public TripsDialogSpacer(@NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.spacingFour = resources.getDimensionPixelSize(C18515R.dimen.spacing__4x);
        this.spacingSix = resources.getDimensionPixelSize(C18515R.dimen.spacing__6x);
        this.typesWithNoTopSpacing = C41081x.m123634j(EnumC36065g.f138313f, EnumC36065g.f138325r);
    }

    @Override // j23.InterfaceC36064f
    public void getItemOffsets(@NotNull Rect outRect, @NotNull EnumC36065g componentViewType, int position, int itemCount, EnumC36065g previousViewType) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(componentViewType, "componentViewType");
        int i14 = this.typesWithNoTopSpacing.contains(componentViewType) ? 0 : previousViewType == EnumC36065g.f138313f ? this.spacingSix : this.spacingFour;
        int i15 = position == itemCount + (-1) ? this.spacingFour : 0;
        int i16 = this.spacingFour;
        outRect.set(i16, i14, i16, i15);
    }
}
