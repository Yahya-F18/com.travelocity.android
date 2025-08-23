package com.expedia.bookings.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.data.SuggestionResultType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpaceDecoration.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J`\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u000eJ\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010,R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/utils/SpaceDecoration;", "Landroidx/recyclerview/widget/RecyclerView$o;", "", "start", "top", "end", "bottom", "firstItemStart", "firstItemTop", "lastItemEnd", "lastItemBottom", "<init>", "(IIIIIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "copy", "(IIIIIIII)Lcom/expedia/bookings/utils/SpaceDecoration;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SpaceDecoration extends RecyclerView.AbstractC4677o {
    private final int bottom;
    private final int end;
    private final int firstItemStart;
    private final int firstItemTop;
    private final int lastItemBottom;
    private final int lastItemEnd;
    private final int start;
    private final int top;

    public SpaceDecoration() {
        this(0, 0, 0, 0, 0, 0, 0, 0, SuggestionResultType.REGION, null);
    }

    /* renamed from: component1, reason: from getter */
    private final int getStart() {
        return this.start;
    }

    /* renamed from: component2, reason: from getter */
    private final int getTop() {
        return this.top;
    }

    /* renamed from: component3, reason: from getter */
    private final int getEnd() {
        return this.end;
    }

    /* renamed from: component4, reason: from getter */
    private final int getBottom() {
        return this.bottom;
    }

    /* renamed from: component5, reason: from getter */
    private final int getFirstItemStart() {
        return this.firstItemStart;
    }

    /* renamed from: component6, reason: from getter */
    private final int getFirstItemTop() {
        return this.firstItemTop;
    }

    /* renamed from: component7, reason: from getter */
    private final int getLastItemEnd() {
        return this.lastItemEnd;
    }

    /* renamed from: component8, reason: from getter */
    private final int getLastItemBottom() {
        return this.lastItemBottom;
    }

    public static /* synthetic */ SpaceDecoration copy$default(SpaceDecoration spaceDecoration, int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, int i26, Object obj) {
        if ((i26 & 1) != 0) {
            i14 = spaceDecoration.start;
        }
        if ((i26 & 2) != 0) {
            i15 = spaceDecoration.top;
        }
        if ((i26 & 4) != 0) {
            i16 = spaceDecoration.end;
        }
        if ((i26 & 8) != 0) {
            i17 = spaceDecoration.bottom;
        }
        if ((i26 & 16) != 0) {
            i18 = spaceDecoration.firstItemStart;
        }
        if ((i26 & 32) != 0) {
            i19 = spaceDecoration.firstItemTop;
        }
        if ((i26 & 64) != 0) {
            i24 = spaceDecoration.lastItemEnd;
        }
        if ((i26 & 128) != 0) {
            i25 = spaceDecoration.lastItemBottom;
        }
        int i27 = i24;
        int i28 = i25;
        int i29 = i18;
        int i34 = i19;
        return spaceDecoration.copy(i14, i15, i16, i17, i29, i34, i27, i28);
    }

    @NotNull
    public final SpaceDecoration copy(int start, int top, int end, int bottom, int firstItemStart, int firstItemTop, int lastItemEnd, int lastItemBottom) {
        return new SpaceDecoration(start, top, end, bottom, firstItemStart, firstItemTop, lastItemEnd, lastItemBottom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpaceDecoration)) {
            return false;
        }
        SpaceDecoration spaceDecoration = (SpaceDecoration) other;
        return this.start == spaceDecoration.start && this.top == spaceDecoration.top && this.end == spaceDecoration.end && this.bottom == spaceDecoration.bottom && this.firstItemStart == spaceDecoration.firstItemStart && this.firstItemTop == spaceDecoration.firstItemTop && this.lastItemEnd == spaceDecoration.lastItemEnd && this.lastItemBottom == spaceDecoration.lastItemBottom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.C4659a0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.AbstractC4670h adapter = parent.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        Pair pairM122991a = childAdapterPosition == 0 ? TuplesKt.m122991a(Integer.valueOf(this.firstItemStart), Integer.valueOf(this.firstItemTop)) : TuplesKt.m122991a(Integer.valueOf(this.start), Integer.valueOf(this.top));
        int iIntValue = ((Number) pairM122991a.m122967a()).intValue();
        int iIntValue2 = ((Number) pairM122991a.m122968b()).intValue();
        Pair pairM122991a2 = childAdapterPosition == itemCount + (-1) ? TuplesKt.m122991a(Integer.valueOf(this.lastItemEnd), Integer.valueOf(this.lastItemBottom)) : TuplesKt.m122991a(Integer.valueOf(this.end), Integer.valueOf(this.bottom));
        outRect.set(iIntValue, iIntValue2, ((Number) pairM122991a2.m122967a()).intValue(), ((Number) pairM122991a2.m122968b()).intValue());
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.end)) * 31) + Integer.hashCode(this.bottom)) * 31) + Integer.hashCode(this.firstItemStart)) * 31) + Integer.hashCode(this.firstItemTop)) * 31) + Integer.hashCode(this.lastItemEnd)) * 31) + Integer.hashCode(this.lastItemBottom);
    }

    @NotNull
    public String toString() {
        return "SpaceDecoration(start=" + this.start + ", top=" + this.top + ", end=" + this.end + ", bottom=" + this.bottom + ", firstItemStart=" + this.firstItemStart + ", firstItemTop=" + this.firstItemTop + ", lastItemEnd=" + this.lastItemEnd + ", lastItemBottom=" + this.lastItemBottom + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SpaceDecoration(int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, int i26, DefaultConstructorMarker defaultConstructorMarker) {
        i14 = (i26 & 1) != 0 ? 0 : i14;
        i15 = (i26 & 2) != 0 ? 0 : i15;
        i16 = (i26 & 4) != 0 ? 0 : i16;
        i17 = (i26 & 8) != 0 ? 0 : i17;
        this(i14, i15, i16, i17, (i26 & 16) != 0 ? i14 : i18, (i26 & 32) != 0 ? i15 : i19, (i26 & 64) != 0 ? i16 : i24, (i26 & 128) != 0 ? i17 : i25);
    }

    public SpaceDecoration(int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25) {
        this.start = i14;
        this.top = i15;
        this.end = i16;
        this.bottom = i17;
        this.firstItemStart = i18;
        this.firstItemTop = i19;
        this.lastItemEnd = i24;
        this.lastItemBottom = i25;
    }
}
