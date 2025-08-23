package androidx.compose.foundation.lazy.grid;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyGridMeasuredLine.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b \u0010\u001a¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/x;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Landroidx/compose/foundation/lazy/grid/v;", "items", "Landroidx/compose/foundation/lazy/grid/e0;", "slots", "", "Landroidx/compose/foundation/lazy/grid/c;", "spans", "", "isVertical", "mainAxisSpacing", "<init>", "(I[Landroidx/compose/foundation/lazy/grid/v;Landroidx/compose/foundation/lazy/grid/e0;Ljava/util/List;ZI)V", "e", "()Z", "offset", "layoutWidth", "layoutHeight", PhoneLaunchActivity.TAG, "(III)[Landroidx/compose/foundation/lazy/grid/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "b", "[Landroidx/compose/foundation/lazy/grid/v;", "()[Landroidx/compose/foundation/lazy/grid/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/lazy/grid/e0;", "d", "Ljava/util/List;", "Z", "g", "mainAxisSize", "h", "mainAxisSizeWithSpacings", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.x */
/* loaded from: classes.dex */
public final class C2128x {

    /* renamed from: a, reason: from kotlin metadata */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2126v[] items;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2104e0 slots;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<C2099c> spans;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: f, reason: from kotlin metadata */
    public final int mainAxisSpacing;

    /* renamed from: g, reason: from kotlin metadata */
    public final int mainAxisSize;

    /* renamed from: h, reason: from kotlin metadata */
    public final int mainAxisSizeWithSpacings;

    public C2128x(int i14, @NotNull C2126v[] c2126vArr, @NotNull C2104e0 c2104e0, @NotNull List<C2099c> list, boolean z14, int i15) {
        this.index = i14;
        this.items = c2126vArr;
        this.slots = c2104e0;
        this.spans = list;
        this.isVertical = z14;
        this.mainAxisSpacing = i15;
        int iMax = 0;
        for (C2126v c2126v : c2126vArr) {
            iMax = Math.max(iMax, c2126v.getMainAxisSize());
        }
        this.mainAxisSize = iMax;
        this.mainAxisSizeWithSpacings = C41123b.m123969g(iMax + this.mainAxisSpacing, 0);
    }

    /* renamed from: a, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C2126v[] getItems() {
        return this.items;
    }

    /* renamed from: c, reason: from getter */
    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    /* renamed from: d, reason: from getter */
    public final int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    /* renamed from: e */
    public final boolean m7959e() {
        return this.items.length == 0;
    }

    @NotNull
    /* renamed from: f */
    public final C2126v[] m7960f(int offset, int layoutWidth, int layoutHeight) {
        int i14;
        int i15;
        int i16;
        int i17;
        C2126v[] c2126vArr = this.items;
        int length = c2126vArr.length;
        int i18 = 0;
        int i19 = 0;
        int i24 = 0;
        while (i18 < length) {
            C2126v c2126v = c2126vArr[i18];
            int i25 = i19 + 1;
            int iM7820d = C2099c.m7820d(this.spans.get(i19).getPackedValue());
            int i26 = this.slots.getPositions()[i24];
            boolean z14 = this.isVertical;
            int i27 = z14 ? this.index : i24;
            if (z14) {
                i14 = i24;
                i17 = offset;
                i15 = layoutWidth;
                i16 = layoutHeight;
            } else {
                i14 = this.index;
                i15 = layoutWidth;
                i16 = layoutHeight;
                i17 = offset;
            }
            c2126v.m7949u(i17, i26, i15, i16, i27, i14);
            Unit unit = Unit.f159932a;
            i24 += iM7820d;
            i18++;
            i19 = i25;
        }
        return this.items;
    }
}
