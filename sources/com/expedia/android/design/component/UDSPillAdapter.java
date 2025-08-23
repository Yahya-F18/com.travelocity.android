package com.expedia.android.design.component;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.C9671R;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSPillAdapter.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSPillAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/android/design/component/UDSPillAdapterViewModel;", "viewModel", "<init>", "(Lcom/expedia/android/design/component/UDSPillAdapterViewModel;)V", "Lcom/expedia/android/design/component/UDSPill;", "pill", "", "position", "", "updateMargins", "(Lcom/expedia/android/design/component/UDSPill;I)V", "", "isFirstItem", "(I)Z", "getItemCount", "()I", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/android/design/component/UDSPillAdapterViewModel;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSPillAdapter extends RecyclerView.AbstractC4670h<RecyclerView.AbstractC4667e0> {

    @NotNull
    private final UDSPillAdapterViewModel viewModel;

    public UDSPillAdapter(@NotNull UDSPillAdapterViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    private final boolean isFirstItem(int position) {
        return position == 0;
    }

    private final void updateMargins(UDSPill pill, int position) {
        ViewGroup.LayoutParams layoutParams = pill.getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (isFirstItem(position)) {
            marginLayoutParams.setMarginStart(pill.getContext().getResources().getDimensionPixelSize(C18515R.dimen.spacing__3x));
        } else {
            marginLayoutParams.setMarginStart(0);
        }
        if (getItemCount() > 1) {
            marginLayoutParams.setMarginEnd(pill.getContext().getResources().getDimensionPixelSize(C18515R.dimen.pill__spacing_outer_right));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.viewModel.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        Intrinsics.m123813h(view, "null cannot be cast to non-null type com.expedia.android.design.component.UDSPill");
        UDSPill uDSPill = (UDSPill) view;
        uDSPill.bindPillAttributes(this.viewModel.getPillDataByPosition(position));
        updateMargins(uDSPill, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new UDSPillViewHolder(this.viewModel.getInflater().inflate(C9671R.layout.uds_pill_view_holder, parent, false));
    }
}
