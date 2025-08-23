package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.C2110h0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: LazyGridMeasuredLineProvider.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\"\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010!\u001a\u00020\u0006H&¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006+"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/y;", "", "", "isVertical", "Landroidx/compose/foundation/lazy/grid/e0;", "slots", "", "gridItemsCount", "spaceBetweenLines", "Landroidx/compose/foundation/lazy/grid/w;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/h0;", "spanLayoutProvider", "<init>", "(ZLandroidx/compose/foundation/lazy/grid/e0;IILandroidx/compose/foundation/lazy/grid/w;Landroidx/compose/foundation/lazy/grid/h0;)V", "startSlot", "span", "Ll2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)J", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "(I)I", "lineIndex", "Landroidx/compose/foundation/lazy/grid/x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Landroidx/compose/foundation/lazy/grid/x;", "", "Landroidx/compose/foundation/lazy/grid/v;", "items", "", "Landroidx/compose/foundation/lazy/grid/c;", "spans", "mainAxisSpacing", "b", "(I[Landroidx/compose/foundation/lazy/grid/v;Ljava/util/List;I)Landroidx/compose/foundation/lazy/grid/x;", "Z", "Landroidx/compose/foundation/lazy/grid/e0;", "I", "e", "Landroidx/compose/foundation/lazy/grid/w;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/lazy/grid/h0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.y */
/* loaded from: classes.dex */
public abstract class AbstractC2129y {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2104e0 slots;

    /* renamed from: c, reason: from kotlin metadata */
    public final int gridItemsCount;

    /* renamed from: d, reason: from kotlin metadata */
    public final int spaceBetweenLines;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC2127w measuredItemProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C2110h0 spanLayoutProvider;

    public AbstractC2129y(boolean z14, @NotNull C2104e0 c2104e0, int i14, int i15, @NotNull AbstractC2127w abstractC2127w, @NotNull C2110h0 c2110h0) {
        this.isVertical = z14;
        this.slots = c2104e0;
        this.gridItemsCount = i14;
        this.spaceBetweenLines = i15;
        this.measuredItemProvider = abstractC2127w;
        this.spanLayoutProvider = c2110h0;
    }

    /* renamed from: a */
    public final long m7961a(int startSlot, int span) {
        int i14;
        if (span == 1) {
            i14 = this.slots.getSizes()[startSlot];
        } else {
            int i15 = (span + startSlot) - 1;
            i14 = (this.slots.getPositions()[i15] + this.slots.getSizes()[i15]) - this.slots.getPositions()[startSlot];
        }
        int iM123969g = C41123b.m123969g(i14, 0);
        return this.isVertical ? C42753b.INSTANCE.m134738e(iM123969g) : C42753b.INSTANCE.m134737d(iM123969g);
    }

    @NotNull
    /* renamed from: b */
    public abstract C2128x mo7907b(int index, @NotNull C2126v[] items, @NotNull List<C2099c> spans, int mainAxisSpacing);

    @NotNull
    /* renamed from: c */
    public final C2128x m7962c(int lineIndex) {
        C2110h0.c cVarM7857c = this.spanLayoutProvider.m7857c(lineIndex);
        int size = cVarM7857c.m7870b().size();
        int i14 = (size == 0 || cVarM7857c.getFirstItemIndex() + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        C2126v[] c2126vArr = new C2126v[size];
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            int iM7820d = C2099c.m7820d(cVarM7857c.m7870b().get(i16).getPackedValue());
            C2126v c2126vM7953d = this.measuredItemProvider.m7953d(cVarM7857c.getFirstItemIndex() + i16, m7961a(i15, iM7820d), i15, iM7820d, i14);
            i15 += iM7820d;
            Unit unit = Unit.f159932a;
            c2126vArr[i16] = c2126vM7953d;
        }
        return mo7907b(lineIndex, c2126vArr, cVarM7857c.m7870b(), i14);
    }

    /* renamed from: d */
    public final int m7963d(int index) {
        C2110h0 c2110h0 = this.spanLayoutProvider;
        return c2110h0.m7863i(index, c2110h0.getSlotsPerLine());
    }
}
