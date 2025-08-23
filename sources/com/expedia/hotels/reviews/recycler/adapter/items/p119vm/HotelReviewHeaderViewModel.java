package com.expedia.hotels.reviews.recycler.adapter.items.p119vm;

import com.expedia.bookings.analytics.ClickAnalytics;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel;
import com.expedia.bookings.reviews.viewmodel.ReviewDisclaimerPopUpViewModel;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewHeaderViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/hotels/reviews/recycler/adapter/items/vm/HotelReviewHeaderViewModel;", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "<init>", "()V", "reviewDisclaimerPopUpViewModel", "Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "getReviewDisclaimerPopUpViewModel", "()Lcom/expedia/bookings/reviews/viewmodel/ReviewDisclaimerPopUpViewModel;", "reviewDisclaimerPopUpViewModel$delegate", "Lkotlin/Lazy;", "trackClickEvent", "", "analytics", "Lcom/expedia/bookings/analytics/ClickAnalytics;", "getMoreInfoTriggerAccessibilityText", "", PillElement.JSON_PROPERTY_LABEL, "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelReviewHeaderViewModel implements ReviewsHeaderViewModel {
    public static final int $stable = 8;

    /* renamed from: reviewDisclaimerPopUpViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reviewDisclaimerPopUpViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.hotels.reviews.recycler.adapter.items.vm.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HotelReviewHeaderViewModel.reviewDisclaimerPopUpViewModel_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReviewDisclaimerPopUpViewModel reviewDisclaimerPopUpViewModel_delegate$lambda$0() {
        return new ReviewDisclaimerPopUpViewModel();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel
    @NotNull
    public String getMoreInfoTriggerAccessibilityText(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return "";
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel
    @NotNull
    public ReviewDisclaimerPopUpViewModel getReviewDisclaimerPopUpViewModel() {
        return (ReviewDisclaimerPopUpViewModel) this.reviewDisclaimerPopUpViewModel.getValue();
    }

    @Override // com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel
    public void trackClickEvent(ClickAnalytics analytics) {
    }
}
