package com.expedia.bookings.mia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC4708n;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.loading.LoadingViewHolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingOfferListAdapter.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingOfferListAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/expedia/bookings/mia/MerchandisingDataItem;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Lcom/expedia/bookings/androidcommon/loading/LoadingViewHolder;", "createLoadingViewHolder", "(Landroid/view/ViewGroup;)Lcom/expedia/bookings/androidcommon/loading/LoadingViewHolder;", "Lcom/expedia/bookings/mia/MerchandisingHeaderViewHolder;", "createHeaderViewHolder", "(Landroid/view/ViewGroup;)Lcom/expedia/bookings/mia/MerchandisingHeaderViewHolder;", "createHotelOfferCardViewHolder", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$e0;", "createDestinationOfferCardViewHolder", "holder", "", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "getItemViewType", "(I)I", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingOfferListAdapter extends AbstractC4708n<MerchandisingDataItem, RecyclerView.AbstractC4667e0> {
    public static final int $stable = 0;

    public MerchandisingOfferListAdapter() {
        super(MerchandisingDataItemDiffCallback.INSTANCE);
    }

    private final RecyclerView.AbstractC4667e0 createDestinationOfferCardViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9869R.layout.destination_deals_card, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new DestinationOfferCardViewHolder(viewInflate);
    }

    private final MerchandisingHeaderViewHolder createHeaderViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9869R.layout.merchandising_page_header, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new MerchandisingHeaderViewHolder(viewInflate);
    }

    private final RecyclerView.AbstractC4667e0 createHotelOfferCardViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9869R.layout.new_merch_hotel_card, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new HotelOfferCardViewHolder(viewInflate);
    }

    private final LoadingViewHolder createLoadingViewHolder(ViewGroup parent) {
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9869R.layout.new_merch_loading_card, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new LoadingViewHolder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return getItem(position).getKey();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull RecyclerView.AbstractC4667e0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        getItem(position).bind(holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public RecyclerView.AbstractC4667e0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            return createLoadingViewHolder(parent);
        }
        if (viewType == 1) {
            return createHeaderViewHolder(parent);
        }
        if (viewType == 2) {
            return createHotelOfferCardViewHolder(parent);
        }
        if (viewType == 3) {
            return createDestinationOfferCardViewHolder(parent);
        }
        throw new IllegalStateException("unsupported merch item type");
    }
}
