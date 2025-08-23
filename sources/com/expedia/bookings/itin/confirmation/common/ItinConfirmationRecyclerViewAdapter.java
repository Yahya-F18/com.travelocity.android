package com.expedia.bookings.itin.confirmation.common;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationRecyclerViewAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "viewModel", "<init>", "(Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "getItemCount", "()I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "onViewRecycled", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "ItinConfirmationRecyclerViewHolder", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationRecyclerViewAdapter extends RecyclerView.AbstractC4670h<RecyclerView.AbstractC4667e0> {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationRecyclerViewAdapterViewModel viewModel;

    /* compiled from: ItinConfirmationRecyclerViewAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapter$ItinConfirmationRecyclerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ItinConfirmationRecyclerViewHolder extends RecyclerView.AbstractC4667e0 {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItinConfirmationRecyclerViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    public ItinConfirmationRecyclerViewAdapter(@NotNull ItinConfirmationRecyclerViewAdapterViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        viewModel.setNotifyAdapterOfChange(new Function0() { // from class: com.expedia.bookings.itin.confirmation.common.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItinConfirmationRecyclerViewAdapter._init_$lambda$0(this.f48517d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ItinConfirmationRecyclerViewAdapter itinConfirmationRecyclerViewAdapter) {
        itinConfirmationRecyclerViewAdapter.notifyDataSetChanged();
        return Unit.f159932a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.viewModel.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return this.viewModel.getDelegateForItem(this.viewModel.getItemAt(position)).getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = holder.getItemViewType();
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.viewModel.getDelegateForViewType(itemViewType).bindView(itemView, this.viewModel.getItemAt(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ItinConfirmationRecyclerViewHolder(this.viewModel.getDelegateForViewType(viewType).createView(parent));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onViewRecycled(@NotNull RecyclerView.AbstractC4667e0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        if (view instanceof ComposeView) {
            Intrinsics.m123813h(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
            ((ComposeView) view).disposeComposition();
        }
        super.onViewRecycled(holder);
    }
}
