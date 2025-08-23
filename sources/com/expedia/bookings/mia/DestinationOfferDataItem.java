package com.expedia.bookings.mia;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.mia.p083vm.DestinationOfferCardViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingDataItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/mia/DestinationOfferDataItem;", "Lcom/expedia/bookings/mia/MerchandisingDataItem;", "Lcom/expedia/bookings/mia/vm/DestinationOfferCardViewModel;", "viewModel", "<init>", "(Lcom/expedia/bookings/mia/vm/DestinationOfferCardViewModel;)V", "component1", "()Lcom/expedia/bookings/mia/vm/DestinationOfferCardViewModel;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "position", "", "bind", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "copy", "(Lcom/expedia/bookings/mia/vm/DestinationOfferCardViewModel;)Lcom/expedia/bookings/mia/DestinationOfferDataItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/mia/vm/DestinationOfferCardViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DestinationOfferDataItem extends MerchandisingDataItem {
    public static final int $stable = 8;

    @NotNull
    private final DestinationOfferCardViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DestinationOfferDataItem(@NotNull DestinationOfferCardViewModel viewModel) {
        super(3, null);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    /* renamed from: component1, reason: from getter */
    private final DestinationOfferCardViewModel getViewModel() {
        return this.viewModel;
    }

    public static /* synthetic */ DestinationOfferDataItem copy$default(DestinationOfferDataItem destinationOfferDataItem, DestinationOfferCardViewModel destinationOfferCardViewModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            destinationOfferCardViewModel = destinationOfferDataItem.viewModel;
        }
        return destinationOfferDataItem.copy(destinationOfferCardViewModel);
    }

    @Override // com.expedia.bookings.mia.MerchandisingDataItem
    public void bind(@NotNull RecyclerView.AbstractC4667e0 viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof DestinationOfferCardViewHolder) {
            ((DestinationOfferCardViewHolder) viewHolder).bind(this.viewModel);
        }
    }

    @NotNull
    public final DestinationOfferDataItem copy(@NotNull DestinationOfferCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new DestinationOfferDataItem(viewModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DestinationOfferDataItem) && Intrinsics.m123810e(this.viewModel, ((DestinationOfferDataItem) other).viewModel);
    }

    public int hashCode() {
        return this.viewModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "DestinationOfferDataItem(viewModel=" + this.viewModel + ")";
    }
}
