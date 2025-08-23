package com.expedia.legacy.rateDetails.upsell.fullScreenModal.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.flights.C14424R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellModalAdapter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0019B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R)\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/view/UpsellModalAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/view/UpsellModalAdapter$BasicAmenityViewHolder;", "", "Lkotlin/Pair;", "", "", "data", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/view/UpsellModalAdapter$BasicAmenityViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/view/UpsellModalAdapter$BasicAmenityViewHolder;I)V", "Ljava/util/List;", "getData", "()Ljava/util/List;", "BasicAmenityViewHolder", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UpsellModalAdapter extends RecyclerView.AbstractC4670h<BasicAmenityViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final List<Pair<Integer, String>> data;

    /* compiled from: UpsellModalAdapter.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/view/UpsellModalAdapter$BasicAmenityViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/eg/android/ui/components/TextView;", "itemView", "<init>", "(Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/view/UpsellModalAdapter;Lcom/eg/android/ui/components/TextView;)V", "Lkotlin/Pair;", "", "", "data", "getView", "(Lkotlin/Pair;)Lcom/eg/android/ui/components/TextView;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class BasicAmenityViewHolder extends RecyclerView.AbstractC4667e0 {
        final /* synthetic */ UpsellModalAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BasicAmenityViewHolder(@NotNull UpsellModalAdapter upsellModalAdapter, TextView itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = upsellModalAdapter;
        }

        @NotNull
        public final TextView getView(@NotNull Pair<Integer, String> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            View view = this.itemView;
            Intrinsics.m123813h(view, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
            TextView textView = (TextView) view;
            textView.setText(data.m122971f());
            textView.setCompoundDrawablesWithIntrinsicBounds(data.m122970e().intValue(), 0, 0, 0);
            return textView;
        }
    }

    public UpsellModalAdapter(@NotNull List<Pair<Integer, String>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    @NotNull
    public final List<Pair<Integer, String>> getData() {
        return this.data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull BasicAmenityViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getView(this.data.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public BasicAmenityViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.upsell_amenity, parent, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
        return new BasicAmenityViewHolder(this, (TextView) viewInflate);
    }
}
