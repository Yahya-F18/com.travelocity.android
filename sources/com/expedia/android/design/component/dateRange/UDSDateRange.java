package com.expedia.android.design.component.dateRange;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C4707m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSScrim;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDateRange.kt */
@Metadata(m122959d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b*\u0001+\u0018\u0000 D2\u00020\u0001:\u0002DEB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010!\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R.\u0010&\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u00010\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\fR\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001b\u001a\u0004\b0\u00101R(\u00108\u001a\u0004\u0018\u0001032\b\u0010%\u001a\u0004\u0018\u0001038F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010:\u001a\u0002092\u0006\u0010%\u001a\u0002098F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010C\u001a\u0004\u0018\u00010>2\b\u0010%\u001a\u0004\u0018\u00010>8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006F"}, m122960d2 = {"Lcom/expedia/android/design/component/dateRange/UDSDateRange;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;", "it", "", "resetAdapter", "(Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;)V", "", "getLeftScrimAlpha", "()F", "getRightScrimAlpha", "", "getItemCount", "()I", "setupScroller", "()V", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "Lcom/expedia/android/design/component/UDSScrim;", "leftScrim$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLeftScrim", "()Lcom/expedia/android/design/component/UDSScrim;", "leftScrim", "rightScrim$delegate", "getRightScrim", "rightScrim", "Lcom/expedia/android/design/component/dateRange/UDSDateRange$CenterSmoothScroller;", "smoothScroller", "Lcom/expedia/android/design/component/dateRange/UDSDateRange$CenterSmoothScroller;", "value", "viewModel", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;", "getViewModel", "()Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;", "setViewModel", "com/expedia/android/design/component/dateRange/UDSDateRange$scrollListener$1", "scrollListener", "Lcom/expedia/android/design/component/dateRange/UDSDateRange$scrollListener$1;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeAdapter;", "getAdapter", "()Lcom/expedia/android/design/component/dateRange/UDSDateRangeAdapter;", "setAdapter", "(Lcom/expedia/android/design/component/dateRange/UDSDateRangeAdapter;)V", "adapter", "", "isLoading", "()Z", "setLoading", "(Z)V", "Landroidx/recyclerview/widget/RecyclerView$p;", "getLayoutManager", "()Landroidx/recyclerview/widget/RecyclerView$p;", "setLayoutManager", "(Landroidx/recyclerview/widget/RecyclerView$p;)V", "layoutManager", "Companion", "CenterSmoothScroller", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSDateRange extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSDateRange.class, "leftScrim", "getLeftScrim()Lcom/expedia/android/design/component/UDSScrim;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSDateRange.class, "rightScrim", "getRightScrim()Lcom/expedia/android/design/component/UDSScrim;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSDateRange.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0))};

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final float GONE_ALPHA = 0.0f;

    @Deprecated
    public static final float MILLISECONDS_PER_INCH_OF_SCROLL = 350.0f;

    @Deprecated
    public static final float VISIBLE_ALPHA = 1.0f;
    private final AttributeSet attrs;

    /* renamed from: leftScrim$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftScrim;

    /* renamed from: recyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recyclerView;

    /* renamed from: rightScrim$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightScrim;

    @NotNull
    private final UDSDateRange$scrollListener$1 scrollListener;
    private CenterSmoothScroller smoothScroller;
    private UDSDateRangeViewModel viewModel;

    /* compiled from: UDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/design/component/dateRange/UDSDateRange$CenterSmoothScroller;", "Landroidx/recyclerview/widget/m;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "viewStart", "viewEnd", "boxStart", "boxEnd", "snapPreference", "calculateDtToFit", "(IIIII)I", "Landroid/util/DisplayMetrics;", "displayMetrics", "", "calculateSpeedPerPixel", "(Landroid/util/DisplayMetrics;)F", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CenterSmoothScroller extends C4707m {
        public CenterSmoothScroller(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C4707m
        public int calculateDtToFit(int viewStart, int viewEnd, int boxStart, int boxEnd, int snapPreference) {
            return (boxStart + ((boxEnd - boxStart) / 2)) - (viewStart + ((viewEnd - viewStart) / 2));
        }

        @Override // androidx.recyclerview.widget.C4707m
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return displayMetrics != null ? 350.0f / displayMetrics.densityDpi : super.calculateSpeedPerPixel(displayMetrics);
        }
    }

    /* compiled from: UDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/design/component/dateRange/UDSDateRange$Companion;", "", "<init>", "()V", "VISIBLE_ALPHA", "", "GONE_ALPHA", "MILLISECONDS_PER_INCH_OF_SCROLL", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.recyclerview.widget.RecyclerView$u, com.expedia.android.design.component.dateRange.UDSDateRange$scrollListener$1] */
    public UDSDateRange(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.leftScrim = KotterKnifeKt.bindView(this, C9671R.id.uds_date_range_left_scrim);
        this.rightScrim = KotterKnifeKt.bindView(this, C9671R.id.uds_date_range_right_scrim);
        ?? r34 = new RecyclerView.AbstractC4683u() { // from class: com.expedia.android.design.component.dateRange.UDSDateRange$scrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
            public void onScrolled(RecyclerView recyclerView, int dx4, int dy3) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx4, dy3);
                this.this$0.getLeftScrim().setAlpha(this.this$0.getLeftScrimAlpha());
                this.this$0.getRightScrim().setAlpha(this.this$0.getRightScrimAlpha());
            }
        };
        this.scrollListener = r34;
        this.recyclerView = KotterKnifeKt.bindView(this, C9671R.id.uds_date_range_recycler_view);
        View.inflate(context, C9671R.layout.uds_date_range, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(0);
        setLayoutManager(linearLayoutManager);
        getRecyclerView().addOnScrollListener(r34);
    }

    private final int getItemCount() {
        RecyclerView.AbstractC4670h adapter = getRecyclerView().getAdapter();
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSScrim getLeftScrim() {
        return (UDSScrim) this.leftScrim.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getLeftScrimAlpha() {
        RecyclerView.AbstractC4678p layoutManager = getRecyclerView().getLayoutManager();
        Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        return (((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() == 0 && getRecyclerView().getChildAt(0).getX() * ((float) (-1)) <= 0.0f) ? 0.0f : 1.0f;
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSScrim getRightScrim() {
        return (UDSScrim) this.rightScrim.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getRightScrimAlpha() {
        int itemCount = getItemCount() - 1;
        RecyclerView.AbstractC4678p layoutManager = getRecyclerView().getLayoutManager();
        Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() != itemCount) {
            return 1.0f;
        }
        RecyclerView.AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition = getRecyclerView().findViewHolderForAdapterPosition(itemCount);
        Intrinsics.m123812g(abstractC4667e0FindViewHolderForAdapterPosition);
        View itemView = abstractC4667e0FindViewHolderForAdapterPosition.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return ((float) (itemView.getRight() - getRecyclerView().getWidth())) > 0.0f ? 1.0f : 0.0f;
    }

    private final void resetAdapter(UDSDateRangeViewModel it) {
        setAdapter(new UDSDateRangeAdapter(it));
    }

    private final void setAdapter(UDSDateRangeAdapter uDSDateRangeAdapter) {
        getRecyclerView().setAdapter(uDSDateRangeAdapter);
    }

    private final void setupScroller() {
        Integer selectedCellPosition;
        this.smoothScroller = new CenterSmoothScroller(getContext());
        UDSDateRangeViewModel uDSDateRangeViewModel = this.viewModel;
        if (uDSDateRangeViewModel == null || (selectedCellPosition = uDSDateRangeViewModel.getSelectedCellPosition()) == null) {
            return;
        }
        int iIntValue = selectedCellPosition.intValue();
        CenterSmoothScroller centerSmoothScroller = this.smoothScroller;
        CenterSmoothScroller centerSmoothScroller2 = null;
        if (centerSmoothScroller == null) {
            Intrinsics.m123828w("smoothScroller");
            centerSmoothScroller = null;
        }
        centerSmoothScroller.setTargetPosition(iIntValue);
        RecyclerView.AbstractC4678p layoutManager = getRecyclerView().getLayoutManager();
        Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        CenterSmoothScroller centerSmoothScroller3 = this.smoothScroller;
        if (centerSmoothScroller3 == null) {
            Intrinsics.m123828w("smoothScroller");
        } else {
            centerSmoothScroller2 = centerSmoothScroller3;
        }
        linearLayoutManager.startSmoothScroll(centerSmoothScroller2);
    }

    public final UDSDateRangeAdapter getAdapter() {
        return (UDSDateRangeAdapter) getRecyclerView().getAdapter();
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final RecyclerView.AbstractC4678p getLayoutManager() {
        return getRecyclerView().getLayoutManager();
    }

    public final UDSDateRangeViewModel getViewModel() {
        return this.viewModel;
    }

    public final boolean isLoading() {
        return this.viewModel instanceof UDSDateRangeLoadingViewModel;
    }

    public final void setLayoutManager(RecyclerView.AbstractC4678p abstractC4678p) {
        if (!(abstractC4678p instanceof LinearLayoutManager)) {
            throw new IllegalStateException("LayoutManager not of type LinearLayoutManager");
        }
        if (((LinearLayoutManager) abstractC4678p).getOrientation() != 0) {
            throw new IllegalStateException("LayoutManager.orientation is not HORIZONTAL");
        }
        getRecyclerView().setLayoutManager(abstractC4678p);
    }

    public final void setLoading(boolean z14) {
        setViewModel(z14 ? new UDSDateRangeLoadingViewModel() : null);
    }

    public final void setViewModel(UDSDateRangeViewModel uDSDateRangeViewModel) {
        this.viewModel = uDSDateRangeViewModel;
        if (uDSDateRangeViewModel != null) {
            if (getAdapter() == null) {
                resetAdapter(uDSDateRangeViewModel);
            } else {
                UDSDateRangeAdapter adapter = getAdapter();
                Intrinsics.m123813h(adapter, "null cannot be cast to non-null type com.expedia.android.design.component.dateRange.UDSDateRangeAdapter");
                adapter.updateViewModel(uDSDateRangeViewModel);
            }
            if (!isLoading()) {
                setupScroller();
                return;
            }
            RecyclerView.AbstractC4678p layoutManager = getRecyclerView().getLayoutManager();
            Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            ((LinearLayoutManager) layoutManager).scrollToPosition(uDSDateRangeViewModel.getCount() / 2);
        }
    }
}
