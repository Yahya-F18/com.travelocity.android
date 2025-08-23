package com.expedia.flights.results.recyclerView;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.C4703i;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.flights.shared.FlightsResultsViewTypes;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsResultsDividerItemDecoration.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001aH\u0007¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/FlightsResultsDividerItemDecoration;", "Landroidx/recyclerview/widget/i;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "Landroid/graphics/Canvas;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "canvas", "child", "drawDividerForChild", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "", "", "viewTypeList", "position", "", "shouldAddDivider", "(Ljava/util/List;I)Z", "viewType", "isStandardOrBargainOffer", "(I)Z", "Landroid/content/Context;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultsDividerItemDecoration extends C4703i {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsDividerItemDecoration(@NotNull Context context) {
        super(context, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void drawDividerForChild(@NotNull Canvas canvas, @NotNull RecyclerView parent, @NotNull View child) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        Rect rect = new Rect();
        parent.getDecoratedBoundsWithMargins(child, rect);
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__6x);
        int paddingLeft = parent.getPaddingLeft() + dimensionPixelSize;
        int width = (parent.getWidth() - parent.getPaddingRight()) - dimensionPixelSize;
        int translationY = rect.bottom + ((int) child.getTranslationY());
        drawable.setBounds(paddingLeft, translationY - drawable.getIntrinsicHeight(), width, translationY);
        drawable.draw(canvas);
    }

    @Override // androidx.recyclerview.widget.C4703i, androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.C4659a0 state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.AbstractC4670h adapter = parent.getAdapter();
        FlightsResultsAdapter flightsResultsAdapter = adapter instanceof FlightsResultsAdapter ? (FlightsResultsAdapter) adapter : null;
        if (childAdapterPosition == -1 || getDrawable() == null || flightsResultsAdapter == null) {
            outRect.setEmpty();
        } else if (shouldAddDivider(flightsResultsAdapter.getFlightsResultsAdapterManager().getDataViewTypeList(), childAdapterPosition)) {
            super.getItemOffsets(outRect, view, parent, state);
        } else {
            outRect.setEmpty();
        }
    }

    public final boolean isStandardOrBargainOffer(int viewType) {
        return viewType == FlightsResultsViewTypes.ResultListing.ordinal() || viewType == FlightsResultsViewTypes.BargainFare.ordinal();
    }

    @Override // androidx.recyclerview.widget.C4703i, androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void onDraw(@NotNull Canvas c14, @NotNull RecyclerView parent, @NotNull RecyclerView.C4659a0 state) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (getDrawable() == null || parent.getLayoutManager() == null) {
            return;
        }
        RecyclerView.AbstractC4670h adapter = parent.getAdapter();
        FlightsResultsAdapter flightsResultsAdapter = adapter instanceof FlightsResultsAdapter ? (FlightsResultsAdapter) adapter : null;
        if (flightsResultsAdapter == null) {
            return;
        }
        int childCount = parent.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = parent.getChildAt(i14);
            int childAdapterPosition = parent.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1 && shouldAddDivider(flightsResultsAdapter.getFlightsResultsAdapterManager().getDataViewTypeList(), childAdapterPosition)) {
                Intrinsics.m123812g(childAt);
                drawDividerForChild(c14, parent, childAt);
            }
        }
    }

    public final boolean shouldAddDivider(@NotNull List<Integer> viewTypeList, int position) {
        Intrinsics.checkNotNullParameter(viewTypeList, "viewTypeList");
        if (position >= viewTypeList.size()) {
            return false;
        }
        int iIntValue = viewTypeList.get(position).intValue();
        Integer num = (Integer) CollectionsKt.m123365x0(viewTypeList, position + 1);
        if (num != null) {
            int iIntValue2 = num.intValue();
            if (isStandardOrBargainOffer(iIntValue) && isStandardOrBargainOffer(iIntValue2)) {
                return true;
            }
        }
        return false;
    }
}
