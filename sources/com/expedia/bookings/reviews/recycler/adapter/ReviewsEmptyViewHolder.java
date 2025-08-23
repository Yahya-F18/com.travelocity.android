package com.expedia.bookings.reviews.recycler.adapter;

import android.view.View;
import com.expedia.android.design.component.UDSEmptyState;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder;
import com.expedia.bookings.data.hotels.FilterEmptyData;
import com.expedia.bookings.data.hotels.ViewHolderData;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsEmptyViewHolder.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsEmptyViewHolder;", "Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;", "root", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "emptyState", "Lcom/expedia/android/design/component/UDSEmptyState;", "getEmptyState", "()Lcom/expedia/android/design/component/UDSEmptyState;", "emptyState$delegate", "Lkotlin/properties/ReadOnlyProperty;", "bindData", "", "viewHolderData", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class ReviewsEmptyViewHolder extends EGViewHolder {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ReviewsEmptyViewHolder.class, "emptyState", "getEmptyState()Lcom/expedia/android/design/component/UDSEmptyState;", 0))};
    public static final int $stable = 8;

    /* renamed from: emptyState$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty emptyState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewsEmptyViewHolder(@NotNull View root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.emptyState = KotterKnifeKt.bindView(this, C10001R.id.empty_state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindData$lambda$1$lambda$0(ViewHolderData viewHolderData, View view) {
        ((FilterEmptyData) viewHolderData).getClickAction().onNext(Unit.f159932a);
    }

    private final UDSEmptyState getEmptyState() {
        return (UDSEmptyState) this.emptyState.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder
    public void bindData(final ViewHolderData viewHolderData) {
        if (viewHolderData instanceof FilterEmptyData) {
            UDSEmptyState emptyState = getEmptyState();
            FilterEmptyData filterEmptyData = (FilterEmptyData) viewHolderData;
            emptyState.setIconImageResource(filterEmptyData.getIcon());
            emptyState.setBodyText(filterEmptyData.getBodyText());
            emptyState.setButtonText(filterEmptyData.getButtonText());
            emptyState.setOnclickListenerForButton(new View.OnClickListener() { // from class: com.expedia.bookings.reviews.recycler.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewsEmptyViewHolder.bindData$lambda$1$lambda$0(viewHolderData, view);
                }
            });
        }
    }
}
