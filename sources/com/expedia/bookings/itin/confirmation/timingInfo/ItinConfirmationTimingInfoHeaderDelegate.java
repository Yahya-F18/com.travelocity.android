package com.expedia.bookings.itin.confirmation.timingInfo;

import android.view.View;
import android.view.ViewGroup;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewItemType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationTimingInfoHeaderDelegate.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoHeaderDelegate;", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "viewType", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewItemType;)V", "getViewType", "", "isItemForView", "", "item", "", "createView", "Landroid/view/View;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "bindView", "", "view", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationTimingInfoHeaderDelegate implements IViewAdapterDelegate {
    public static final int $stable = 0;

    @NotNull
    private final ItinConfirmationRecyclerViewItemType viewType;

    public ItinConfirmationTimingInfoHeaderDelegate(@NotNull ItinConfirmationRecyclerViewItemType viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.viewType = viewType;
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    public void bindView(@NotNull View view, @NotNull Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        ItinConfirmationTimingInfoHeaderViewModel itinConfirmationTimingInfoHeaderViewModel = (ItinConfirmationTimingInfoHeaderViewModel) item;
        ((ItinConfirmationTimingInfoHeaderView) view).setViewModel(itinConfirmationTimingInfoHeaderViewModel);
        itinConfirmationTimingInfoHeaderViewModel.bindView();
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate
    @NotNull
    public View createView(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = C10637Ui.inflate(C9867R.layout.itin_confirmation_timing_header_view, parent, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoHeaderView");
        return (ItinConfirmationTimingInfoHeaderView) viewInflate;
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.RecyclerViewAdapterDelegate
    public int getViewType() {
        return this.viewType.getValue();
    }

    @Override // com.expedia.bookings.itin.common.recyclerview.RecyclerViewAdapterDelegate
    public boolean isItemForView(@NotNull Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item instanceof ItinConfirmationTimingInfoHeaderViewModel;
    }
}
