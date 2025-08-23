package com.expedia.bookings.reviews.recycler.adapter.item;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsAdapterItem;
import com.expedia.bookings.reviews.recycler.adapter.item.ReviewsRecyclerAdapter;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsRecyclerAdapter.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\tJ\u0017\u0010#\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\r¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\r¢\u0006\u0004\b'\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsRecyclerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsFactory;", "reviewsFactory", "<init>", "(Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsFactory;)V", "", "getLoadingCellPosition", "()I", "", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsAdapterItem;", "items", "", "setData", "(Ljava/util/List;)V", "", "isPagination", "setFilteredReviews", "(Ljava/util/List;Z)V", "item", "setFilterEmptyState", "(Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsAdapterItem;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "onViewRecycled", "(Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;)V", "addListLoader", "()V", "removeListLoader", "Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsFactory;", "", "adapterItems", "Ljava/util/List;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ReviewsRecyclerAdapter extends RecyclerView.AbstractC4670h<EGViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final List<ReviewsAdapterItem> adapterItems;

    @NotNull
    private final ReviewsFactory reviewsFactory;

    public ReviewsRecyclerAdapter(@NotNull ReviewsFactory reviewsFactory) {
        Intrinsics.checkNotNullParameter(reviewsFactory, "reviewsFactory");
        this.reviewsFactory = reviewsFactory;
        this.adapterItems = new ArrayList();
    }

    private final int getLoadingCellPosition() {
        int itemCount = getItemCount() - 1;
        if (itemCount < 0 || this.adapterItems.get(itemCount).getKey() != 4) {
            return -1;
        }
        return itemCount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setFilterEmptyState$lambda$2(ReviewsAdapterItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it.getKey() == 1 || it.getKey() == 2 || it.getKey() == 8) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setFilterEmptyState$lambda$3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ void setFilteredReviews$default(ReviewsRecyclerAdapter reviewsRecyclerAdapter, List list, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        reviewsRecyclerAdapter.setFilteredReviews(list, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setFilteredReviews$lambda$0(ReviewsAdapterItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setFilteredReviews$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final void addListLoader() {
        if (getLoadingCellPosition() == -1) {
            int itemCount = getItemCount();
            this.adapterItems.add(itemCount, ReviewsAdapterItem.Loader.INSTANCE);
            notifyItemInserted(itemCount);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.adapterItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return this.adapterItems.get(position).getKey();
    }

    public final void removeListLoader() {
        int loadingCellPosition = getLoadingCellPosition();
        if (loadingCellPosition != -1) {
            this.adapterItems.remove(loadingCellPosition);
            notifyItemRemoved(loadingCellPosition);
        }
    }

    public final void setData(@NotNull List<? extends ReviewsAdapterItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.adapterItems.clear();
        this.adapterItems.addAll(items);
        notifyDataSetChanged();
    }

    public final void setFilterEmptyState(ReviewsAdapterItem item) {
        List<ReviewsAdapterItem> list = this.adapterItems;
        final Function1 function1 = new Function1() { // from class: t63.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ReviewsRecyclerAdapter.setFilterEmptyState$lambda$2((ReviewsAdapterItem) obj));
            }
        };
        list.removeIf(new Predicate() { // from class: t63.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ReviewsRecyclerAdapter.setFilterEmptyState$lambda$3(function1, obj);
            }
        });
        if (item != null) {
            this.adapterItems.add(item);
        }
        notifyDataSetChanged();
    }

    public final void setFilteredReviews(@NotNull List<? extends ReviewsAdapterItem> items, boolean isPagination) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (!isPagination) {
            List<ReviewsAdapterItem> list = this.adapterItems;
            final Function1 function1 = new Function1() { // from class: t63.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ReviewsRecyclerAdapter.setFilteredReviews$lambda$0((ReviewsAdapterItem) obj));
                }
            };
            list.removeIf(new Predicate() { // from class: t63.d
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ReviewsRecyclerAdapter.setFilteredReviews$lambda$1(function1, obj);
                }
            });
        }
        this.adapterItems.addAll(items);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull EGViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindData(this.adapterItems.get(position).getViewHolder());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public EGViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.reviewsFactory.getReviewViewHolder(viewType, parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onViewRecycled(@NotNull EGViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onViewRecycled();
        super.onViewRecycled((ReviewsRecyclerAdapter) holder);
    }
}
