package androidx.compose.foundation.layout;

import androidx.collection.C1763l;
import androidx.compose.foundation.layout.AbstractC2001e0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: FlowLayoutBuildingBlocks.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0016 B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017JZ\u0010 \u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010#R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, m122960d2 = {"Landroidx/compose/foundation/layout/b0;", "", "", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/f0;", HeadingElement.JSON_PROPERTY_OVERFLOW, "Landroidx/compose/foundation/layout/c1;", "constraints", "maxLines", "mainAxisSpacing", "crossAxisSpacing", "<init>", "(ILandroidx/compose/foundation/layout/f0;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/layout/b0$b;", "wrapInfo", "", "hasNext", "lastContentLineIndex", "totalCrossAxisSize", "leftOverMainAxis", "nextIndexInLine", "Landroidx/compose/foundation/layout/b0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/b0$b;ZIIII)Landroidx/compose/foundation/layout/b0$a;", "nextItemHasNext", "Landroidx/collection/l;", "leftOver", "nextSize", "lineIndex", "currentLineCrossAxisSize", "isWrappingRound", "isEllipsisWrap", "b", "(ZIJLandroidx/collection/l;IIIZZ)Landroidx/compose/foundation/layout/b0$b;", "I", "Landroidx/compose/foundation/layout/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "d", "e", PhoneLaunchActivity.TAG, "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.b0 */
/* loaded from: classes.dex */
public final class C1989b0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int maxItemsInMainAxis;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FlowLayoutOverflowState overflow;

    /* renamed from: c, reason: from kotlin metadata */
    public final long constraints;

    /* renamed from: d, reason: from kotlin metadata */
    public final int maxLines;

    /* renamed from: e, reason: from kotlin metadata */
    public final int mainAxisSpacing;

    /* renamed from: f, reason: from kotlin metadata */
    public final int crossAxisSpacing;

    /* compiled from: FlowLayoutBuildingBlocks.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017\"\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/foundation/layout/b0$a;", "", "Landroidx/compose/ui/layout/j0;", "ellipsis", "Landroidx/compose/ui/layout/c1;", "placeable", "Landroidx/collection/l;", "ellipsisSize", "", "placeEllipsisOnLastContentLine", "<init>", "(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/c1;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/layout/j0;", "()Landroidx/compose/ui/layout/j0;", "b", "Landroidx/compose/ui/layout/c1;", "d", "()Landroidx/compose/ui/layout/c1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "()J", "Z", "()Z", "e", "(Z)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.b0$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3318j0 ellipsis;

        /* renamed from: b, reason: from kotlin metadata */
        public final AbstractC3298c1 placeable;

        /* renamed from: c, reason: from kotlin metadata */
        public final long ellipsisSize;

        /* renamed from: d, reason: from kotlin metadata */
        public boolean placeEllipsisOnLastContentLine;

        public /* synthetic */ a(InterfaceC3318j0 interfaceC3318j0, AbstractC3298c1 abstractC3298c1, long j14, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC3318j0, abstractC3298c1, j14, z14);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC3318j0 getEllipsis() {
            return this.ellipsis;
        }

        /* renamed from: b, reason: from getter */
        public final long getEllipsisSize() {
            return this.ellipsisSize;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getPlaceEllipsisOnLastContentLine() {
            return this.placeEllipsisOnLastContentLine;
        }

        /* renamed from: d, reason: from getter */
        public final AbstractC3298c1 getPlaceable() {
            return this.placeable;
        }

        /* renamed from: e */
        public final void m7276e(boolean z14) {
            this.placeEllipsisOnLastContentLine = z14;
        }

        public a(InterfaceC3318j0 interfaceC3318j0, AbstractC3298c1 abstractC3298c1, long j14, boolean z14) {
            this.ellipsis = interfaceC3318j0;
            this.placeable = abstractC3298c1;
            this.ellipsisSize = j14;
            this.placeEllipsisOnLastContentLine = z14;
        }

        public /* synthetic */ a(InterfaceC3318j0 interfaceC3318j0, AbstractC3298c1 abstractC3298c1, long j14, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC3318j0, abstractC3298c1, j14, (i14 & 8) != 0 ? true : z14, null);
        }
    }

    /* compiled from: FlowLayoutBuildingBlocks.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/layout/b0$b;", "", "", "isLastItemInLine", "isLastItemInContainer", "<init>", "(ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.b0$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean isLastItemInLine;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isLastItemInContainer;

        public b(boolean z14, boolean z15) {
            this.isLastItemInLine = z14;
            this.isLastItemInContainer = z15;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsLastItemInContainer() {
            return this.isLastItemInContainer;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsLastItemInLine() {
            return this.isLastItemInLine;
        }
    }

    public /* synthetic */ C1989b0(int i14, FlowLayoutOverflowState flowLayoutOverflowState, long j14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, flowLayoutOverflowState, j14, i15, i16, i17);
    }

    /* renamed from: a */
    public final a m7270a(@NotNull b wrapInfo, boolean hasNext, int lastContentLineIndex, int totalCrossAxisSize, int leftOverMainAxis, int nextIndexInLine) {
        a aVarM7398e;
        if (!wrapInfo.getIsLastItemInContainer() || (aVarM7398e = this.overflow.m7398e(hasNext, lastContentLineIndex, totalCrossAxisSize)) == null) {
            return null;
        }
        aVarM7398e.m7276e(lastContentLineIndex >= 0 && (nextIndexInLine == 0 || (leftOverMainAxis - C1763l.m6139e(aVarM7398e.getEllipsisSize()) >= 0 && nextIndexInLine < this.maxItemsInMainAxis)));
        return aVarM7398e;
    }

    @NotNull
    /* renamed from: b */
    public final b m7271b(boolean nextItemHasNext, int nextIndexInLine, long leftOver, C1763l nextSize, int lineIndex, int totalCrossAxisSize, int currentLineCrossAxisSize, boolean isWrappingRound, boolean isEllipsisWrap) {
        int i14 = totalCrossAxisSize + currentLineCrossAxisSize;
        if (nextSize == null) {
            return new b(true, true);
        }
        if (this.overflow.getType() != AbstractC2001e0.a.Visible && (lineIndex >= this.maxLines || C1763l.m6140f(leftOver) - C1763l.m6140f(nextSize.getPackedValue()) < 0)) {
            return new b(true, true);
        }
        if (nextIndexInLine != 0 && (nextIndexInLine >= this.maxItemsInMainAxis || C1763l.m6139e(leftOver) - C1763l.m6139e(nextSize.getPackedValue()) < 0)) {
            return isWrappingRound ? new b(true, true) : new b(true, m7271b(nextItemHasNext, 0, C1763l.m6136b(C42753b.m134727l(this.constraints), (C1763l.m6140f(leftOver) - this.crossAxisSpacing) - currentLineCrossAxisSize), C1763l.m6135a(C1763l.m6136b(C1763l.m6139e(nextSize.getPackedValue()) - this.mainAxisSpacing, C1763l.m6140f(nextSize.getPackedValue()))), lineIndex + 1, i14, 0, true, false).getIsLastItemInContainer());
        }
        int iMax = totalCrossAxisSize + Math.max(currentLineCrossAxisSize, C1763l.m6140f(nextSize.getPackedValue()));
        C1763l c1763lM7399f = isEllipsisWrap ? null : this.overflow.m7399f(nextItemHasNext, lineIndex, iMax);
        if (c1763lM7399f != null) {
            c1763lM7399f.getPackedValue();
            if (nextIndexInLine + 1 >= this.maxItemsInMainAxis || ((C1763l.m6139e(leftOver) - C1763l.m6139e(nextSize.getPackedValue())) - this.mainAxisSpacing) - C1763l.m6139e(c1763lM7399f.getPackedValue()) < 0) {
                if (isEllipsisWrap) {
                    return new b(true, true);
                }
                b bVarM7271b = m7271b(false, 0, C1763l.m6136b(C42753b.m134727l(this.constraints), (C1763l.m6140f(leftOver) - this.crossAxisSpacing) - Math.max(currentLineCrossAxisSize, C1763l.m6140f(nextSize.getPackedValue()))), c1763lM7399f, lineIndex + 1, iMax, 0, true, true);
                return new b(bVarM7271b.getIsLastItemInContainer(), bVarM7271b.getIsLastItemInContainer());
            }
        }
        return new b(false, false);
    }

    public C1989b0(int i14, FlowLayoutOverflowState flowLayoutOverflowState, long j14, int i15, int i16, int i17) {
        this.maxItemsInMainAxis = i14;
        this.overflow = flowLayoutOverflowState;
        this.constraints = j14;
        this.maxLines = i15;
        this.mainAxisSpacing = i16;
        this.crossAxisSpacing = i17;
    }
}
