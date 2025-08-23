package com.expedia.shopping.flights.search.multiDestSearch;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.widget.shared.GenericRecyclerViewHolder;
import com.expedia.shopping.flights.search.p146vm.MultiDestSearchCardListAdapterViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiDestSearchCardListAdapter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/multiDestSearch/MultiDestSearchCardListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/bookings/widget/shared/GenericRecyclerViewHolder;", "Landroid/content/Context;", "context", "Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardListAdapterViewModel;", "vm", "<init>", "(Landroid/content/Context;Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardListAdapterViewModel;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/bookings/widget/shared/GenericRecyclerViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lcom/expedia/bookings/widget/shared/GenericRecyclerViewHolder;I)V", "onViewDetachedFromWindow", "(Lcom/expedia/bookings/widget/shared/GenericRecyclerViewHolder;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardListAdapterViewModel;", "getVm", "()Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardListAdapterViewModel;", "countOfCards", "I", "getCountOfCards", "setCountOfCards", "(I)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class MultiDestSearchCardListAdapter extends RecyclerView.AbstractC4670h<GenericRecyclerViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;
    private int countOfCards;

    @NotNull
    private final MultiDestSearchCardListAdapterViewModel vm;

    public MultiDestSearchCardListAdapter(@NotNull Context context, @NotNull MultiDestSearchCardListAdapterViewModel vm4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm4, "vm");
        this.context = context;
        this.vm = vm4;
        this.countOfCards = 2;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final int getCountOfCards() {
        return this.countOfCards;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.countOfCards;
    }

    @NotNull
    public final MultiDestSearchCardListAdapterViewModel getVm() {
        return this.vm;
    }

    public final void setCountOfCards(int i14) {
        this.countOfCards = i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull GenericRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        Intrinsics.m123813h(view, "null cannot be cast to non-null type com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard");
        ((MultiDestSearchCard) view).setViewModel(this.vm.getMDSearchCardViewModel(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public GenericRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new GenericRecyclerViewHolder(new MultiDestSearchCard(this.context));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onViewDetachedFromWindow(@NotNull GenericRecyclerViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        Intrinsics.m123813h(view, "null cannot be cast to non-null type com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard");
        ((MultiDestSearchCard) view).getCompositeDisposable().m264282e();
        super.onViewDetachedFromWindow((MultiDestSearchCardListAdapter) holder);
    }
}
