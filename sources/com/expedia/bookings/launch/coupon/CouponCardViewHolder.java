package com.expedia.bookings.launch.coupon;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSMessagingCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/coupon/CouponCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/android/design/component/UDSMessagingCard;", "card", "<init>", "(Lcom/expedia/android/design/component/UDSMessagingCard;)V", "Lcom/expedia/bookings/launch/coupon/CouponCardViewModel;", "viewModel", "", "bind", "(Lcom/expedia/bookings/launch/coupon/CouponCardViewModel;)V", "Lcom/expedia/android/design/component/UDSMessagingCard;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CouponCardViewHolder extends RecyclerView.AbstractC4667e0 {
    public static final int $stable = 8;

    @NotNull
    private final UDSMessagingCard card;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponCardViewHolder(@NotNull UDSMessagingCard card) {
        super(card);
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
    }

    public final void bind(@NotNull CouponCardViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.card.setBody(viewModel.getBodyString());
        this.card.setBottomLink(viewModel.getLinkString());
        this.card.setOnClickListener(viewModel);
    }
}
