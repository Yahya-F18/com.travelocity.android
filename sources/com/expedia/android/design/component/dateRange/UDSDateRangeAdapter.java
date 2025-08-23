package com.expedia.android.design.component.dateRange;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDateRangeAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/android/design/component/dateRange/UDSDateRangeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeCardViewHolder;", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;", "viewModel", "<init>", "(Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;)V", "", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/expedia/android/design/component/dateRange/UDSDateRangeCardViewHolder;I)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/android/design/component/dateRange/UDSDateRangeCardViewHolder;", "updateViewModel", "onViewAttachedToWindow", "(Lcom/expedia/android/design/component/dateRange/UDSDateRangeCardViewHolder;)V", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSDateRangeAdapter extends RecyclerView.AbstractC4670h<UDSDateRangeCardViewHolder> {

    @NotNull
    private UDSDateRangeViewModel viewModel;

    public UDSDateRangeAdapter(@NotNull UDSDateRangeViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        viewModel.setNotifyAdapterOfChange(new Function0() { // from class: com.expedia.android.design.component.dateRange.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UDSDateRangeAdapter._init_$lambda$1(this.f46687d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(UDSDateRangeAdapter uDSDateRangeAdapter) {
        uDSDateRangeAdapter.notifyDataSetChanged();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(UDSDateRangeAdapter uDSDateRangeAdapter, int i14, View view) {
        uDSDateRangeAdapter.viewModel.getDateSelected().invoke(Integer.valueOf(i14));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.viewModel.getCount();
    }

    public final void updateViewModel(@NotNull UDSDateRangeViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull UDSDateRangeCardViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.viewModel.getViewHolderViewModel(position));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.dateRange.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSDateRangeAdapter.onBindViewHolder$lambda$0(this.f46688d, position, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public UDSDateRangeCardViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9671R.layout.uds_date_range_result, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new UDSDateRangeCardViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onViewAttachedToWindow(@NotNull UDSDateRangeCardViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow((UDSDateRangeAdapter) holder);
        holder.setLoading();
    }
}
